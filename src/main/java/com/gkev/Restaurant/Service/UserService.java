package com.gkev.Restaurant.Service;

import com.gkev.Restaurant.DTO.UserDTO;
import com.gkev.Restaurant.DTO.LoginCredDTO;
import com.gkev.Restaurant.DTO.UserResponseDTO;
import com.gkev.Restaurant.Entity.RolesEntity;
import com.gkev.Restaurant.Entity.UserRoleEntity;
import com.gkev.Restaurant.Entity.UsersEntity;
import com.gkev.Restaurant.Exceptions.UserException;
import com.gkev.Restaurant.Mapper.UserMapper;
import com.gkev.Restaurant.Mapper.UserResponseMapper;
import com.gkev.Restaurant.Repository.RoleRepo;
import com.gkev.Restaurant.Repository.UserRepo;
import com.gkev.Restaurant.Repository.UserRoleRepo;
import com.gkev.Restaurant.Utilities.UsernameGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);



    private final UserRepo userRepo;
    private final UserRoleRepo userRoleRepo;
    private final RoleRepo roleRepo;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final TransactionalOperator transactionalOperator;
    private final ReactiveAuthenticationManager authManager;
    private final JWTService jwtService;

    public UserService(UserRepo userRepo,
                       UserRoleRepo userRoleRepo,
                       RoleRepo roleRepo,
                       UserMapper userMapper,
                       PasswordEncoder passwordEncoder,
                       TransactionalOperator transactionalOperator,
                       ReactiveAuthenticationManager authManager,
                       JWTService jwtService) {

        this.userRepo = userRepo;
        this.userRoleRepo = userRoleRepo;
        this.roleRepo = roleRepo;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.transactionalOperator = transactionalOperator;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    public Mono<UserResponseDTO> register(UserDTO userDTO) {
        logger.info("Registering user with email: {}", userDTO.email());

        return transactionalOperator.transactional(
                validateEmailAndUsrNameAndPhoneNo(userDTO)
                        .then(Mono.defer(() -> {
                            UsersEntity entity = userMapper.toUsersEntity(userDTO);
                            entity.setPassword(passwordEncoder.encode(userDTO.password()));
                            return userRepo.save(entity);
                        }))
                        .flatMap(savedUser ->
                                saveRoles(savedUser.getId(), userDTO.roles()).thenReturn(savedUser)
                        )
                        .map(UserResponseMapper::toUserResponseDTO)
                        .doOnSuccess(u -> logger.info("User registered successfully: {}", u.email()))
                        .doOnError(e -> logger.error("Registration failed: {}", e.getMessage()))
        );
    }


    private Mono<Void> validateEmailAndUsrNameAndPhoneNo(UserDTO dto) {
        logger.info("Validating email");
        return userRepo.existsByEmail(dto.email())
                .flatMap(emailExists -> {
                    if (emailExists) {
                        return Mono.error(new UserException("Email already in use", "EMAIL_ALREADY_EXISTS"));
                    }
                    logger.info("Email vaildated");
                    logger.info("Validating username");
                    return userRepo.existsByUsername(dto.username());
                })
                .flatMap(usernameExists -> {
                    if (usernameExists) {
                        logger.info("Username already exists ");
                        return UsernameGenerator.generateSuggestions(
                                        dto.firstName(),
                                        dto.surname(),
                                        dto.lastName(),
                                        5
                                )
                                .collectList()
                                .flatMap(suggestions -> Mono.error(new UserException(
                                        "Username already taken",
                                        "USERNAME_TAKEN",
                                        suggestions
                                )));
                    }
                    logger.info("Validating Phone Number");
                    return userRepo.existsByPhoneNumber(dto.phoneNumber());
                })
                .flatMap(phoneNumberExists ->{
                    if (phoneNumberExists){
                        return Mono.error(new UserException("Phone Number already in use", "PHONE_NUMBER_ALREADY_EXISTS"));
                    }
                    logger.info("Phone Number validated ");
                    logger.info("Registration success!");
                    return Mono.empty();
                });
    }

    private Mono<Void> saveRoles(Long userId, Iterable<String> roles) {
        return Flux.fromIterable(roles)
                .flatMap(roleName ->
                        roleRepo.findByName(roleName.toUpperCase())
                                .switchIfEmpty(Mono.error(
                                        new UserException("Invalid role: " + roleName, "INVALID_ROLE")
                                ))
                                .map(RolesEntity::getId)
                                .map(roleId -> {
                                    UserRoleEntity entity = new UserRoleEntity();
                                    entity.setUserId(userId);
                                    entity.setRoleId(roleId);
                                    return entity;
                                })
                )
                .flatMap(userRoleRepo::save)
                .then();
    }

    public Mono<String> verify(LoginCredDTO loginCredDTO){
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loginCredDTO.username(), loginCredDTO.password());
        return authManager.authenticate(authToken)
                .map(authentication -> jwtService.generateToken(loginCredDTO.username()))
                .onErrorMap(e -> new BadCredentialsException("Invalid username or password", e));
    }
    }



package min.identityservice.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import min.identityservice.dto.request.UserCreationRequest;
import min.identityservice.dto.request.UserUpdateRequest;
import min.identityservice.dto.response.UserResponse;
import min.identityservice.entity.User;
import min.identityservice.exception.AppException;
import min.identityservice.exception.ErrorCode;
import min.identityservice.mapper.UserMapper;
import min.identityservice.repository.UserRepository;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)

public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;

    public UserResponse createUser(UserCreationRequest userCreationRequest) {
        User user = userMapper.toUser(userCreationRequest);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (userRepository.existsById(user.getId())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }
        user = userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    public UserResponse updateUser(UserUpdateRequest userUpdateRequest) {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        String username = securityContext.getAuthentication().getName();
        User user = userRepository.findByUsername(username).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        if (!Objects.isNull(userUpdateRequest.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        if (!Objects.isNull(userUpdateRequest.getFullName())) {
            user.setFullName(userUpdateRequest.getFullName());
        }
        user= userRepository.save(user);
        return userMapper.toUserResponse(user);
    }
    public UserResponse getCurrentUserInfo() {
        var username=SecurityContextHolder.getContext().getAuthentication().getName();
        User user=userRepository.findUserByUsername(username);
        return userMapper.toUserResponse(user);
    }

    public UserResponse getUserInfoByUsername(String username) {
        User user=userRepository.findUserByUsername(username);
        return userMapper.toUserResponse(user);
    }
}

package min.identityservice.controller;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import min.identityservice.dto.ApiResponse;
import min.identityservice.dto.request.UserCreationRequest;
import min.identityservice.dto.request.UserUpdateRequest;
import min.identityservice.dto.response.UserResponse;
import min.identityservice.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController("/users")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService userService;
    @PostMapping("/registration")
    public ApiResponse<UserResponse> createUser(@RequestBody UserCreationRequest request){
        var userResponse=userService.createUser(request);
        return ApiResponse.<UserResponse>builder().code(1000)
                .result(userResponse)
                .build();
    }

    @PutMapping("/update-info")
    public ApiResponse<UserResponse> updateUser(@RequestBody UserUpdateRequest request){
        var userResponse=userService.updateUser(request);
        return ApiResponse.<UserResponse>builder().code(1000)
                .result(userResponse)
                .build();
    }

    @GetMapping("/my-info")
    public ApiResponse<UserResponse> getCurrentUser(){
        var userResponse= userService.getCurrentUserInfo();
        return ApiResponse.<UserResponse>builder()
                .result(userResponse)
                .build();
    }

    @GetMapping("/user")
    public ApiResponse<UserResponse> getUser(@RequestParam String username){
        var userResponse= userService.getUserInfoByUsername(username);
        return ApiResponse.<UserResponse>builder()
                .result(userResponse)
                .build();
    }
}

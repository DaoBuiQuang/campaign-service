package springapi.daohocjava.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import springapi.daohocjava.model.dto.request.LoginRequest;
import springapi.daohocjava.model.dto.response.LoginResponse;
import springapi.daohocjava.model.dto.request.UserDTO;
import springapi.daohocjava.service.UserService;

@Slf4j
@RestController
@RequestMapping("api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Đăng ký
    @PostMapping("/register")
    public UserDTO createUser(@RequestBody UserDTO userDTO) {
        log.info("👉 Đăng ký user: {}", userDTO.getUsername());
        return userService.create(userDTO);
    }

    // Đăng nhập
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        log.info("👉 Đăng nhập với username: {}", request.getUsername());
        return userService.login(request);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello User API!";
    }
}

package springapi.daohocjava.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import springapi.daohocjava.model.dto.request.LoginRequest;
import springapi.daohocjava.model.dto.response.LoginResponse;
import springapi.daohocjava.model.dto.request.UserDTO;
import springapi.daohocjava.model.entity.User;
import springapi.daohocjava.repository.UserRepository;
import springapi.daohocjava.security.JwtUtil;
import springapi.daohocjava.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

//    public UserServiceImpl(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) { this.userRepository = userRepository; this.jwtUtil = jwtUtil; this.passwordEncoder = passwordEncoder; }
    public UserDTO create(UserDTO userDTO) {
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword())); // ✅ mã hóa

        userRepository.save(user);

        UserDTO response = new UserDTO();
        response.setUsername(user.getUsername());
        return response;
    }

    // Đăng nhập
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new LoginResponse(token);
    }
}

package springapi.daohocjava.service;

import org.springframework.stereotype.Service;
import springapi.daohocjava.model.dto.request.LoginRequest;
import springapi.daohocjava.model.dto.response.LoginResponse;
import springapi.daohocjava.model.dto.request.UserDTO;

@Service
public interface UserService {

    UserDTO create(UserDTO userDTO);
    LoginResponse login(LoginRequest request);
    // Đăng ký

}

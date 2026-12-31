package br.devcadim.ecommerce_api.service;

import br.devcadim.ecommerce_api.dto.LoginRequest;
import br.devcadim.ecommerce_api.dto.LoginResponse;
import br.devcadim.ecommerce_api.dto.UserResponse;
import br.devcadim.ecommerce_api.entity.User;
import br.devcadim.ecommerce_api.exception.InvalidCredentialsException;
import br.devcadim.ecommerce_api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            TokenService tokenService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();

        User user = userRepository.findByEmailAndDeletedAtIsNull(normalizedEmail)
                .orElseThrow(InvalidCredentialsException::new);

        if( !passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        String token = tokenService.generateToken(user);
        return new LoginResponse(token, "Bearer", UserResponse.from(user));
    }
}

package sales.doctor.springsecurity.service;

import com.sun.security.auth.UserPrincipal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import sales.doctor.springsecurity.dto.ApiResponse;
import sales.doctor.springsecurity.dto.LoginDTO;
import sales.doctor.springsecurity.dto.TokenDTO;
import sales.doctor.springsecurity.entity.User;
import sales.doctor.springsecurity.repo.UserRepository;
import sales.doctor.springsecurity.service.jwt.JwtService;

@Service
public record AuthService(UserRepository userRepository,
                          @Lazy PasswordEncoder passwordEncoder,
                          JwtService jwtService,
                          @Lazy AuthenticationManager authenticationManager,
                          @Value("${app.frontendPath.resetPassword}") String frontendResetPasswordPath,
                          ) implements UserDetailsService {


    public ApiResponse<TokenDTO> login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDTO.getEmail(),
                        loginDTO.getPassword()
                ));


        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();

        String accessToken = jwtService.generateAccessToken(principal.user());
        String refreshToken = jwtService.generateRefreshToken(principal.user());

        TokenDTO tokenDTO = TokenDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

        return ApiResponse.success(tokenDTO);
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("Email not found"));
        return new UserPrincipal(user);
    }
}
package sales.doctor.springsecurity.service.jwt;

import com.sun.security.auth.UserPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import sales.doctor.springsecurity.entity.User;
import sales.doctor.springsecurity.repo.UserRepository;

import java.io.IOException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    private static void accept(User user) {
        UserPrincipal userPrincipal = new UserPrincipal(user.getUsername());
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        userPrincipal.getName(),
                        userPrincipal,
                        null
                                );
        SecurityContextHolder.getContext()
                .setAuthentication(authentication);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("Authorization");
        try {
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring("Bearer".length()).trim();
                UUID id = UUID.fromString(jwtService.getIdFromAccessToken(token));
                userRepository.findById(String.valueOf(id)).ifPresent(JwtFilter::accept);
            }
        } catch (Exception e) {

        }

        filterChain.doFilter(request, response);
    }


}

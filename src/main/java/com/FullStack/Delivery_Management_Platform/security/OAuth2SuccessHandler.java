package com.FullStack.Delivery_Management_Platform.security;

import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.AuthProviderType;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler
{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException
    {

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();

        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");

        User user = userRepository.findByEmail(email).orElse(null);

        // New Google user
        if (user == null)
        {
            user = new User();

            user.setName(name);
            user.setEmail(email);

            // Dummy password (never used for Google login)
            user.setPassword(passwordEncoder.encode("GOOGLE_AUTH_USER"));

            user.setPhoneNo(null);

            user.setRole(Role.CUSTOMER);
            user.setAuthProvider(AuthProviderType.GOOGLE);
            user.setActive(true);

            user = userRepository.save(user);
        }
        else
        {
            boolean updated = false;

            // Update name if changed
            if (name != null && !name.equals(user.getName()))
            {
                user.setName(name);
                updated = true;
            }

            // Ensure provider is GOOGLE
            if (user.getAuthProvider() != AuthProviderType.GOOGLE)
            {
                user.setAuthProvider(AuthProviderType.GOOGLE);
                updated = true;
            }

            // Reactivate account if disabled (optional)
            if (!user.isActive())
            {
                user.setActive(true);
                updated = true;
            }

            if (updated)
            {
                user = userRepository.save(user);
            }
        }

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(user.getEmail());

        String jwtToken = jwtService.generateToken(userDetails);

        String redirectUrl =
                "http://localhost:5173/login-success?token="
                        + URLEncoder.encode(jwtToken, StandardCharsets.UTF_8);

        response.sendRedirect(redirectUrl);
    }
}

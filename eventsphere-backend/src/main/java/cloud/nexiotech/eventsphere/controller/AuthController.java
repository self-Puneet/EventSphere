package cloud.nexiotech.eventsphere.controller;

import cloud.nexiotech.eventsphere.dtos.JwtUserContext;
import cloud.nexiotech.eventsphere.dtos.LoginRequestDto;
import cloud.nexiotech.eventsphere.dtos.LoginResponseDto;
import cloud.nexiotech.eventsphere.entities.OrganizationMember;
import cloud.nexiotech.eventsphere.entities.User;
import cloud.nexiotech.eventsphere.entities.enums.OrgMemberStatus;
import cloud.nexiotech.eventsphere.repository.UserRepository;
import cloud.nexiotech.eventsphere.security.JwtAuthenticationFilter;
import cloud.nexiotech.eventsphere.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto request) {

        String email = request.getEmail();
        String password = request.getPassword();
        String hashedPassword = passwordEncoder.encode(password);

        Optional<User> user =  userRepository.findByEmail(email);
        OrganizationMember organizationMembers = user.map(u -> userRepository.findTopByUserAndStatus(u, OrgMemberStatus.ACTIVE)).orElse(null);




        String token = jwtService.generateToken(jwtUserContext);

        return new LoginResponseDto(
                token,
                jwtUserContext
        );

    }
}
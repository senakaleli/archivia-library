package com.senakaleli.archivia_library.service.auth;

import com.senakaleli.archivia_library.dto.auth.DtoAuthResponse;
import com.senakaleli.archivia_library.dto.auth.DtoLoginRequest;
import com.senakaleli.archivia_library.dto.auth.DtoRegisterRequest;
import com.senakaleli.archivia_library.enums.Role;
import com.senakaleli.archivia_library.exception.BadRequestException;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.model.User;
import com.senakaleli.archivia_library.repository.UserRepository;
import com.senakaleli.archivia_library.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements IAuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public DtoAuthResponse register(DtoRegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new BadRequestException(MessageType.USERNAME_ALREADY_TAKEN);
        }
        if (userRepository.findByUsername(request.getEmail()).isPresent()) {
            throw new BadRequestException(MessageType.DUPLICATE_MEMBER_EMAIL);
        }

        var user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);

        var jwtToken = jwtService.generateToken(user);

        return DtoAuthResponse.builder().token(jwtToken).build();
    }

    @Override
    public DtoAuthResponse login(DtoLoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalStateException("Kimlik doğrulama başarılı oldu ama kullanıcı bulunamadı?"));

        var jwtToken = jwtService.generateToken(user);
        return DtoAuthResponse.builder().token(jwtToken).build();
    }
}

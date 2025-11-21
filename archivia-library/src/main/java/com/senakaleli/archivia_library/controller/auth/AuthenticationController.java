package com.senakaleli.archivia_library.controller.auth;

import com.senakaleli.archivia_library.dto.auth.DtoAuthResponse;
import com.senakaleli.archivia_library.dto.auth.DtoLoginRequest;
import com.senakaleli.archivia_library.dto.auth.DtoRegisterRequest;
import com.senakaleli.archivia_library.service.auth.IAuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final IAuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<DtoAuthResponse> register(@Valid @RequestBody DtoRegisterRequest request) {
        return new ResponseEntity<>(authenticationService.register(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<DtoAuthResponse> login(@Valid @RequestBody DtoLoginRequest request) {
        return ResponseEntity.ok(authenticationService.login(request));
    }
}

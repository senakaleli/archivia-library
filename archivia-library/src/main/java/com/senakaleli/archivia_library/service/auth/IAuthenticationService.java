package com.senakaleli.archivia_library.service.auth;

import com.senakaleli.archivia_library.dto.auth.DtoAuthResponse;
import com.senakaleli.archivia_library.dto.auth.DtoLoginRequest;
import com.senakaleli.archivia_library.dto.auth.DtoRegisterRequest;

public interface IAuthenticationService {

    DtoAuthResponse register(DtoRegisterRequest request);
    DtoAuthResponse login(DtoLoginRequest request);
}

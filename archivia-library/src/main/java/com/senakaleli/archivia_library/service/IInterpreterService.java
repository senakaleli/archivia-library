package com.senakaleli.archivia_library.service;

import com.senakaleli.archivia_library.dto.DtoAuthor;
import com.senakaleli.archivia_library.dto.DtoInterpreter;
import com.senakaleli.archivia_library.dto.DtoInterpreterIU;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

public interface IInterpreterService {

    @PreAuthorize("isAuthenticated()")
    DtoInterpreter findById(Long id);

    @PreAuthorize("isAuthenticated()")
    List<DtoInterpreter> findAll();

    @PreAuthorize("hasRole('ADMIN')")
    DtoInterpreter create(DtoInterpreterIU dtoInterpreterIU);

    @PreAuthorize("hasRole('ADMIN')")
    DtoInterpreter update(Long id, DtoInterpreterIU dtoInterpreterIU);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteById(Long id);

    @PreAuthorize("isAuthenticated()")
    List<DtoInterpreter> searchByName(String name);

}

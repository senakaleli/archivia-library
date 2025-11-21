package com.senakaleli.archivia_library.service;

import com.senakaleli.archivia_library.dto.DtoAuthor;
import com.senakaleli.archivia_library.dto.DtoAuthorIU;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

public interface IAuthorService {

    @PreAuthorize("isAuthenticated()")
    DtoAuthor findById(Long id);

    @PreAuthorize("isAuthenticated()")
    List<DtoAuthor> findAll();

    @PreAuthorize("hasRole('ADMIN')")
    DtoAuthor create(DtoAuthorIU dtoAuthorIU);

    @PreAuthorize("hasRole('ADMIN')")
    DtoAuthor update(Long id, DtoAuthorIU dtoAuthorIU);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteById(Long id);

    @PreAuthorize("isAuthenticated()")
    List<DtoAuthor> searchByName(String name);
}

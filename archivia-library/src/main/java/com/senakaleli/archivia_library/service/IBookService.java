package com.senakaleli.archivia_library.service;

import com.senakaleli.archivia_library.dto.DtoBook;
import com.senakaleli.archivia_library.dto.DtoBookIU;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

public interface IBookService {

    @PreAuthorize("isAuthenticated()")
    DtoBook findById(Long id);

    @PreAuthorize("isAuthenticated()")
    Page<DtoBook> findAll(Pageable pageable);

    @PreAuthorize("hasRole('ADMIN')")
    DtoBook create(DtoBookIU dtoBookIU);

    @PreAuthorize("hasRole('ADMIN')")
    DtoBook update(Long id, DtoBookIU dtoBookIU);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteById(Long id);

}

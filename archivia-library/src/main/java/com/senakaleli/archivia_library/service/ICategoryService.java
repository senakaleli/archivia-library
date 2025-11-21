package com.senakaleli.archivia_library.service;

import com.senakaleli.archivia_library.dto.DtoCategory;
import com.senakaleli.archivia_library.dto.DtoCategoryIU;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

public interface ICategoryService {

    @PreAuthorize("isAuthenticated()")
    DtoCategory findById(Long id);

    @PreAuthorize("isAuthenticated()")
    List<DtoCategory> findAll();

    @PreAuthorize("hasRole('ADMIN')")
    DtoCategory create(DtoCategoryIU dtoCategoryIU);

    @PreAuthorize("hasRole('ADMIN')")
    DtoCategory update(Long id, DtoCategoryIU dtoCategoryIU);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteById(Long id);
}

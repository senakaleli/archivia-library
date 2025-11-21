package com.senakaleli.archivia_library.service;

import com.senakaleli.archivia_library.dto.DtoMember;
import com.senakaleli.archivia_library.dto.DtoMemberIU;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

public interface IMemberService {

    @PreAuthorize("hasRole('ADMIN')")
    DtoMember findById(Long id);

    @PreAuthorize("hasRole('ADMIN')")
    List<DtoMember> findAll();

    @PreAuthorize("hasRole('ADMIN')")
    DtoMember create(DtoMemberIU dtoMemberIU);

    @PreAuthorize("hasRole('ADMIN')")
    DtoMember update(Long id, DtoMemberIU dtoMemberIU);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteById(Long id);
}

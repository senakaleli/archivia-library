package com.senakaleli.archivia_library.service;

import com.senakaleli.archivia_library.dto.DtoBookLoan;
import com.senakaleli.archivia_library.dto.DtoBookLoanIU;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

public interface IBookLoanService {

    @PreAuthorize("hasRole('ADMIN')")
    DtoBookLoan findById(Long id);

    @PreAuthorize("hasRole('ADMIN')")
    List<DtoBookLoan> findAll();

    @PreAuthorize("hasRole('ADMIN')")
    DtoBookLoan create(DtoBookLoanIU dtoBookLoanIU);

    @PreAuthorize("hasRole('ADMIN')")
    DtoBookLoan returnBook(Long loanId);

    @PreAuthorize("hasRole('ADMIN')")
    void deleteById(Long id);
}

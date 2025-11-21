package com.senakaleli.archivia_library.controller.impl;

import com.senakaleli.archivia_library.controller.IRestBookLoanController;
import com.senakaleli.archivia_library.dto.DtoBookLoan;
import com.senakaleli.archivia_library.dto.DtoBookLoanIU;
import com.senakaleli.archivia_library.service.IBookLoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestBookLoanControllerImpl implements IRestBookLoanController {

    private final IBookLoanService bookLoanService;

    public RestBookLoanControllerImpl(IBookLoanService bookLoanService) {
        this.bookLoanService = bookLoanService;
    }

    @Override
    public ResponseEntity<List<DtoBookLoan>> getAll() {
        return ResponseEntity.ok(bookLoanService.findAll());
    }

    @Override
    public ResponseEntity<DtoBookLoan> getById(Long id) {
        return ResponseEntity.ok(bookLoanService.findById(id));
    }

    @Override
    public ResponseEntity<DtoBookLoan> create(DtoBookLoanIU dtoBookLoanIU) {
        return new ResponseEntity<>(bookLoanService.create(dtoBookLoanIU), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DtoBookLoan> returnBook(Long loanId) {
        return ResponseEntity.ok(bookLoanService.returnBook(loanId));
    }

    @Override
    public ResponseEntity<Void> deleteById(Long id) {
        bookLoanService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

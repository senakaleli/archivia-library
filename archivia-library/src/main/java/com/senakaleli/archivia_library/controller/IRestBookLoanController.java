package com.senakaleli.archivia_library.controller;

import com.senakaleli.archivia_library.dto.DtoBookLoan;
import com.senakaleli.archivia_library.dto.DtoBookLoanIU;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/bookLoans")
public interface IRestBookLoanController {

    @GetMapping
    ResponseEntity<List<DtoBookLoan>> getAll();

    @GetMapping("/{id}")
    ResponseEntity<DtoBookLoan> getById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<DtoBookLoan> create(@RequestBody @Valid DtoBookLoanIU dtoBookLoanIU);

    @PutMapping("/{id}")
    ResponseEntity<DtoBookLoan> returnBook(@PathVariable Long loanId);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id);
}

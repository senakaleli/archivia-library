package com.senakaleli.archivia_library.controller;

import com.senakaleli.archivia_library.dto.DtoBook;
import com.senakaleli.archivia_library.dto.DtoBookIU;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/books")
public interface IRestBookController {

    @GetMapping("/list")
    ResponseEntity<Page<DtoBook>> getAll(Pageable pageable);

    @GetMapping("/{id}")
    ResponseEntity<DtoBook> getById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<DtoBook> create(@Valid @RequestBody DtoBookIU dtoBookIU);

    @PutMapping("/{id}")
    ResponseEntity<DtoBook> update(@PathVariable Long id, @Valid @RequestBody DtoBookIU dtoBookIU);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id);

}

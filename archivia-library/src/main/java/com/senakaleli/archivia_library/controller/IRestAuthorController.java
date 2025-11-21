package com.senakaleli.archivia_library.controller;

import com.senakaleli.archivia_library.dto.DtoAuthor;
import com.senakaleli.archivia_library.dto.DtoAuthorIU;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/authors")
public interface IRestAuthorController {

    @GetMapping
    ResponseEntity<List<DtoAuthor>> getAll();

    @GetMapping("/{id}")
    ResponseEntity<DtoAuthor> getById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<DtoAuthor> create(@Valid @RequestBody DtoAuthorIU dtoAuthorIU);

    @PutMapping("/{id}")
    ResponseEntity<DtoAuthor> update(@PathVariable Long id, @Valid @RequestBody DtoAuthorIU dtoAuthorIU);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id);

    @GetMapping("/search")
    ResponseEntity<List<DtoAuthor>> searchByName(@RequestParam String name);

}

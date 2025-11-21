package com.senakaleli.archivia_library.controller;

import com.senakaleli.archivia_library.dto.DtoCategory;
import com.senakaleli.archivia_library.dto.DtoCategoryIU;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/categories")
public interface IRestCategoryController {

    @GetMapping
    ResponseEntity<List<DtoCategory>> getAll();

    @GetMapping("/{id}")
    ResponseEntity<DtoCategory> getById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<DtoCategory> create(@Valid @RequestBody DtoCategoryIU dtoCategoryIU);

    @PutMapping("/{id}")
    ResponseEntity<DtoCategory> update(@PathVariable Long id, @Valid @RequestBody DtoCategoryIU dtoCategoryIU);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id);


}

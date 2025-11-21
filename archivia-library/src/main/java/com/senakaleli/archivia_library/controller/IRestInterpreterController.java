package com.senakaleli.archivia_library.controller;

import com.senakaleli.archivia_library.dto.DtoInterpreter;
import com.senakaleli.archivia_library.dto.DtoInterpreterIU;
import jakarta.validation.Valid;
import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/interpreters")
public interface IRestInterpreterController {

    @GetMapping
    ResponseEntity<List<DtoInterpreter>> getAll();

    @GetMapping("/{id}")
    ResponseEntity<DtoInterpreter> getById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<DtoInterpreter> create(@Valid @RequestBody DtoInterpreterIU dtoInterpreterIU);

    @PutMapping("/{id}")
    ResponseEntity<DtoInterpreter> update(@PathVariable Long id, @Valid @RequestBody DtoInterpreterIU dtoInterpreterIU);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id);
}

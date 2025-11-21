package com.senakaleli.archivia_library.controller;

import com.senakaleli.archivia_library.dto.DtoMember;
import com.senakaleli.archivia_library.dto.DtoMemberIU;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/members")
public interface IRestMemberController {

    @GetMapping
    ResponseEntity<List<DtoMember>> getAll();

    @GetMapping("/{id}")
    ResponseEntity<DtoMember> getById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<DtoMember> create(@Valid @RequestBody DtoMemberIU dtoMemberIU);

    @PutMapping("/{id}")
    ResponseEntity<DtoMember> update(@PathVariable Long id, @Valid @RequestBody DtoMemberIU dtoMemberIU);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id);


}

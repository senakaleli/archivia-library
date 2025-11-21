package com.senakaleli.archivia_library.controller.impl;

import com.senakaleli.archivia_library.controller.IRestAuthorController;
import com.senakaleli.archivia_library.dto.DtoAuthor;
import com.senakaleli.archivia_library.dto.DtoAuthorIU;
import com.senakaleli.archivia_library.service.IAuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestAuthorControllerImpl implements IRestAuthorController {

    private final IAuthorService authorService;

    public RestAuthorControllerImpl(IAuthorService authorService) {
        this.authorService = authorService;
    }

    @Override
    public ResponseEntity<List<DtoAuthor>> getAll() {
        return ResponseEntity.ok(authorService.findAll());
    }

    @Override
    public ResponseEntity<DtoAuthor> getById(Long id) {
        return ResponseEntity.ok(authorService.findById(id));
    }

    @Override
    public ResponseEntity<DtoAuthor> create(DtoAuthorIU dtoAuthorIU) {
        return new ResponseEntity<>(authorService.create(dtoAuthorIU),HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DtoAuthor> update(Long id, DtoAuthorIU dtoAuthorIU) {
        return ResponseEntity.ok(authorService.update(id, dtoAuthorIU));
    }

    @Override
    public ResponseEntity<Void> deleteById(Long id) {
        authorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<DtoAuthor>> searchByName(String name) {
        return ResponseEntity.ok(authorService.searchByName(name));
    }
}

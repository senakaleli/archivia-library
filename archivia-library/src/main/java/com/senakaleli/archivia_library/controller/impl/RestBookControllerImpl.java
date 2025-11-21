package com.senakaleli.archivia_library.controller.impl;

import com.senakaleli.archivia_library.controller.IRestBookController;
import com.senakaleli.archivia_library.dto.DtoBook;
import com.senakaleli.archivia_library.dto.DtoBookIU;
import com.senakaleli.archivia_library.service.IBookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestBookControllerImpl implements IRestBookController {

    private final IBookService bookService;

    public RestBookControllerImpl(IBookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public ResponseEntity<Page<DtoBook>> getAll(Pageable pageable) {
        return ResponseEntity.ok(bookService.findAll(pageable));
    }

    @Override
    public ResponseEntity<DtoBook> getById(Long id) {
        return ResponseEntity.ok(bookService.findById(id));
    }

    @Override
    public ResponseEntity<DtoBook> create(DtoBookIU dtoBookIU) {
        return new ResponseEntity<>(bookService.create(dtoBookIU), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DtoBook> update(Long id, DtoBookIU dtoBookIU) {
        return ResponseEntity.ok(bookService.update(id, dtoBookIU));
    }

    @Override
    public ResponseEntity<Void> deleteById(Long id) {
        bookService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

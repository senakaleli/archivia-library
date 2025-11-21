package com.senakaleli.archivia_library.controller.impl;

import com.senakaleli.archivia_library.controller.IRestInterpreterController;
import com.senakaleli.archivia_library.dto.DtoInterpreter;
import com.senakaleli.archivia_library.dto.DtoInterpreterIU;
import com.senakaleli.archivia_library.service.IInterpreterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestInterpreterControllerImpl implements IRestInterpreterController {

    private final IInterpreterService interpreterService;

    public RestInterpreterControllerImpl(IInterpreterService interpreterService) {
        this.interpreterService = interpreterService;
    }

    @Override
    public ResponseEntity<List<DtoInterpreter>> getAll() {
        return ResponseEntity.ok(interpreterService.findAll());
    }

    @Override
    public ResponseEntity<DtoInterpreter> getById(Long id) {
        return ResponseEntity.ok(interpreterService.findById(id));
    }

    @Override
    public ResponseEntity<DtoInterpreter> create(DtoInterpreterIU dtoInterpreterIU) {
        return new ResponseEntity<>(interpreterService.create(dtoInterpreterIU), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DtoInterpreter> update(Long id, DtoInterpreterIU dtoInterpreterIU) {
        return ResponseEntity.ok(interpreterService.update(id, dtoInterpreterIU));
    }

    @Override
    public ResponseEntity<Void> deleteById(Long id) {
        interpreterService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

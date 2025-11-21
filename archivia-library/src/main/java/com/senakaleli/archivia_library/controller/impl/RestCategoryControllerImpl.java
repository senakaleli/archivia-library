package com.senakaleli.archivia_library.controller.impl;

import com.senakaleli.archivia_library.controller.IRestCategoryController;
import com.senakaleli.archivia_library.dto.DtoCategory;
import com.senakaleli.archivia_library.dto.DtoCategoryIU;
import com.senakaleli.archivia_library.service.ICategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestCategoryControllerImpl implements IRestCategoryController {

    private final ICategoryService categoryService;

    public RestCategoryControllerImpl(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public ResponseEntity<List<DtoCategory>> getAll() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @Override
    public ResponseEntity<DtoCategory> getById(Long id) {
        return ResponseEntity.ok(categoryService.findById(id));
    }

    @Override
    public ResponseEntity<DtoCategory> create(DtoCategoryIU dtoCategoryIU) {
        return new ResponseEntity<>(categoryService.create(dtoCategoryIU), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DtoCategory> update(Long id, DtoCategoryIU dtoCategoryIU) {
        return ResponseEntity.ok(categoryService.update(id, dtoCategoryIU));
    }

    @Override
    public ResponseEntity<Void> deleteById(Long id) {
        categoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

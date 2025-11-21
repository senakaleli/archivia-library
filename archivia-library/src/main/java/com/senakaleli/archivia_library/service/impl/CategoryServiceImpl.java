package com.senakaleli.archivia_library.service.impl;

import com.senakaleli.archivia_library.dto.DtoCategory;
import com.senakaleli.archivia_library.dto.DtoCategoryIU;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.exception.ResourceNotFoundException;
import com.senakaleli.archivia_library.mapper.CategoryMapper;
import com.senakaleli.archivia_library.model.Category;
import com.senakaleli.archivia_library.repository.CategoryRepository;
import com.senakaleli.archivia_library.service.ICategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements ICategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }


    @Override
    public DtoCategory findById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        return categoryMapper.toDto(category);
    }

    @Override
    public List<DtoCategory> findAll() {
        return categoryMapper.toDtoList(categoryRepository.findAll());
    }

    @Override
    public DtoCategory create(DtoCategoryIU dtoCategoryIU) {
        Category categoryEntity = categoryMapper.toEntity(dtoCategoryIU);
        Category savedCategory = categoryRepository.save(categoryEntity);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public DtoCategory update(Long id, DtoCategoryIU dtoCategoryIU) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        existingCategory.setName(dtoCategoryIU.getName());
        Category updatedCategory = categoryRepository.save(existingCategory);
        return categoryMapper.toDto(updatedCategory);
    }

    @Override
    public void deleteById(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND);
        }
        categoryRepository.deleteById(id);
    }
}

package com.senakaleli.archivia_library.mapper;

import com.senakaleli.archivia_library.dto.DtoCategory;
import com.senakaleli.archivia_library.dto.DtoCategoryIU;
import com.senakaleli.archivia_library.dto.DtoCategorySimple;
import com.senakaleli.archivia_library.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    DtoCategorySimple toSimpleDto(Category category);

    Category toEntity(DtoCategoryIU dto);

    DtoCategory toDto(Category entity);

    List<DtoCategory> toDtoList(List<Category> categoryList);

}

package com.senakaleli.archivia_library.mapper;

import com.senakaleli.archivia_library.dto.DtoAuthor;
import com.senakaleli.archivia_library.dto.DtoAuthorIU;
import com.senakaleli.archivia_library.dto.DtoAuthorSimple;
import com.senakaleli.archivia_library.dto.DtoBookSimple;
import com.senakaleli.archivia_library.model.Author;
import com.senakaleli.archivia_library.model.Book;
import org.mapstruct.Context;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    DtoAuthorSimple toSimpleDto(Author author);

    Author toEntity(DtoAuthorIU dto);

    @Mapping(target = "books", source = "books")
    DtoAuthor toDto(Author entity, @Context BookMapper bookMapper);

    default List<DtoBookSimple> mapBooksToSimpleDto(List<Book> books, @Context BookMapper bookMapper) {
        if (books == null) {
            return null;
        }
        return bookMapper.toSimpleDtoList(books);
    }

    List<DtoAuthor> toDtoList(List<Author> authorList);
}

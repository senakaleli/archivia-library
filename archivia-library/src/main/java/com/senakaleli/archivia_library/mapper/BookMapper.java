package com.senakaleli.archivia_library.mapper;

import com.senakaleli.archivia_library.dto.*;
import com.senakaleli.archivia_library.model.Author;
import com.senakaleli.archivia_library.model.Book;
import com.senakaleli.archivia_library.model.Interpreter;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface BookMapper {

    DtoBookSimple toSimpleDto(Book book);
    List<DtoBookSimple> toSimpleDtoList(List<Book> books);

    Book toEntity(DtoBookIU dto);

    @Mapping(target = "author", source = "author")
    @Mapping(target = "interpreter", source = "interpreter")
    @Mapping(target = "categories", source = "categories")
    DtoBook toDto(Book entity, @Context AuthorMapper authorMapper, @Context InterpreterMapper interpreterMapper);

    default DtoAuthorSimple mapAuthorToSimpleDto(Author author, @Context AuthorMapper authorMapper) {
        if (author == null) {
            return null;
        }
        return authorMapper.toSimpleDto(author);
    }

    default DtoInterpreterSimple mapInterpreterToSimpleDto(Interpreter interpreter, @Context InterpreterMapper interpreterMapper) {
        if (interpreter == null) {
            return null;
        }
        return interpreterMapper.toSimpleDto(interpreter);
    }

    List<DtoBook> toDtoList(List<Book> bookList);

}

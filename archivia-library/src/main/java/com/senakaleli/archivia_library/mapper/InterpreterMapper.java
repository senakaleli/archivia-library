package com.senakaleli.archivia_library.mapper;

import com.senakaleli.archivia_library.dto.DtoInterpreter;
import com.senakaleli.archivia_library.dto.DtoInterpreterIU;
import com.senakaleli.archivia_library.dto.DtoInterpreterSimple;
import com.senakaleli.archivia_library.model.Interpreter;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InterpreterMapper {

    DtoInterpreterSimple toSimpleDto(Interpreter interpreter);

    Interpreter toEntity(DtoInterpreterIU dto);

    @Mapping(target = "books", source = "books")
    DtoInterpreter toDto(Interpreter entity, @Context BookMapper bookMapper);

    List<DtoInterpreter> toDtoList(List<Interpreter> interpreterList);

}

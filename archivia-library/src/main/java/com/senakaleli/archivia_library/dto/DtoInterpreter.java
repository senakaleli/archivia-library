package com.senakaleli.archivia_library.dto;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DtoInterpreter extends DtoBase{

    private String name;

    private List<DtoBookSimple> books;
}

package com.senakaleli.archivia_library.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DtoAuthor extends DtoBase{

    private String name;

    private String country;

    private List<DtoBookSimple> books;

}

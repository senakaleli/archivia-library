package com.senakaleli.archivia_library.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DtoBook extends DtoBase {

    private String title;

    private String isbn;

    private String language;

    private int publicationYear;

    private int stock;

    private DtoAuthorSimple author;

    private DtoInterpreterSimple interpreter;

    private List<DtoCategorySimple> categories;
}

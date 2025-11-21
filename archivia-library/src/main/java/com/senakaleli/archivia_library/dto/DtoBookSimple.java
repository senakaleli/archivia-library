package com.senakaleli.archivia_library.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DtoBookSimple extends DtoBase {

    private String title;

    private String isbn;

    private List<DtoCategorySimple> categories;
}

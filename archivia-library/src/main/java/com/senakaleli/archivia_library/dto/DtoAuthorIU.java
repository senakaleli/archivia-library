package com.senakaleli.archivia_library.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoAuthorIU {

    @NotNull(message = "Yazar adı boş bırakılamaz.")
    private String name;

    private String country;
}

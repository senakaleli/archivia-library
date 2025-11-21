package com.senakaleli.archivia_library.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoCategoryIU {

    @NotNull(message = "Kategori adı boş bırakılamaz.")
    @Size(min = 2, max = 100, message = "Kategori adı 2 ila 100 karakter arasında olmalıdır.")
    private String name;
}

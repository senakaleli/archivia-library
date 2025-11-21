package com.senakaleli.archivia_library.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoInterpreterIU {

    @NotNull(message = "Çevirmen adı boş bırakılamaz.")
    private String name;


}

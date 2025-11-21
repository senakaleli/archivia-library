package com.senakaleli.archivia_library.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoMemberIU {

    @NotNull(message = "Üye adı boş bırakılamaz.")
    private String name;

    @NotNull(message = "Üye telefonu boş bırakılamaz.")
    private String phone;

    private String email;
}

package com.senakaleli.archivia_library.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class DtoBookLoanIU {

    @NotNull(message = "Kitap ID'si boş olamaz")
    private Long bookId;

    @NotNull(message = "Üye ID'si boş olamaz")
    private Long memberId;

//    @NotNull(message = "İade tarihi boş olamaz")
//    @Future(message = "İade tarihi gelecek bir tarih olmalıdır")
//    private Date returnDate;
}

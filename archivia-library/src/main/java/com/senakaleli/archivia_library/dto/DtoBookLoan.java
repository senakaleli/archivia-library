package com.senakaleli.archivia_library.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DtoBookLoan extends DtoBase {

    private LocalDate loanDate;

    private LocalDate returnDate;

    private LocalDate actualReturnDate;

    private DtoMemberSimple member;

    private DtoBookSimple book;
}

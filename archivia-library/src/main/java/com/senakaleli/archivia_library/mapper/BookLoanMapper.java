package com.senakaleli.archivia_library.mapper;

import com.senakaleli.archivia_library.dto.DtoBookLoan;
import com.senakaleli.archivia_library.dto.DtoBookLoanIU;
import com.senakaleli.archivia_library.model.BookLoan;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {MemberMapper.class, BookMapper.class})
public interface BookLoanMapper {

    BookLoan toEntity(DtoBookLoanIU dto);

    DtoBookLoan toDto(BookLoan entity);

    List<DtoBookLoan> toDtoList(List<BookLoan> bookLoanList);

}

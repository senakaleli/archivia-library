package com.senakaleli.archivia_library.mapper;

import com.senakaleli.archivia_library.dto.DtoMember;
import com.senakaleli.archivia_library.dto.DtoMemberIU;
import com.senakaleli.archivia_library.dto.DtoMemberSimple;
import com.senakaleli.archivia_library.model.Member;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    DtoMemberSimple toSimpleDto(Member member);

    Member toEntity(DtoMemberIU dto);

    DtoMember toDto(Member entity);

    List<DtoMember> toDtoList(List<Member> memberList);

}

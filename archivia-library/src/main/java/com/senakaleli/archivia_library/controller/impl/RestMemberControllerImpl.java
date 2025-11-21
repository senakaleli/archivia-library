package com.senakaleli.archivia_library.controller.impl;

import com.senakaleli.archivia_library.controller.IRestMemberController;
import com.senakaleli.archivia_library.dto.DtoMember;
import com.senakaleli.archivia_library.dto.DtoMemberIU;
import com.senakaleli.archivia_library.service.IMemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestMemberControllerImpl implements IRestMemberController {

    private final IMemberService memberService;

    public RestMemberControllerImpl(IMemberService memberService) {
        this.memberService = memberService;
    }

    @Override
    public ResponseEntity<List<DtoMember>> getAll() {
        return ResponseEntity.ok(memberService.findAll());
    }

    @Override
    public ResponseEntity<DtoMember> getById(Long id) {
        return ResponseEntity.ok(memberService.findById(id));
    }

    @Override
    public ResponseEntity<DtoMember> create(DtoMemberIU dtoMemberIU) {
        return new ResponseEntity<>(memberService.create(dtoMemberIU), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DtoMember> update(Long id, DtoMemberIU dtoMemberIU) {
        return ResponseEntity.ok(memberService.update(id, dtoMemberIU));
    }

    @Override
    public ResponseEntity<Void> deleteById(Long id) {
        memberService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

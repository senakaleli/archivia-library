package com.senakaleli.archivia_library.service.impl;

import com.senakaleli.archivia_library.dto.DtoMember;
import com.senakaleli.archivia_library.dto.DtoMemberIU;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.exception.ResourceNotFoundException;
import com.senakaleli.archivia_library.mapper.MemberMapper;
import com.senakaleli.archivia_library.model.Member;
import com.senakaleli.archivia_library.repository.MemberRepository;
import com.senakaleli.archivia_library.service.IMemberService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements IMemberService {

    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    public MemberServiceImpl(MemberRepository memberRepository, MemberMapper memberMapper) {
        this.memberRepository = memberRepository;
        this.memberMapper = memberMapper;
    }

    @Override
    public DtoMember findById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        return memberMapper.toDto(member);
    }

    @Override
    public List<DtoMember> findAll() {
        return memberMapper.toDtoList(memberRepository.findAll());
    }

    @Override
    public DtoMember create(DtoMemberIU dtoMemberIU) {
        Member memberEntity = memberMapper.toEntity(dtoMemberIU);
        Member savedMember = memberRepository.save(memberEntity);
        return memberMapper.toDto(savedMember);
    }

    @Override
    public DtoMember update(Long id, DtoMemberIU dtoMemberIU) {
        Member existingMember = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        existingMember.setName(dtoMemberIU.getName());
        existingMember.setPhone(dtoMemberIU.getPhone());
        existingMember.setEmail(dtoMemberIU.getEmail());

        Member updatedMember = memberRepository.save(existingMember);
        return memberMapper.toDto(updatedMember);
    }

    @Override
    public void deleteById(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND);
        }
        memberRepository.deleteById(id);
    }
}

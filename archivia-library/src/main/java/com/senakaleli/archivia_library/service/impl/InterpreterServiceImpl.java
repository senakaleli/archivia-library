package com.senakaleli.archivia_library.service.impl;

import com.senakaleli.archivia_library.dto.DtoInterpreter;
import com.senakaleli.archivia_library.dto.DtoInterpreterIU;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.exception.ResourceNotFoundException;
import com.senakaleli.archivia_library.mapper.BookMapper;
import com.senakaleli.archivia_library.mapper.InterpreterMapper;
import com.senakaleli.archivia_library.model.Interpreter;
import com.senakaleli.archivia_library.repository.InterpreterRepository;
import com.senakaleli.archivia_library.service.IInterpreterService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterpreterServiceImpl implements IInterpreterService {

    private final InterpreterRepository interpreterRepository;
    private final InterpreterMapper interpreterMapper;
    private final BookMapper bookMapper;

    public InterpreterServiceImpl(InterpreterRepository interpreterRepository, InterpreterMapper interpreterMapper, BookMapper bookMapper) {
        this.interpreterRepository = interpreterRepository;
        this.interpreterMapper = interpreterMapper;
        this.bookMapper = bookMapper;
    }


    @Override
    public DtoInterpreter findById(Long id) {
        Interpreter interpreter = interpreterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        return interpreterMapper.toDto(interpreter, bookMapper);
    }

    @Override
    public List<DtoInterpreter> findAll() {
        return interpreterMapper.toDtoList(interpreterRepository.findAll());
    }

    @Override
    public DtoInterpreter create(DtoInterpreterIU dtoInterpreterIU) {
        Interpreter interpreterEntity = interpreterMapper.toEntity(dtoInterpreterIU);
        Interpreter savedInterpreter = interpreterRepository.save(interpreterEntity);
        return interpreterMapper.toDto(savedInterpreter, bookMapper);
    }

    @Override
    public DtoInterpreter update(Long id, DtoInterpreterIU dtoInterpreterIU) {
        Interpreter existingInterpreter = interpreterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        existingInterpreter.setName(dtoInterpreterIU.getName());

        Interpreter updatedInterpreter = interpreterRepository.save(existingInterpreter);
        return interpreterMapper.toDto(updatedInterpreter, bookMapper);
    }

    @Override
    public void deleteById(Long id) {
        if (!interpreterRepository.existsById(id)) {
            throw new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND);
        }
        interpreterRepository.deleteById(id);

    }

    @Override
    public List<DtoInterpreter> searchByName(String name) {
        return interpreterMapper.toDtoList(interpreterRepository.findByNameContainingIgnoreCase(name));
    }
}

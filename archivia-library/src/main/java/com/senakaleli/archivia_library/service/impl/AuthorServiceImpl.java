package com.senakaleli.archivia_library.service.impl;

import com.senakaleli.archivia_library.dto.DtoAuthor;
import com.senakaleli.archivia_library.dto.DtoAuthorIU;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.exception.ResourceNotFoundException;
import com.senakaleli.archivia_library.mapper.AuthorMapper;
import com.senakaleli.archivia_library.mapper.BookMapper;
import com.senakaleli.archivia_library.model.Author;
import com.senakaleli.archivia_library.repository.AuthorRepository;
import com.senakaleli.archivia_library.service.IAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements IAuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;
    private final BookMapper bookMapper;

    public AuthorServiceImpl(AuthorRepository authorRepository, AuthorMapper authorMapper, BookMapper bookMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
        this.bookMapper = bookMapper;
    }


    @Override
    public DtoAuthor findById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        return authorMapper.toDto(author, bookMapper);
    }

    @Override
    public List<DtoAuthor> findAll() {
        return authorRepository.findAll().stream()
                .map(author -> authorMapper.toDto(author, bookMapper))
                .toList();
    }

    @Override
    public DtoAuthor create(DtoAuthorIU dtoAuthorIU) {
        Author authorEntity = authorMapper.toEntity(dtoAuthorIU);
        Author savedAuthor = authorRepository.save(authorEntity);
        return authorMapper.toDto(savedAuthor, bookMapper);
    }

    @Override
    public DtoAuthor update(Long id, DtoAuthorIU dtoAuthorIU) {
        Author existingAuthor = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        existingAuthor.setName(dtoAuthorIU.getName());
        existingAuthor.setCountry(dtoAuthorIU.getCountry());

        Author updatedAuthor = authorRepository.save(existingAuthor);
        return authorMapper.toDto(updatedAuthor, bookMapper);
    }

    @Override
    public void deleteById(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND);
        }
        authorRepository.deleteById(id);
    }

    @Override
    public List<DtoAuthor> searchByName(String name) {
        return authorMapper.toDtoList(authorRepository.findByNameContainingIgnoreCase(name));
    }
}

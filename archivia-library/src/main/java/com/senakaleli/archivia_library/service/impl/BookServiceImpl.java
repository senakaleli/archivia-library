package com.senakaleli.archivia_library.service.impl;

import com.senakaleli.archivia_library.dto.DtoBook;
import com.senakaleli.archivia_library.dto.DtoBookIU;
import com.senakaleli.archivia_library.exception.BadRequestException;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.exception.ResourceNotFoundException;
import com.senakaleli.archivia_library.mapper.AuthorMapper;
import com.senakaleli.archivia_library.mapper.BookMapper;
import com.senakaleli.archivia_library.mapper.InterpreterMapper;
import com.senakaleli.archivia_library.model.Author;
import com.senakaleli.archivia_library.model.Book;
import com.senakaleli.archivia_library.model.Category;
import com.senakaleli.archivia_library.model.Interpreter;
import com.senakaleli.archivia_library.repository.AuthorRepository;
import com.senakaleli.archivia_library.repository.BookRepository;
import com.senakaleli.archivia_library.repository.CategoryRepository;
import com.senakaleli.archivia_library.repository.InterpreterRepository;
import com.senakaleli.archivia_library.service.IBookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements IBookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final AuthorRepository authorRepository;
    private final InterpreterRepository interpreterRepository;
    private final CategoryRepository categoryRepository;
    private final AuthorMapper authorMapper;
    private final InterpreterMapper interpreterMapper;

    public BookServiceImpl(BookRepository bookRepository, BookMapper bookMapper, AuthorRepository authorRepository, InterpreterRepository interpreterRepository, CategoryRepository categoryRepository, AuthorMapper authorMapper, InterpreterMapper interpreterMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
        this.authorRepository = authorRepository;
        this.interpreterRepository = interpreterRepository;
        this.categoryRepository = categoryRepository;
        this.authorMapper = authorMapper;
        this.interpreterMapper = interpreterMapper;
    }


    @Override
    public DtoBook findById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        return bookMapper.toDto(book, authorMapper, interpreterMapper);
    }

    @Override
    public Page<DtoBook> findAll(Pageable pageable) {
        Page<Book> bookPage = bookRepository.findAll(pageable);
        return bookPage.map(book -> bookMapper.toDto(book, authorMapper, interpreterMapper));
    }

    @Override
    public DtoBook create(DtoBookIU dtoBookIU) {
        Author author = authorRepository.findById(dtoBookIU.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        Interpreter interpreter = null;
        if (dtoBookIU.getInterpreterId() != null) {
            interpreter = interpreterRepository.findById(dtoBookIU.getInterpreterId())
                    .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        }


        List<Category> categories = categoryRepository.findAllById(dtoBookIU.getCategoryIds());
        if (categories.size() != dtoBookIU.getCategoryIds().size()) {
            throw new BadRequestException(MessageType.VALIDATION_ERROR);
        }

        Book bookEntity = bookMapper.toEntity(dtoBookIU);
        bookEntity.setAuthor(author);
        bookEntity.setInterpreter(interpreter);
        bookEntity.setCategories(categories);

        Book savedBook = bookRepository.save(bookEntity);
        return bookMapper.toDto(savedBook, authorMapper, interpreterMapper);
    }

    @Override
    public DtoBook update(Long id, DtoBookIU dtoBookIU) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        existingBook.setTitle(dtoBookIU.getTitle());
        existingBook.setIsbn(dtoBookIU.getIsbn());
        existingBook.setLanguage(dtoBookIU.getLanguage());
        existingBook.setPublicationYear(dtoBookIU.getPublicationYear());
        existingBook.setStock(dtoBookIU.getStock());

        Author author = authorRepository.findById(dtoBookIU.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        existingBook.setAuthor(author);

        Interpreter interpreter = interpreterRepository.findById(dtoBookIU.getInterpreterId())
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        existingBook.setInterpreter(interpreter);

        List<Category> categories = categoryRepository.findAllById(dtoBookIU.getCategoryIds());
        if (categories.size() != dtoBookIU.getCategoryIds().size()) {
            throw new BadRequestException(MessageType.VALIDATION_ERROR);
        }
        existingBook.setCategories(categories);

        Book updatedBook = bookRepository.save(existingBook);
        return bookMapper.toDto(updatedBook, authorMapper, interpreterMapper);
    }

    @Override
    public void deleteById(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND);
        }
        bookRepository.deleteById(id);

    }
}

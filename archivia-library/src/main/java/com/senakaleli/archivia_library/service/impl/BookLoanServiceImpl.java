package com.senakaleli.archivia_library.service.impl;

import com.senakaleli.archivia_library.dto.DtoBookLoan;
import com.senakaleli.archivia_library.dto.DtoBookLoanIU;
import com.senakaleli.archivia_library.exception.BadRequestException;
import com.senakaleli.archivia_library.exception.MessageType;
import com.senakaleli.archivia_library.exception.ResourceNotFoundException;
import com.senakaleli.archivia_library.mapper.BookLoanMapper;
import com.senakaleli.archivia_library.mapper.MemberMapper;
import com.senakaleli.archivia_library.model.Book;
import com.senakaleli.archivia_library.model.BookLoan;
import com.senakaleli.archivia_library.model.Member;
import com.senakaleli.archivia_library.repository.BookLoanRepository;
import com.senakaleli.archivia_library.repository.BookRepository;
import com.senakaleli.archivia_library.repository.MemberRepository;
import com.senakaleli.archivia_library.service.IBookLoanService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class BookLoanServiceImpl implements IBookLoanService {

    private final BookLoanRepository bookLoanRepository;
    private final BookLoanMapper bookLoanMapper;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;


    public BookLoanServiceImpl(BookLoanRepository bookLoanRepository, BookLoanMapper bookLoanMapper, BookRepository bookRepository, MemberRepository memberRepository, BookRepository bookRepositoryForCreate) {
        this.bookLoanRepository = bookLoanRepository;
        this.bookLoanMapper = bookLoanMapper;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public DtoBookLoan findById(Long id) {
        BookLoan bookLoan = bookLoanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));
        return bookLoanMapper.toDto(bookLoan);
    }

    @Override
    public List<DtoBookLoan> findAll() {
        return bookLoanMapper.toDtoList(bookLoanRepository.findAll());
    }

    @Override
    @Transactional
    public DtoBookLoan create(DtoBookLoanIU dtoBookLoanIU) {
        Book bookToLoan = bookRepository.findById(dtoBookLoanIU.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        Member loaningMember = memberRepository.findById(dtoBookLoanIU.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.RECORD_NOT_FOUND));

        if (bookToLoan.getStock() <= 0) {
            throw new BadRequestException(MessageType.BOOK_NOT_AVAILABLE);
        }

        BookLoan newLoan = new BookLoan();
        newLoan.setBook(bookToLoan);
        newLoan.setMember(loaningMember);

        LocalDate loanDate = LocalDate.now(); // O anki tarihi al (sadece gün, ay, yıl)
        LocalDate returnDate = loanDate.plusDays(20);
        newLoan.setLoanDate(LocalDate.now());
        newLoan.setReturnDate(returnDate);

        bookToLoan.setStock(bookToLoan.getStock() - 1);

        bookRepository.save(bookToLoan);
        BookLoan savedLoan = bookLoanRepository.save(newLoan);

        return bookLoanMapper.toDto(savedLoan);
    }

    @Override
    @Transactional
    public DtoBookLoan returnBook(Long loanId) {
        BookLoan existingLoan = bookLoanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException(MessageType.LOAN_NOT_FOUND));

        if (existingLoan.getActualReturnDate() != null) {
            throw new BadRequestException(MessageType.BOOK_ALREADY_RETURNED);
        }

        existingLoan.setActualReturnDate(LocalDate.now());

        Book returnedBook = existingLoan.getBook();
        returnedBook.setStock(returnedBook.getStock() + 1);

        bookRepository.save(returnedBook);
        BookLoan savedLoan = bookLoanRepository.save(existingLoan);

        return bookLoanMapper.toDto(savedLoan);
    }


    @Override
    public void deleteById(Long id) {
        if (!bookLoanRepository.existsById(id)) {
            throw new ResourceNotFoundException(MessageType.LOAN_NOT_FOUND);
        }
        bookLoanRepository.deleteById(id);
    }
}

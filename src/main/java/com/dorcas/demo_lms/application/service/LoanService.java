package com.dorcas.demo_lms.application.service;

import com.dorcas.demo_lms.application.port.in.BorrowBookUseCase;
import com.dorcas.demo_lms.application.port.in.ReturnBookUseCase;
import com.dorcas.demo_lms.application.port.out.BookRepositoryPort;
import com.dorcas.demo_lms.application.port.out.LoanRepositoryPort;
import com.dorcas.demo_lms.application.port.out.UserRepositoryPort;
import com.dorcas.demo_lms.domain.exception.BookNotAvailableException;
import com.dorcas.demo_lms.domain.exception.BookNotFoundException;
import com.dorcas.demo_lms.domain.exception.LoanNotFoundException;
import com.dorcas.demo_lms.domain.exception.UserNotFoundException;
import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class LoanService implements BorrowBookUseCase, ReturnBookUseCase {

    private final LoanRepositoryPort loanRepositoryPort;
    private final BookRepositoryPort bookRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;

    @Override
    @Transactional
    public Loan borrowBook(Long userId, Long bookId) {
        User user = userRepositoryPort.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        Book book = bookRepositoryPort.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));

        if (!book.isAvailable()) {
            throw new BookNotAvailableException(bookId);
        }

        book.setAvailable(false);
        bookRepositoryPort.save(book);

        Loan loan = Loan.builder()
                .user(user)
                .book(book)
                .loanDate(LocalDate.now())
                .build();
        return loanRepositoryPort.save(loan);
    }

    @Override
    @Transactional
    public Loan returnBook(Long loanId) {
        Loan loan = loanRepositoryPort.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        Book book = loan.getBook();
        book.setAvailable(true);
        bookRepositoryPort.save(book);

        loan.setReturnDate(LocalDate.now());
        return loanRepositoryPort.save(loan);
    }
}

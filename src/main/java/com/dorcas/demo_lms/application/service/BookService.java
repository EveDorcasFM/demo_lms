package com.dorcas.demo_lms.application.service;

import com.dorcas.demo_lms.application.port.in.CreateBookUseCase;
import com.dorcas.demo_lms.application.port.in.DeleteBookUseCase;
import com.dorcas.demo_lms.application.port.in.GetBookUseCase;
import com.dorcas.demo_lms.application.port.in.UpdateBookUseCase;
import com.dorcas.demo_lms.application.port.out.BookRepositoryPort;
import com.dorcas.demo_lms.domain.exception.BookNotFoundException;
import com.dorcas.demo_lms.domain.model.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService implements CreateBookUseCase, UpdateBookUseCase, DeleteBookUseCase, GetBookUseCase {

    private final BookRepositoryPort bookRepositoryPort;

    @Override
    public Book createBook(Book book) {
        return bookRepositoryPort.save(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        if (!bookRepositoryPort.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        book.setId(id);
        return bookRepositoryPort.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepositoryPort.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        bookRepositoryPort.deleteById(id);
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepositoryPort.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepositoryPort.findAll();
    }
}

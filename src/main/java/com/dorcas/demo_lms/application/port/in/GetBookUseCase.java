package com.dorcas.demo_lms.application.port.in;

import java.util.List;

import com.dorcas.demo_lms.domain.model.Book;

public interface GetBookUseCase {
    Book getBookById(Long id);
    List<Book> getAllBooks();
}

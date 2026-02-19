package com.dorcas.demo_lms.application.port.in;

import com.dorcas.demo_lms.domain.model.Book;

public interface UpdateBookUseCase {
    Book updateBook(Long id, Book book);
}

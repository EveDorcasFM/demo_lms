package com.dorcas.demo_lms.application.port.in;

import com.dorcas.demo_lms.domain.model.Book;

public interface CreateBookUseCase {
    Book createBook(Book book);
}

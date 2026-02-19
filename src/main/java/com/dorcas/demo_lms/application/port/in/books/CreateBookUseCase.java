package com.dorcas.demo_lms.application.port.in.books;

import com.dorcas.demo_lms.domain.model.Book;

public interface CreateBookUseCase {

  Book createBook(Book book);

}

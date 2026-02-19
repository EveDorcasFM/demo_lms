package com.dorcas.demo_lms.application.port.in.books;

import com.dorcas.demo_lms.domain.model.Book;

import java.util.List;

public interface GetBookUseCase {

  Book getBookById(Long id);

  List<Book> getAllBooks();

}

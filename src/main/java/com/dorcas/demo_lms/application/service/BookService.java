package com.dorcas.demo_lms.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dorcas.demo_lms.application.port.in.books.CreateBookUseCase;
import com.dorcas.demo_lms.application.port.in.books.DeleteBookUseCase;
import com.dorcas.demo_lms.application.port.in.books.GetBookUseCase;
import com.dorcas.demo_lms.application.port.in.books.UpdateBookUseCase;
import com.dorcas.demo_lms.application.port.out.BookRepositoryPort;
import com.dorcas.demo_lms.domain.exception.BookNotFoundException;
import com.dorcas.demo_lms.domain.model.Book;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService implements CreateBookUseCase, UpdateBookUseCase, DeleteBookUseCase, GetBookUseCase {

  private final BookRepositoryPort bookRepositoryPort;

  @Transactional
  @Override
  public Book createBook(Book book) {
    return bookRepositoryPort.save(book);
  }

  @Transactional
  @Override
  public Book updateBook(Long id, Book book) {
    if (!bookRepositoryPort.existsById(id)) {
      throw new BookNotFoundException(id);
    }
    book.setId(id);
    return bookRepositoryPort.save(book);
  }

  @Transactional
  @Override
  public void deleteBook(Long id) {
    if (!bookRepositoryPort.existsById(id)) {
      throw new BookNotFoundException(id);
    }
    bookRepositoryPort.deleteById(id);
  }

  @Transactional(readOnly = true)
  @Override
  public Book getBookById(Long id) {
    return bookRepositoryPort.findById(id)
      .orElseThrow(() -> new BookNotFoundException(id));
  }

  @Transactional(readOnly = true)
  @Override
  public List<Book> getAllBooks() {
    return bookRepositoryPort.findAll();
  }

}

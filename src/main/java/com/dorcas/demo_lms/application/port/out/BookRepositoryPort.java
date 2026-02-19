package com.dorcas.demo_lms.application.port.out;

import java.util.List;
import java.util.Optional;

import com.dorcas.demo_lms.domain.model.Book;

public interface BookRepositoryPort {
    Book save(Book book);
    Optional<Book> findById(Long id);
    List<Book> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}

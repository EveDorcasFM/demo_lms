package com.dorcas.demo_lms.infrastructure.persistence.adapter;

import com.dorcas.demo_lms.application.port.out.BookRepositoryPort;
import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.infrastructure.persistence.entity.BookEntity;
import com.dorcas.demo_lms.infrastructure.persistence.mapper.BookEntityMapper;
import com.dorcas.demo_lms.infrastructure.persistence.repository.JpaBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BookRepositoryAdapter implements BookRepositoryPort {

  private final JpaBookRepository jpaBookRepository;
  private final BookEntityMapper mapper;

  @Override
  public Book save(Book book) {
    BookEntity bookEntity = mapper.toEntity(book);
    BookEntity savedBookEntity = jpaBookRepository.save(bookEntity);
    return mapper.toDomain(savedBookEntity);
  }

  @Override
  public Optional<Book> findById(Long id) {
    return jpaBookRepository.findById(id).map(mapper::toDomain);
  }

  @Override
  public List<Book> findAll() {
    return jpaBookRepository.findAll().stream()
      .map(mapper::toDomain)
      .collect(Collectors.toList());
  }

  @Override
  public void deleteById(Long id) {
    jpaBookRepository.deleteById(id);
  }

  @Override
  public boolean existsById(Long id) {
    return jpaBookRepository.existsById(id);
  }

}

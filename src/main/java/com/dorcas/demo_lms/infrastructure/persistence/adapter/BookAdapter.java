package com.dorcas.demo_lms.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.dorcas.demo_lms.application.port.out.BookRepositoryPort;
import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.infrastructure.persistence.entity.BookEntity;
import com.dorcas.demo_lms.infrastructure.persistence.mapper.BookEntityMapper;
import com.dorcas.demo_lms.infrastructure.persistence.repository.JpaBookRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookAdapter implements BookRepositoryPort {

    private final JpaBookRepository jpaBookRepository;
    private final BookEntityMapper mapper;

    @Override
    public Book save(Book book) {
        BookEntity entity = mapper.toEntity(book);
        BookEntity savedEntity = jpaBookRepository.save(entity);
        return mapper.toDomain(savedEntity);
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

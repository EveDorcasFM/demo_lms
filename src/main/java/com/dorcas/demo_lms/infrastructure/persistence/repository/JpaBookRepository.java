package com.dorcas.demo_lms.infrastructure.persistence.repository;

import com.dorcas.demo_lms.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaBookRepository extends JpaRepository<BookEntity, Long> {

}

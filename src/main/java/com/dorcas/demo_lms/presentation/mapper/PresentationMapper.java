package com.dorcas.demo_lms.presentation.mapper;

import org.springframework.stereotype.Component;

import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.domain.model.Loan;
import com.dorcas.demo_lms.domain.model.User;
import com.dorcas.demo_lms.presentation.dto.BookCreateRequest;
import com.dorcas.demo_lms.presentation.dto.BookResponse;
import com.dorcas.demo_lms.presentation.dto.BookUpdateRequest;
import com.dorcas.demo_lms.presentation.dto.LoanResponse;
import com.dorcas.demo_lms.presentation.dto.UserCreateRequest;
import com.dorcas.demo_lms.presentation.dto.UserResponse;
import com.dorcas.demo_lms.presentation.dto.UserUpdateRequest;

@Component
public class PresentationMapper {

    public User toDomain(UserCreateRequest request) {
        if (request == null) return null;
        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .build();
    }

    public User toDomain(UserUpdateRequest request) {
        if (request == null) return null;
        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .build();
    }

    public UserResponse toResponse(User domain) {
        if (domain == null) return null;
        return UserResponse.builder()
                .id(domain.getId())
                .firstName(domain.getFirstName())
                .lastName(domain.getLastName())
                .email(domain.getEmail())
                .build();
    }

    public Book toDomain(BookCreateRequest request) {
        if (request == null) return null;
        return Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .available(true) // Default to available
                .build();
    }

    public Book toDomain(BookUpdateRequest request) {
        if (request == null) return null;
        return Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .build();
    }

    public BookResponse toResponse(Book domain) {
        if (domain == null) return null;
        return BookResponse.builder()
                .id(domain.getId())
                .title(domain.getTitle())
                .author(domain.getAuthor())
                .isbn(domain.getIsbn())
                .available(domain.isAvailable())
                .build();
    }

    public LoanResponse toResponse(Loan domain) {
        if (domain == null) return null;
        return LoanResponse.builder()
                .id(domain.getId())
                .userId(domain.getUser().getId())
                .bookId(domain.getBook().getId())
                .loanDate(domain.getLoanDate())
                .returnDate(domain.getReturnDate())
                .build();
    }
}

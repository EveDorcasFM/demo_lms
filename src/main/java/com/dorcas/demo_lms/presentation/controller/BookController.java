package com.dorcas.demo_lms.presentation.controller;

import com.dorcas.demo_lms.application.port.in.CreateBookUseCase;
import com.dorcas.demo_lms.application.port.in.DeleteBookUseCase;
import com.dorcas.demo_lms.application.port.in.GetBookUseCase;
import com.dorcas.demo_lms.application.port.in.UpdateBookUseCase;
import com.dorcas.demo_lms.domain.model.Book;
import com.dorcas.demo_lms.presentation.dto.BookCreateRequest;
import com.dorcas.demo_lms.presentation.dto.BookResponse;
import com.dorcas.demo_lms.presentation.dto.BookUpdateRequest;
import com.dorcas.demo_lms.presentation.mapper.BookDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

  private final CreateBookUseCase createBookUseCase;
  private final UpdateBookUseCase updateBookUseCase;
  private final DeleteBookUseCase deleteBookUseCase;
  private final GetBookUseCase getBookUseCase;
  private final BookDtoMapper mapper;

  @PostMapping
  public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookCreateRequest request) {
    Book book = mapper.toDomain(request);
    Book createdBook = createBookUseCase.createBook(book);
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(mapper.toResponse(createdBook));
  }

  @PutMapping("/{id}")
  public ResponseEntity<BookResponse> updateBook(@PathVariable Long id, @Valid @RequestBody BookUpdateRequest request) {
    Book book = mapper.toDomain(request);
    Book updatedBook = updateBookUseCase.updateBook(id, book);
    return ResponseEntity
      .status(HttpStatus.OK)
      .body(mapper.toResponse(updatedBook));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
    deleteBookUseCase.deleteBook(id);
    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
    Book book = getBookUseCase.getBookById(id);
    return ResponseEntity.status(HttpStatus.OK).body(mapper.toResponse(book));
  }

  @GetMapping
  public ResponseEntity<List<BookResponse>> getAllBooks() {
    List<Book> books = getBookUseCase.getAllBooks();
    List<BookResponse> response = books.stream()
      .map(mapper::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

}

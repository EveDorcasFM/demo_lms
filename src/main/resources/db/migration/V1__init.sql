CREATE TABLE books (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(100) NOT NULL,
  author VARCHAR(50) NOT NULL,
  isbn VARCHAR(13) NOT NULL UNIQUE,
  available BOOLEAN NOT NULL
);
CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  first_name VARCHAR(50) NOT NULL,
  last_name VARCHAR(50) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE
);
CREATE TABLE loans (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL,
  book_id BIGINT NOT NULL,
  loan_date DATE NOT NULL,
  return_date DATE,
  penalty DOUBLE PRECISION,
  CONSTRAINT fk_loans_users FOREIGN KEY (user_id) REFERENCES users (id),
  CONSTRAINT fk_loans_books FOREIGN KEY (book_id) REFERENCES books (id)
);
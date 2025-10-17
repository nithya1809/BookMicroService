package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Book;

public interface BookRepository extends JpaRepository<Book,Long>{

	@Query("SELECT b FROM Book b WHERE b.isbn=:isbn")
	public Optional<Book> findByIsbn(@Param("isbn") Long isbn);
}

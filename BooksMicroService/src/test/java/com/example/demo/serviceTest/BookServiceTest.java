package com.example.demo.serviceTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import com.example.demo.service.BookService;

public class BookServiceTest {
	
	@Mock
	private BookRepository bookRepository;
	
	@InjectMocks
	private BookService bookService;
	
	private Book book;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		book=new Book();
		book.setId(1L);
		book.setIsbn(1001L);
		book.setTitle("Hamlet");
		book.setAuthor("Shakespeare");
		book.setQuantity(10);
	}
	@Test
	void test_add_new_book_success() {
		when (bookRepository.save(book)).thenReturn(book);
		Book savedBook=bookService.addBook(book);
		assertNotNull(savedBook);
		assertThat("Hamlet".equals(savedBook.getTitle()));
		assertEquals(1L,savedBook.getId());
		assertEquals(1001L,savedBook.getIsbn());
		assertThat("Shakespeare".equals(savedBook.getAuthor()));
		assertEquals(10,savedBook.getQuantity());
		verify(bookRepository,times(1)).save(any(Book.class));
	}
	
	@Test
	void get_book_by_isbn_found() {
		when(bookRepository.findByIsbn(1001L)).thenReturn(Optional.of(book));
		Optional<Book> existingBook=bookService.retrieveBook(1001L);
		assertThat(existingBook).isPresent();
		assertThat((existingBook.get().getIsbn())==1001L);
		assertThat(existingBook.get().getAuthor()).isEqualTo("Shakespeare");
		assertThat(existingBook.get().getTitle()).isEqualTo("Hamlet");
		assertThat(existingBook.get().getId()==1L);
		assertThat(existingBook.get().getQuantity()==10);
	}
	@Test
	void get_book_by_isbn_not_found() {
		when(bookRepository.findByIsbn(1002L)).thenReturn(Optional.empty());
		Optional<Book> noBook=bookService.retrieveBook(1002L);
		assertThat(noBook).isEmpty();
	}
	@Test
	void test_reduce_quantity_success() {
		Long isbn=1001L;
		int quantity=1;
		int initialQuantity=book.getQuantity();
		
		when(bookRepository.findByIsbn(isbn)).thenReturn(Optional.of(book));
		when(bookRepository.save(book)).thenReturn(book);
		
		boolean res=bookService.reduceQuantity(isbn,quantity);
		assertThat(res).isTrue();
		assertEquals(initialQuantity-quantity,book.getQuantity());
		verify(bookRepository,times(1)).save(book);
	}
	

}

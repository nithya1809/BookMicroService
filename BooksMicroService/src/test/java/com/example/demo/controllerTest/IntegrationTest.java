package com.example.demo.controllerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
 
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
 
@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
public class IntegrationTest {
	
	@Autowired
	private TestRestTemplate restTemplate;
	@Autowired
	private BookRepository bookRepository;
	private Book book;
	@BeforeEach
	public void setup()
	{
		bookRepository.deleteAll();
		book=new Book();
		book.setIsbn(1001L);
		book.setTitle("Hamlet");
		book.setAuthor("Shakespeare");
		book.setQuantity(10);
		bookRepository.save(book);
	}
	@Test
	public void test_controller_add_book()
	{
		Book newBook=new Book();
		newBook.setIsbn(1002L);
		newBook.setTitle("Metamorphosis");
		newBook.setAuthor("Kafka");
		newBook.setQuantity(10);
		
		ResponseEntity<Book> response=restTemplate.postForEntity("/books/addBook", newBook, Book.class);
		assertEquals(HttpStatus.CREATED,response.getStatusCode());
		assertEquals(1002L,response.getBody().getIsbn());
	}
	
	@Test
	public void test_controller_get_book_ok()
	{
		ResponseEntity<Book> response=restTemplate.getForEntity("/books/1001",Book.class);
		assertEquals(HttpStatus.OK,response.getStatusCode());
		assertEquals("Hamlet",response.getBody().getTitle());
	}
 
	@Test
	public void test_controller_get_book_404()
	{
		ResponseEntity<String> response=restTemplate.getForEntity("/book/1003", String.class);
		assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
	}
}

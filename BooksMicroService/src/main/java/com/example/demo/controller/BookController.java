package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/books")
@Tag(name="BookController",description="Handles all the endpoints for BookMicroservice")
public class BookController {
	@Autowired
	private BookService bookService;
	
	
	@Operation(summary="Get all the books",description="Returns all books")
	@ApiResponse(responseCode="200",description="Found all books")
	@GetMapping
	public List<Book> getAll(){
		return bookService.getAll();
	}
	
	@Operation(summary="Get books by their ISBN",description="Returns a book with the given ISBN if found")
	@ApiResponses(value= {
			@ApiResponse(responseCode="200",description="Found the book with given ISBN"
					,content=@Content(mediaType="application/json")),
			@ApiResponse(responseCode="404",description="Book not found")
	})
	@GetMapping("/{isbn}")
	public Optional<Book> getBookByIsbn(@Parameter(description="ISBN of the required book", required=true,example="1001")
			@PathVariable("isbn") Long isbn) {
		return bookService.retrieveBook(isbn);
	}
	
	@Operation(summary="Add book to the database")
	@ApiResponses(value= {
			@ApiResponse(responseCode="201",description="Added the book successfully"),
			@ApiResponse(responseCode="400",description="Invalid data entered")
	})
	@PostMapping("/addBook")
	public ResponseEntity<Book> addBook(@Parameter(description="Give the details of the book to be added",
												required=true,
												example="{\"title\":\"Metamorphosis\",\"author\":\"Franz Kafka\",\"isbn\":\"1001\",\"quantity\":\"5\"}")
			@RequestBody Book book){
		Book savedBook=bookService.addBook(book);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
	}
	
	
	@Operation(summary="Reduce quantity",description="Reduce the quantity of the books when borrowed")
	@ApiResponses(value= {
			@ApiResponse(responseCode="200",description="Quantity reduced sucessfully"),
			@ApiResponse(responseCode="400",description="Inavlid input format")
	})
	@PutMapping("/{isbn}/reduceQuantity")
	public ResponseEntity<String> reduceQuantity(@Parameter(description="ISBN of the book being borrowed to reduce quantity",
													required=true,
													example="1001")
			@PathVariable("isbn")Long isbn, @Parameter(description="Quantity to be reduced",
														required=true,
														example="3")
			@RequestParam("quantity") int quantity){
		boolean success=bookService.reduceQuantity(isbn, quantity);
		if(success) {
			return ResponseEntity.status(HttpStatus.OK).body("Retrieved book successfully");
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No enough quantity");
		}
	}
	
	@PostMapping("/uploadimage/{isbn}")
    public ResponseEntity<Book> uploadImage(
        @PathVariable Long isbn,
        @RequestParam("image") MultipartFile imageFile
    ) {
        Book updated = bookService.uploadImage(isbn, imageFile);
        return ResponseEntity.ok(updated);
    }

}

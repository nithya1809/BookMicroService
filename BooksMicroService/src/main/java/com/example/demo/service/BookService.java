package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.example.demo.exceptions.BookNotFoundException;
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {

	@Autowired
	private BookRepository bookRepository;
	
	@Value("${aws.accessKey}") private String accessKey;
	@Value("${aws.secretKey}") private String secretKey;
	@Value("${aws.region}") private String region;
	@Value("${aws.s3.bucket}") private String bucketName;
	
	public List<Book> getAll(){
		return bookRepository.findAll();
	}
	public Book addBook(Book book) {
		return bookRepository.save(book);
	}
	public Optional<Book> retrieveBook(Long isbn) {
		return bookRepository.findByIsbn(isbn);
	}
	public boolean reduceQuantity(Long isbn, int quantity) {
		Optional<Book> optBook=bookRepository.findByIsbn(isbn);
		if(optBook.isPresent()) {
			Book book=optBook.get();
			if(book.getQuantity()>=quantity) {
				book.setQuantity(book.getQuantity()-quantity);
				bookRepository.save(book);
				return true;
			}
		}
		return false;
	}
	public Book uploadImage(Long isbn, MultipartFile imageFile) {
		System.setProperty("com.amazonaws.sdk.disableCertChecking", "true");
	    Book book = bookRepository.findByIsbn(isbn).orElseThrow(()-> new BookNotFoundException("Book not found"));
 
	    BasicAWSCredentials creds = new BasicAWSCredentials(accessKey, secretKey);
	    AmazonS3 s3 = AmazonS3ClientBuilder.standard()
	        .withRegion(region)
	        .withCredentials(new AWSStaticCredentialsProvider(creds))
	        .build();
 
	    String key = "book-images/" + imageFile.getOriginalFilename();
 
	    try {
	        ObjectMetadata metadata = new ObjectMetadata();
	        metadata.setContentLength(imageFile.getSize());
	        s3.putObject(bucketName, key, imageFile.getInputStream(), metadata);
	    } catch (Exception e) {
	        throw new RuntimeException("Upload failed", e);
	    }
 
	    String imageUrl = s3.getUrl(bucketName, key).toString();
	    book.setImageUrl(imageUrl);
	    return bookRepository.save(book);
	}

}

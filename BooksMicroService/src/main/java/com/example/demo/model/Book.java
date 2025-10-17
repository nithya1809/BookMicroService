package com.example.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="bookstore")
public class Book {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(nullable=false)
	private Long isbn;
	@Column(nullable=false)
	private String author;
	@Column(nullable=false)
	private String title;
	@Column(nullable=false)
	private int quantity;
	@Column(nullable = true)
	private String imageUrl;
	public Book() {	}
	public Book(Long id, Long isbn, String author, String title, int quantity) {
		this.id = id;
		this.isbn= isbn;
		this.author = author;
		this.title = title;
		this.quantity = quantity;
	}
	public Long getId() {return id;}
	public void setId(Long id) {this.id = id;}
	public Long getIsbn() {return isbn;}
	public void setIsbn(Long isbn) {this.isbn = isbn;}
	public String getAuthor() {return author;}
	public void setAuthor(String author) {this.author = author;}
	public String getTitle() {return title;}
	public void setTitle(String title) {this.title = title;}
	public int getQuantity() {return quantity;}
	public void setQuantity(int quantity) {this.quantity = quantity;}
	public String getImageUrl() { return imageUrl; }
	public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}

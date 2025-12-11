package com.cordinalityRatio.one_to_one;

import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
@Entity
@Table
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id; 
	@Column
    String name; 
	@Column
    int price;
	@Column
    int noOfPage;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "author", referencedColumnName = "id")
    Author author;
	
    
    public Book() {
		
	}


	public Book(String name, int price, int noOfPage, Author author) {
		super();
		this.name = name;
		this.price = price;
		this.noOfPage = noOfPage;
		this.author = author;
	}


	public Book(int id, String name, int price, int noOfPage, Author author) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.noOfPage = noOfPage;
		this.author = author;
	}
	
	


	public Book(String name, int price, int noOfPage) {
		super();
		this.name = name;
		this.price = price;
		this.noOfPage = noOfPage;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}


	public int getNoOfPage() {
		return noOfPage;
	}


	public void setNoOfPage(int noOfPage) {
		this.noOfPage = noOfPage;
	}


	public Author getAuthor() {
		return author;
	}


	public void setAuthor(Author a) {
		this.author = a;
	}


	@Override
	public int hashCode() {
		return Objects.hash(author, id, name, noOfPage, price);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return author == other.author && id == other.id && Objects.equals(name, other.name)
				&& noOfPage == other.noOfPage && price == other.price;
	}


	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", price=" + price + ", noOfPage=" + noOfPage + ", author="
				+ author + "]";
	}
    
    
}

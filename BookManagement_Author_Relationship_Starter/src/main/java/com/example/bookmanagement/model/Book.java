package com.example.bookmanagement.model;
import jakarta.persistence.*;
@Entity
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="author_id", nullable=false) private Author author;
 public Long getId(){return id;} public String getTitle(){return title;} public Author getAuthor(){return author;}
 public void setId(Long id){this.id=id;} public void setTitle(String title){this.title=title;} public void setAuthor(Author author){this.author=author;}
}

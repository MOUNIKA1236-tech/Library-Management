package com.srgec.Library_Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.srgec.Library_Management.model.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

}
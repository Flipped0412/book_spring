package com.example.BookManager.repository; // 패키지명 수정됨

import com.example.BookManager.domain.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<Book, Long> {
}
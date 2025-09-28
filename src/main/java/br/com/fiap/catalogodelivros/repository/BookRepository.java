package br.com.fiap.catalogodelivros.repository;

import br.com.fiap.catalogodelivros.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}

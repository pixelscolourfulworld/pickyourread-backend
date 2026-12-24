package de.htw_berlin.pickyourread.db.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.htw_berlin.pickyourread.db.repositories.CustBookRepository;
import de.htw_berlin.pickyourread.entities.CustBook;
import de.htw_berlin.pickyourread.entities.abstracts.Book;

@Service
public class CustBookService {

    @Autowired
    CustBookRepository repo;

    public CustBook save(CustBook custBook) {
        return repo.save(custBook);
    }

    public CustBook save(Book book) {
        if (!CustBook.class.equals(book.getClass())) throw new IllegalArgumentException("Book not of Type CustBook");

        return repo.save(CustBook.class.cast(book));
    }

    public CustBook get(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException());
    }

}

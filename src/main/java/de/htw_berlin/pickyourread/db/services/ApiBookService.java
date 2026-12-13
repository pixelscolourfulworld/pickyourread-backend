package de.htw_berlin.pickyourread.db.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.htw_berlin.pickyourread.db.repositories.ApiBookRepository;
import de.htw_berlin.pickyourread.entities.ApiBook;

@Service
public class ApiBookService {

    @Autowired
    ApiBookRepository repo;

    public ApiBook save(ApiBook apiBook) {
        return repo.save(apiBook);
    }

    public ApiBook get(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException());
    }

}

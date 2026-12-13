package de.htw_berlin.pickyourread.db.repositories;

import org.springframework.data.repository.CrudRepository;

import de.htw_berlin.pickyourread.entities.ApiBook;

public interface ApiBookRepository extends CrudRepository<ApiBook, Long>{

}

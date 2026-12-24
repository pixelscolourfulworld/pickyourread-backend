package de.htw_berlin.pickyourread.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import de.htw_berlin.pickyourread.db.forms.BookForm;
import de.htw_berlin.pickyourread.db.services.ApiBookService;
import de.htw_berlin.pickyourread.db.services.CustBookService;
import de.htw_berlin.pickyourread.entities.builders.BookBuilder;
import de.htw_berlin.pickyourread.entities.builders.BookBuilder.BookType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;


/**
 * DbController
 * <br/><br/>
 * Controller for testing. Reachable under /db
 */
@RestController
@RequestMapping ("/db")
public class DbController {
    

    @Autowired
    ApiBookService aBookS;

    @Autowired
    CustBookService cBookS;

    @Autowired
    BookBuilder bookBuilder;
    
    @CrossOrigin
    @PostMapping(path = "/new/book", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public void postNewBook(BookForm form, BindingResult errors) {
        System.out.println("Title = "+form.getTitle());
        System.out.println("Authors = "+form.getAuthors());

        bookBuilder.setType(BookType.CUSTOM);
        bookBuilder.setTitle(form.getTitle());
        bookBuilder.setAuthors(form.getAuthors());

        try {
            cBookS.save(bookBuilder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

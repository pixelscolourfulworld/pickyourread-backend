package de.htw_berlin.pickyourread.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * DbController
 * <br/><br/>
 * Controller for testing. Reachable under /db
 */
@RestController
@RequestMapping ("/db")
public class DbController {
    
    @CrossOrigin
    @PostMapping("/new/book")
    public String postNewBook(@RequestBody String entity) {
        System.out.println(entity);
        
        return entity;
    }
    
}

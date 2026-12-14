package de.htw_berlin.pickyourread.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.htw_berlin.pickyourread.db.services.ApiBookService;
import de.htw_berlin.pickyourread.db.services.CustBookService;
import de.htw_berlin.pickyourread.entities.builders.CustBookBuilder;
import de.htw_berlin.pickyourread.exceptions.CustomEntryException;

import java.util.Map;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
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
    

    @Autowired
    ApiBookService aBookS;

    @Autowired
    CustBookService cBookS;

    @Autowired
    CustBookBuilder cBookB;

    @CrossOrigin
    @PostMapping("/new/book")
    public void postNewBook(@RequestBody Map<String,String> entity) {
        for (Entry<String,String> e:entity.entrySet()) {
            System.out.println(e.getKey()+" "+e.getValue());
        }
        
        cBookB.setTitle(entity.get("title"));
        cBookB.setAuthors(entity.get("authors"));

        try {
            cBookS.save(cBookB.build());
        } catch (CustomEntryException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }        
    }
}

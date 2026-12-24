package de.htw_berlin.pickyourread.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import de.htw_berlin.pickyourread.entities.abstracts.Book;
import jakarta.persistence.Entity;

@Entity
public class CustBook extends Book {

    //======================
    //    Constructors
    //======================

    public CustBook() {}

    public CustBook(String title) {
        super(title);
    }

    public CustBook(String title, String author) {
        super(title, author);
    }

    public CustBook(String title,List<String> authors) {
        super();

        this.title = title;
        this.author = authors;
    }

    public CustBook(String title, List<String> author, String isbn10, String isbn13, String desc, String publisher,
            Map<String, String> series, String cover, List<String> genre, List<String> tags,
            LocalDate releaseDate, Format format, Integer length) {
        super(title, author, isbn10, isbn13, desc, publisher, series, cover, genre, tags, releaseDate, format, length);
    }


    //======================
    //      Attributes
    //======================
    
    @CreatedDate
    private Date dateCreated;

    @LastModifiedDate
    private Date lastModified;
    
    // private User user;
    
    //======================
    //      Getters
    //======================

    // @Override
    // public Date getDateInit() {
    //     return this.dateCreated;
    // }

    // @Override
    // public Date getDateMod() {
    //     return lastModified;
    // }

    // @Override
    // public User getUser() {
    //     return this.user;
    // }

    //======================
    //      Setters
    //======================

    // @Override
    // public void updateDateMod() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'updateDateMod'");
    // }

    // @Override
    // public void setUser() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'setUser'");
    // }

    @Override
    public void setCover(String cover) {
        this.cover = cover == null ? this.cover : cover;
    }
    
    protected void setAuthor(String authors) {
        Iterator<String> authorIterator = List.of(authors.split(",")).iterator();
        List<String> authorList = new ArrayList<String>();
        while(authorIterator.hasNext()) {
            authorList.add("N/A");
            authorList.add(authorIterator.next()); 
        }

        this.setAuthor((String[]) authorList.toArray());
    }

    protected void setAuthor(String... authors) {
        List<String> authorList = List.of(authors);
        
        for (String a:authors) {
            if(a == null) throw new IllegalArgumentException("Null is not allowed in author list"); 
        }

        this.author = authorList;
    }

}

package de.htw_berlin.pickyourread.entities.builders;

import org.springframework.stereotype.Component;

import de.htw_berlin.pickyourread.entities.Booklist;
import de.htw_berlin.pickyourread.entities.BooklistEntry;

@Component 
public class BooklistBuilder {

    String title;
    BooklistEntry[] entries = new BooklistEntry[0];

    public BooklistBuilder(Booklist testList) {
        //TODO Auto-generated constructor stub
    }

    public BooklistBuilder() {
        //TODO Auto-generated constructor stub
    }

    public void setTitle(String title) {
        this.title = title == null ? this.title : title;
    }

    public Booklist build() {
        return new Booklist(title, entries);
    }

    

}

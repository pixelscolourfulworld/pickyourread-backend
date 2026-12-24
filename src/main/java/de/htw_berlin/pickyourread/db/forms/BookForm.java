package de.htw_berlin.pickyourread.db.forms;

import java.util.List;

public class BookForm {

    private String title;
    private String authors;
    
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthors(String authors) {
        this.authors = authors;
    }
    public String getTitle() {
        return title;
    }
    public List<String> getAuthors() {
        return List.of(authors.split(";"));
    }
}

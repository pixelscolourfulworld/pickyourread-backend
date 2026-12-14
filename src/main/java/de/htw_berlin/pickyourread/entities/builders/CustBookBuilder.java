package de.htw_berlin.pickyourread.entities.builders;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import de.htw_berlin.pickyourread.entities.CustBook;
import de.htw_berlin.pickyourread.exceptions.CustomEntryException;

@Service 
public class CustBookBuilder {

    private String title;
    private Map<String,String> authors = new HashMap<String,String>();

    public CustBookBuilder() {}

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthors(Map<String,String> authors) {
        this.authors = authors;
    }    

    public void setAuthors(String... authors) {
        for (String a:authors) {
            this.authors.put("N/A", a);
        }
    }

    /**
     * Takes author String with the following Syntax: [Author1] ; [Author2] ; ....
     * @param authorsCSV
     */
    public void setAuthors(String authorsCSV) {

        String[] newAuthors = authorsCSV.split(";");

        for (String a:newAuthors) {
            this.authors.put("N/A", a);
        }
    }

    public CustBook build() throws CustomEntryException {
        if (title == null) throw new CustomEntryException("title not specified");

        CustBook result = new CustBook(title, authors);

        this.title = null;
        this.authors = new HashMap<String,String>();

        return result;
    }

}

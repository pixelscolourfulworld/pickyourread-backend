package de.htw_berlin.pickyourread.entities.builders;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import de.htw_berlin.pickyourread.api.openlib.ApiWork;
import de.htw_berlin.pickyourread.entities.ApiBook;
import de.htw_berlin.pickyourread.entities.CustBook;
import de.htw_berlin.pickyourread.entities.abstracts.Book;
import de.htw_berlin.pickyourread.exceptions.CustomEntryException;
import de.htw_berlin.pickyourread.exceptions.InvalidISBNException;
import de.htw_berlin.pickyourread.exceptions.MissingBuildTypeException;
import de.htw_berlin.pickyourread.util.BookUtil;
import de.htw_berlin.pickyourread.util.MapUtil;

@Service
public class BookBuilder {
    
    public BookBuilder() {}


    public enum BookType {
        CUSTOM,
        API
    }

    //======================
    //      Attributes
    //======================

    private BookType bookType;

    private String title;
    private List<String> author;

    private String isbn10;
    private String isbn13;
    private String desc;
    private String publisher;
    private Map<String,String> series;
    private String cover;

    private LocalDate releaseDate;
    private Integer length;

    private String apiKey;
    private String apiWorkKey;

    public Book build() {
        if(bookType == null) throw new MissingBuildTypeException();
        if(title == null) throw new CustomEntryException("No title specified");
        return bookType == BookType.CUSTOM ? buildCustBook() : buildApiBook();
    }

    private CustBook buildCustBook() {
        CustBook result = new CustBook(title, author, isbn10, isbn13, desc, publisher, series, cover, null, null, releaseDate, null, length);

        clear();

        return result;
    }

    private ApiBook buildApiBook() {
        ApiBook result = new ApiBook(apiKey, apiWorkKey, title, author, isbn10, isbn13, desc, publisher, series, cover, null, null, releaseDate, null, length);
        
        clear();

        return result;
    }

    public void clear() {
        this.title = null;
        this.author = null;
        this.isbn10 = null;
        this.isbn13 = null;
        this.desc = null;
        this.publisher = null;
        this.series = null;
        this.cover = null;
        this.releaseDate = null;
        this.length = null;
        this.apiKey = null;
        this.apiWorkKey = null;
    }

    public void populateFromApiWork(ApiWork work) {
        setApiWorkKey(work.getApiKey());
        setTitle(work.getTitle());
        setDesc(work.getDesc());
        setAuthors(work.getAuthor());
        setCover(work.getCover());
        setSeries(work.getSeries());
    }

    public void setAuthors(List<String> authors) {
        this.author = authors == null ? this.author : authors;
    }

    public void addAuthors(String... authors) {
        for (String a:authors) {
            this.author.add(a);
        }
    }

    public void setIsbn(String... isbn) {
        if(isbn.length < 1) throw new IllegalArgumentException("no ISBN given");
        if(isbn.length > 2) throw new IllegalArgumentException("given Arguments exceed limit: 2");
        for (String s:isbn) {
            try {
            String checkedIsbn = BookUtil.checkISBN(s);

            if (checkedIsbn.length() == 10) this.isbn10 = checkedIsbn;
            if (checkedIsbn.length() == 13) this.isbn13 = checkedIsbn;
            
            } catch (InvalidISBNException e) {
                System.out.println(isbn+" is not a valid ISBN. No Attribute was changed.");
            }
        }
    }

    public void setType(BookType bookType) {
        this.bookType = bookType == null ? this.bookType : bookType;
    }

    public void setApiKey(String key) {
        if (this.bookType != BookType.API) throw new CustomEntryException("Book not of type API");
        this.apiKey = key == null ? this.apiKey : key;
    }

    public void setApiWorkKey(String key) {
        if (this.bookType != BookType.API) throw new CustomEntryException("Book not of type API");
        this.apiWorkKey = key == null ? this.apiWorkKey : key;
    }

    public void setTitle(String title) {
        this.title = title == null ? this.title : title;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher == null ? this.publisher : publisher;
    }

    public void setCover(String cover) {
        this.cover = cover == null ? this.cover : cover;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate == null ? this.releaseDate : releaseDate;
    }

    public void setReleaseDate(String releaseDateString) {
        LocalDate releaseDate;
        try {
            releaseDateString = releaseDateString.length() == 4 ? releaseDateString+"-12-31" : releaseDateString;
            releaseDateString = releaseDateString.length() != 10 && releaseDateString.length() != 8 ? null : releaseDateString;
            releaseDate = releaseDateString == null ? null : LocalDate.parse(releaseDateString);
        } catch (Exception e) {
            releaseDate = null;
            e.printStackTrace();
        }

        this.releaseDate = releaseDate == null ? this.releaseDate : releaseDate;
    }

    public void setLength(Integer len) {
        this.length = len == null || len == 0 ? this.length : len;
    }

    public void setDesc(String desc) {
        this.desc = desc == null ? this.desc : desc;
    }

    public void setSeries(Map<String,String> series) {
        this.series = series == null || series.isEmpty() ? this.series : series;
    }

    public void setSeries(List<String> seriesNames, List<String> seriesPos) {
        this.series = MapUtil.zipToMap(seriesNames, seriesPos);
    }

    public void setSeries(String... seriesNamePos) {
        if (seriesNamePos.length < 2) throw new IllegalArgumentException("Not enough Arguments given (At least 2)");
        if (seriesNamePos.length % 2 != 0) throw new IllegalArgumentException("Has to have even amount of Arguments (Series Name + Series Position)");
        
        Map<String,String> seriesMap = new HashMap<String,String>();

        for (String s:seriesNamePos) {
            if (s == null) throw new IllegalArgumentException("Null Values cannot be entered into Series Attribute");
        }
        for (int i = 0; i <seriesNamePos.length-1; i += 2) {
            seriesMap.put(seriesNamePos[i],seriesNamePos[i+1]);
        }

        this.series = seriesMap;
    
    }
}

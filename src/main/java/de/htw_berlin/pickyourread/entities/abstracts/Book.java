package de.htw_berlin.pickyourread.entities.abstracts;

import java.util.List;
import java.util.Map;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import de.htw_berlin.pickyourread.exceptions.InvalidISBNException;
import de.htw_berlin.pickyourread.util.BookUtil;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Book {

    //======================
    //      Constructors
    //======================
    
    public Book(String title, List<String> author, String isbn10, String isbn13, String desc, String publisher,
            Map<String, String> series, String cover, List<String> genre, List<String> tags,
            LocalDate releaseDate, Format format, Integer length) {
        this.title = title;
        this.author = author;
        this.isbn10 = isbn10;
        this.isbn13 = isbn13;
        this.description = desc;
        this.publisher = publisher;
        this.series = series;
        this.setCover(cover);
        this.genre = genre;
        this.tags = tags;
        this.releaseDate = releaseDate;
        this.format = format;
        this.length = length;
    }

    public Book(String title) {
        this.title = title;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = List.of(author);
    }
    
    public Book() {}


    protected Book(Book b) {
        this.title = b.title;
        this.author = b.author;
        this.isbn10 = b.isbn10;
        this.isbn13 = b.isbn13;
        this.description = b.description;
        this.publisher = b.publisher;
        this.series = b.series;
        this.cover = b.cover;
        this.genre = b.genre;
        this.tags = b.tags;
        this.releaseDate = b.releaseDate;
        this.format = b.format;
        this.length = b.length;
    }


    public enum Format {
        Paperback("pages"), Hardcover("pages"), Audiobook("hours");

        private String quantifier;

        private Format(String quantifier) {
            this.quantifier = quantifier;
        }

        public String getQuantifier() {
            return quantifier;
        }
    }

    //======================
    //      Attributes
    //======================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected String title;
    
    protected String isbn10;
    protected String isbn13;

    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    protected String description;
    protected String publisher;
    
    protected List<String> genre;
    protected List<String> tags;
    protected LocalDate releaseDate;
    protected Format format;
    protected Integer length;

    protected List<String> author;
    protected String cover;

    @JdbcTypeCode(SqlTypes.JSON)
    protected Map<String,String> series;
    
    //======================
    //      Getters
    //======================
    
    
    public String getTitle() {
        return title;
    }
    public List<String> getAuthor() {
        return author;
    }
    public String getDescription() {
        return description;
    }
    public String getPublisher() {
        return publisher;
    }
    public Map<String,String> getSeries() {
        return series;
    }
    public String getCover() {
        return cover;
    }
    public List<String> getGenre() {
        return genre;
    }
    public List<String> getTags() {
        return tags;
    }
    public LocalDate getReleaseDate() {
        return releaseDate;
    }
    public Format getFormat() {
        return format;
    }
    public String getIsbn10() {
        return isbn10;
    }
    public String getIsbn13() {
        return isbn13;
    }
    public int getLength() {
        return length;
    }
    public String getLengthString(){
        if (format != null) {
            return length+" "+format.getQuantifier();
        } else return length+" pages";
    }
    
    //======================
    //      Setters
    //======================
    
    public void setSeries(Map<String, String> series) {
        this.series = series;
    }

    public abstract void setCover(String cover);

    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(List<String> author) {
        this.author = author;
    }
    public void setIsbn(String isbn) {
        try {
            String checkedIsbn = BookUtil.checkISBN(isbn);

            if (checkedIsbn.length() == 10) this.isbn10 = checkedIsbn;
            if (checkedIsbn.length() == 13) this.isbn13 = checkedIsbn;
            
        } catch (InvalidISBNException e) {
            System.out.println(isbn+" is not a valid ISBN. No Attribute was changed.");
        }
    }
    public void setDescription(String desc) {
        this.description = desc;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public void setgenre(List<String> genre) {
        this.genre = genre;
    }
    public void settags(List<String> tags) {
        this.tags = tags;
    }
    public void setreleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
    public void setformat(Format format) {
        this.format = format;
    }
    public void setlength(int length) {
        this.length = length;
    }

    //======================
    //      Checks
    //======================

    @Override
    public boolean equals(Object obj) {

        // checking if the two objects
        // pointing to same object
        if (this == obj)
            return true;

        // checking for two condition:
        // 1) object is pointing to null
        // 2) if the objects belong to
        // same class or not
        if (obj == null
            || this.getClass() != obj.getClass())
            return false;

        Book b1 = (Book)obj; // type casting object to the
                             // intended class type

        boolean seriesSame;
        if (series == null || b1.series == null) {
            seriesSame = this.getSeries() == b1.getSeries(); 
        } else {
            seriesSame = this.getSeries().equals(b1.getSeries());
        }

        boolean authorsSame = this.getAuthor() == null ? b1.getAuthor() == null : this.getAuthor().equals(b1.getAuthor());
        boolean coverSame = this.getCover() == null ? b1.getCover() == null : this.getCover().equals(b1.getCover());
        boolean rdSame = this.getReleaseDate() == null ? b1.getReleaseDate() == null : this.getReleaseDate().equals(b1.getReleaseDate());
        boolean isbn10Same = this.getIsbn10() == null ? b1.getIsbn10() == null : this.getIsbn10().equals(b1.getIsbn10());
        boolean isbn13Same = this.getIsbn13() == null ? b1.getIsbn13() == null : this.getIsbn13().equals(b1.getIsbn13());
        boolean descSame = this.getDescription() == null ? b1.getDescription() == null : this.getDescription().equals(b1.getDescription());
        boolean pubSame = this.getPublisher() == null ? b1.getPublisher() == null : this.getPublisher().equals(b1.getPublisher());

        return this.getTitle().equals(b1.getTitle())
            && coverSame
            && authorsSame
            && rdSame
            && isbn10Same
            && isbn13Same
            && descSame
            && pubSame
            && seriesSame;
    }

    public void print() {
        System.out.println("title: "+title);
        System.out.println("author: "+author);    
        System.out.println("isbn10: "+isbn10);
        System.out.println("isbn13: "+isbn13);
        System.out.println("desc: "+description);
        System.out.println("publisher: "+publisher);
        System.out.println("series: "+series);
        System.out.println("cover: "+cover);
        System.out.println("genre: "+genre);
        System.out.println("tags: "+tags);
        System.out.println("releaseDate: "+releaseDate);
        System.out.println("format: "+format);
        System.out.println("length: "+length);
    }

}

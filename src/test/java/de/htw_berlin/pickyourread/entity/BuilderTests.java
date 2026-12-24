package de.htw_berlin.pickyourread.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import de.htw_berlin.pickyourread.entities.Booklist;
import de.htw_berlin.pickyourread.entities.CustBook;
import de.htw_berlin.pickyourread.entities.abstracts.Book;
import de.htw_berlin.pickyourread.entities.builders.BookBuilder;
import de.htw_berlin.pickyourread.entities.builders.BooklistBuilder;
import de.htw_berlin.pickyourread.entities.builders.BookBuilder.BookType;
import de.htw_berlin.pickyourread.exceptions.CustomEntryException;
import de.htw_berlin.pickyourread.exceptions.MissingBuildTypeException;

@SpringBootTest
public class BuilderTests {

    Book testBook;
    Book testBookEdited;
    Booklist testList;
    Booklist testListEdited;

    @BeforeEach 
    void setup() {
        testBook = new CustBook("Book Title");
        testList = new Booklist("List Title");
        testBookEdited = new CustBook("Edited Book");
        testListEdited = new Booklist();
    }

    @Test
    void testBookBuilder() {
        BookBuilder builder = new BookBuilder();

        builder.setType(BookType.CUSTOM);
        builder.setTitle("Book Title");

        assertEquals(testBook, builder.build());

    }

    @Test
    @DisplayName("BookBuilder.build() should throw if no title is specified.")
    void testBookBuilderThrows() {
        BookBuilder builder = new BookBuilder();

        builder.setType(BookType.CUSTOM);
        builder.setAuthors(List.of("Author 1", "Author 2"));

        assertThrows(CustomEntryException.class, () -> builder.build());
    }
    
    @Test
    @DisplayName("BookBuilder.build() should throw if no BookType is specified.")
    void testBookBuilderThrows2() {
        BookBuilder builder = new BookBuilder();

        builder.setTitle("BookTitle");

        assertThrows(MissingBuildTypeException.class, () -> builder.build());
    }

    @Test 
    void testListBuilder() {
        BooklistBuilder builder = new BooklistBuilder();
        
        builder.setTitle("List Title");

        Booklist result = builder.build();

        assertEquals(testList, result);
    }

}
package de.htw_berlin.pickyourread.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import de.htw_berlin.pickyourread.entities.Book;
import de.htw_berlin.pickyourread.entities.Booklist;
import de.htw_berlin.pickyourread.entities.CustBook;
import de.htw_berlin.pickyourread.entities.builders.BooklistBuilder;
import de.htw_berlin.pickyourread.entities.editors.BooklistEditor;

/*
@SpringBootTest
public class BuilderTests {

    Book testBook;
    Book testBookEdited;
    Booklist testList;
    Booklist testListEdited;

    @BeforeEach 
    void setup() {
        testBook = new CustBook("Book Title");
        testList = new Booklist();
        testBookEdited = new CustBook("Edited Book");
        testListEdited = new Booklist();
    }

    @Test 
    void testListBuilder() {
        BooklistBuilder builder = new BooklistBuilder();
        
        builder.setTitle("List Title");

        Booklist result = builder.build();

        assertEquals(testList, result);
    }

    @Test
    void testListEdit() {
        BooklistEditor editor = new BooklistEditor(testList);

        editor.setTitle("Edited List");
    }

}
*/
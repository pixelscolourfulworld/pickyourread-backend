package de.htw_berlin.pickyourread.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import de.htw_berlin.pickyourread.entities.CustBook;
import de.htw_berlin.pickyourread.entities.abstracts.Book;

@SpringBootTest
class ISBNcheckTests {

    @Test
	void testISBN10validDash() {
		Book testBook = new CustBook("Hunger Games");
		
		String expected = "0-439-02348-3";

		testBook.setIsbn(expected);

		expected = expected.replaceAll("-", "");

		assertEquals(expected, testBook.getIsbn10());
	}

	@Test
	void testISBN13validDash() {
		Book testBook = new CustBook("Hunger Games");
		
		String expected = "978-0-439-02348-1";

		testBook.setIsbn(expected);

		expected = expected.replaceAll("-", "");

		assertEquals(expected, testBook.getIsbn13());
	}

	@Test
	void testISBN10valid() {
		Book testBook = new CustBook("Hunger Games");
		
		String expected = "0439023483";

		testBook.setIsbn(expected);

		expected = expected.replaceAll("-", "");

		assertEquals(expected, testBook.getIsbn10());
	}

	@Test
	void testISBN13valid() {
		Book testBook = new CustBook("Hunger Games");
		
		String expected = "9780439023481";

		testBook.setIsbn(expected);

		expected = expected.replaceAll("-", "");

		assertEquals(expected, testBook.getIsbn13());
	}

	@Test
	void testISBN10invalid() {
		Book testBook = new CustBook("Hunger Games");
		
		String expected = null;

		testBook.setIsbn("0439623483");

		assertEquals(expected, testBook.getIsbn10());
	}

	@Test
	void testISBN13invalid() {
		Book testBook = new CustBook("Hunger Games");
		
		String expected = null;

		testBook.setIsbn("9780439623481");

		assertEquals(expected, testBook.getIsbn13());
	}
}
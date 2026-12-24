package de.htw_berlin.pickyourread.util;

import de.htw_berlin.pickyourread.exceptions.InvalidISBNException;

public abstract class BookUtil {
    
    public static String checkISBN(String isbn) throws InvalidISBNException {
        if (isbn == null) throw new InvalidISBNException(isbn);

        String checkString = new String(isbn).replaceAll("-", "");
        
        InvalidISBNException invalid = new InvalidISBNException(checkString+" is not a valid ISBN.");

        int len = checkString.length();

        if(len != 13 && len != 10) throw invalid;

        if (len == 13) {
            int checkSum = 0;
            for (int i = 1; i < 14 ;i++) {
                if (i % 2 == 0) checkSum += 3*checkString.charAt(i-1);
                else checkSum += checkString.charAt(i-1);
            }
            if (checkSum % 10 == 0) return checkString; 
            else throw invalid;

        } else {
            int checkSum = checkString.charAt(9);
            int j = 0;
            for (int i = 10; i > 1 ;i--) {
                checkSum += i*checkString.charAt(j);
                j++;
            }
            if (checkSum % 11 == 0) return checkString;
            else throw invalid;
        }
    }
}

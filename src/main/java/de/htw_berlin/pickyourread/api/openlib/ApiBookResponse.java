package de.htw_berlin.pickyourread.api.openlib;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.ResponseEntity;

import de.htw_berlin.pickyourread.entities.abstracts.Book;
import de.htw_berlin.pickyourread.entities.builders.BookBuilder;
import de.htw_berlin.pickyourread.entities.builders.BookBuilder.BookType;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.MismatchedInputException;

public class ApiBookResponse {

    private ObjectMapper om = new ObjectMapper();

    public ApiBookResponse(ApiWork work, ResponseEntity<Object> re) {
        this.work = work;

        Map<String,Object> response = om.convertValue(re.getBody(), new TypeReference<Map<String,Object>> () {});

        List<String> req = List.of("links", "size", "entries");

        if(!response.keySet().containsAll(req)) {
            throw new IllegalArgumentException("The given ResponseEntity is not valid for the Type ApiResponseWork");
        }

        Map<String,String> links = om.convertValue(response.get("links"), new TypeReference<Map<String,String>>(){});

        linkSelf = om.convertValue(links.get("self"), String.class);
        linkWork = om.convertValue(links.get("work"), String.class);
        linkNext = om.convertValue(links.get("next"), String.class);
        
        size = response.get("size") == null ? 0 : om.convertValue(response.get("size"), int.class);

        entries = om.convertValue(response.get("entries"), new TypeReference<List<Map<String,Object>>>(){});
    }

    private String linkSelf;
    private String linkWork;
    private String linkNext;

    private int size;

    private ApiWork work;
    private List<Map<String,Object>> entries;

    /**
     * Returns List of Keys available for the Entry at index index
     * @param index
     * @return List<String> of the available keys
     */
    public Set<String> getKeys(int index) {
        return entries.get(index).keySet();
    }

    public List<Map<String,Object>> getEntries() {
        return entries;
    }

    public <T> T get(int index, String key, TypeReference<T> tr) {

        if(!getKeys(index).contains(key)) {
            System.out.println("No Value for Key: "+key+" found for Entry at index="+index);           
            return null;
        }
        
        try {
            return om.convertValue(entries.get(index).get(key), tr);
        } catch (MismatchedInputException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Book makeBook(int index) {

        TypeReference<List<String>> listStringRef = new TypeReference<List<String>>(){};
        TypeReference<String> stringRef = new TypeReference<String>() {};
        TypeReference<Integer> intRef = new TypeReference<Integer>() {};

        BookBuilder builder = new BookBuilder();

        builder.setType(BookType.API);

        builder.populateFromApiWork(work);

        builder.setApiKey(get(index, "key", stringRef).replace("/books/",""));
        builder.setTitle(get(index, "title", stringRef));
        
        List<String> isbn10List = get(index, "isbn_10", listStringRef);
        List<String> isbn13List = get(index, "isbn_13", listStringRef);
        List<String> publisherList = get (index, "publishers", listStringRef);
        List<String> coverList = get(index, "covers", listStringRef);

        builder.setIsbn(isbn10List != null ? isbn10List.get(0) : null, isbn13List != null ? isbn13List.get(0) : null);
        builder.setPublisher(publisherList != null ? publisherList.get(0) : null);
        builder.setCover(coverList != null ? coverList.get(0) : null);
        builder.setReleaseDate(get(index, "publish_date", stringRef));

        builder.setLength(get(index, "number_of_pages", intRef));

        Map<String,String> descMap = get(index, "description", new TypeReference<Map<String,String>>() {});
        
        builder.setDesc(descMap != null ? descMap.get("value") : null);

        return builder.build();
    }

    public List<Book> makeApiBooks() {
        List<Book> result = new ArrayList<Book>();

        int i = 0;
        while( i < entries.size() ) {
            result.add(makeBook(i));
            i++;
        }
        return result;
    }

}



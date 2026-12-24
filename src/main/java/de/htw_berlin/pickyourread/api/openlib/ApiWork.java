package de.htw_berlin.pickyourread.api.openlib;

import java.util.List;
import java.util.Map;

import de.htw_berlin.pickyourread.api.ApiHandler;
import de.htw_berlin.pickyourread.entities.ApiBook;
import de.htw_berlin.pickyourread.util.MapUtil;

public class ApiWork {

    public ApiWork(String apiKey, String title, String description, List<String> authors, String coverEditionKey,
            int releaseYear, List<String> seriesName, List<String> seriesPos) {
                this.apiKey = apiKey;
                this.title = title;
                this.description = description;
                if(coverEditionKey == null) {
                    this.cover = null;
                } else setCover(coverEditionKey);
                this.releaseYear = releaseYear;

                this.author = authors;

                Map<String,String> series;
                
                if(seriesName == null || seriesPos == null) {
                    series = null;
                } else {
                    series = MapUtil.zipToMap(seriesName, seriesPos);
                }

                this.series = series;
            }

    public ApiWork(String apiKey, String title, String description, List<String> author, String coverEditionKey,
            int releaseYear, Map<String,String> series) {
                this.apiKey = apiKey;
                this.title = title;
                this.description = description;
                this.author = author;
                if(coverEditionKey == null) {
                    this.cover = null;
                } else setCover(coverEditionKey);
                this.releaseYear = releaseYear;
                this.series = series;
            }

    //======================
    //      Attributes
    //======================

    private String apiKey;
    private String title;
    private String description;
    private List<String> author;
    private String cover;
    private Integer releaseYear;

    /**This Map should be filled With the seriesKey as Key and a map with 'seriesName' and 'seriesPos'
     */
    private Map<String,String> series;
    
    private List<ApiBook> editions;

    //======================
    //      Getters
    //======================

    public String getTitle() {
        return title;
    }
    public List<String> getAuthor() {
        return author;
    }
    public String getApiKey() {
        return apiKey;
    }
    public String getCover() {
        return cover;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public List<ApiBook> getEditions() {
        return editions;
    }
    public Map<String,String> getSeries() {
        return series;
    }
    public String getDesc() {
        return description;
    }
    //======================
    //      Setters
    //======================

    private void setCover(String cover) {
        String coverL = "https://covers.openlibrary.org/b/id/"+cover+"-L.jpg";

        this.cover = coverL;
    }

    public ApiBookResponse fetchEditions(ApiHandler api) {

        ApiBookResponse response = api.callEditionsByWork(this);

        return response;
    }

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

        ApiWork w1 = (ApiWork)obj; // type casting object to the
                           // intended class type

        boolean coverSame;
        if (cover == null || w1.cover == null) {
            coverSame = this.getCover() == w1.getCover(); 
        } else {
            coverSame = this.getCover().equals(w1.getCover());
        }

        boolean seriesSame;
        if (series == null || w1.series == null) {
            seriesSame = this.getSeries() == w1.getSeries(); 
        } else {
            seriesSame = this.getSeries().equals(w1.getSeries());
        }
        
        return this.getApiKey().equals(w1.getApiKey())
            && this.getAuthor().equals(w1.getAuthor())
            && this.getReleaseYear() == w1.getReleaseYear()
            && this.getTitle().equals(w1.getTitle())
            && coverSame
            && seriesSame;
    }
    
}

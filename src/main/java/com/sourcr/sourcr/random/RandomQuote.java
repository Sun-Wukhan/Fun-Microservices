package com.sourcr.sourcr.random;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Matches https://api.quotable.io/random response fields we care about.
 * Keep it as simple as CatFact/Dog: ignore unknowns + getters/setters.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RandomQuote {

    private String content;
    private String author;

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
}

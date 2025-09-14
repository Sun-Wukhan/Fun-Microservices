package com.sourcr.sourcr.cats;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CatFact {
    private String fact; 


    public String getFact() {
        return fact; 
    }

    public void setFact(String fact) {
        this.fact = fact; 
    }

}

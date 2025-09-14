package com.sourcr.sourcr.cats;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CatFactService {

    private static final String API_URL = "https://catfact.ninja/fact";

    private final RestTemplate restTemplate = new RestTemplate();
    
    public CatFact getRandomCatFact() {
        return restTemplate.getForObject(API_URL, CatFact.class);
    }
}

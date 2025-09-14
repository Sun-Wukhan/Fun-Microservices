package com.sourcr.sourcr.cats;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatFactController {

    private final CatFactService catFactService;

    public CatFactController(CatFactService catFactService) {
        this.catFactService = catFactService;
    }

    @GetMapping("/fun/cat") 
    public CatFact getRandomCatFact() {
        return catFactService.getRandomCatFact();
    }
    
}

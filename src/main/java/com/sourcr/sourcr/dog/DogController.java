package com.sourcr.sourcr.dog;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DogController {

    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    @GetMapping("/fun/dog")
    public Dog getRandomDog() {
        return dogService.getRandomDog();
    }
    
}

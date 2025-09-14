package com.sourcr.sourcr.dog;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DogService {

    private static final Logger logger = LoggerFactory.getLogger(DogService.class); 
    private static final String API_URL = "https://dog.ceo/api/breeds/image/random"; 
    
    private final RestTemplate restTemplate = new RestTemplate(); 

    public Dog getRandomDog() {
        Dog dog =restTemplate.getForObject(API_URL, Dog.class); 

        if(dog != null && "success".equals(dog.getStatus())) {
            logger.info("Random dog image fetched successfully: {}", dog.getMessage());
        } else {
            logger.warn("Failed to fetch random dog image: {}", dog.getStatus()); 
        }

        return dog; 
    }
    
}
; 
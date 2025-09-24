package com.sourcr.sourcr.random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

/**
 * Tiny service that mirrors cat/dog style: plain RestTemplate call + simple logs.
 * Fetches a random quote from https://api.quotable.io/random and maps to RandomQuote.
 */
@Service
public class RandomQuoteService {

    private static final Logger log = LoggerFactory.getLogger(RandomQuoteService.class);
    private static final String API_URL = "https://api.quotable.io/random";

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Returns a RandomQuote or null if the upstream fails.
     * Controller decides what to return to the client if null.
     */
    public RandomQuote fetch() {
        try {
            RandomQuote quote = restTemplate.getForObject(API_URL, RandomQuote.class);

            if (quote != null && quote.getContent() != null) {
                log.info("Random quote fetched: {}", truncate(quote.getContent()));
            } else {
                log.warn("Random quote API returned empty or malformed body");
            }

            return quote;
        } catch (RestClientException ex) {
            log.warn("Random quote fetch failed: {}", ex.getMessage());
            return null;
        }
    }

    private static String truncate(String s) {
        if (s == null) return null;
        int max = 120;
        return s.length() <= max ? s : s.substring(0, max) + "…";
    }
}

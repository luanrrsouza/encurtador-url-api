package com.devlpsouza.encurtadorurlapi.services;


import com.devlpsouza.encurtadorurlapi.model.Url;
import com.devlpsouza.encurtadorurlapi.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository urlRepository;
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int SHORT_URL_LENGTH = 6;

    public Url shortenUrl(String originalUrl) {
        String shortUrl = generateShortUrl();

        Url url = new Url();
        url.setUrl(originalUrl);
        url.setShortUrl(shortUrl);
        url.setExpirationDate(LocalDateTime.now().plusDays(30));

        return urlRepository.save(url);
    }

    public Optional<Url> findOriginalUrl(String shortUrl) {
        Optional<Url> urlOptional = urlRepository.findByShortUrl(shortUrl);
        if (urlOptional.isPresent()) {
            Url url = urlOptional.get();
            if  (url.getExpirationDate().isAfter(LocalDateTime.now())) {
                return Optional.of(url);
            } else {
                urlRepository.delete(url);
            }
        }
        return Optional.empty();
    }
    private String generateShortUrl() {
        Random random = new Random();
        String shortUrl;

        do {
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < SHORT_URL_LENGTH; i++) {
                int index = random.nextInt(CHARACTERS.length());
                builder.append(CHARACTERS.charAt(index));
            }

            shortUrl = builder.toString();

        } while (urlRepository.existsByShortUrl(shortUrl));

        return shortUrl;
    }
}

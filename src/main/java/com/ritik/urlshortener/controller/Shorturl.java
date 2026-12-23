package com.ritik.urlshortener.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ritik.urlshortener.dto.CreateUrlRequest;
import com.ritik.urlshortener.service.UrlService;

@RestController
public class Shorturl {

    public final UrlService urlService;

    public Shorturl(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/urls")
    public String createShortUrl(@RequestBody CreateUrlRequest request){
       return urlService.createShortUrl(request.longUrl());
    }
    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code){
        String longUrl = urlService.getLongUrl(code);
        if(longUrl == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(longUrl)).build();
    }

}

package com.ritik.urlshortener.service;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class UrlService {
     private long counter = 0;
     private Map<String,String> urls = new HashMap<>();

     public String createShortUrl(String longUrl){
            counter++;
            String key = String.valueOf(counter);
            urls.put(key, longUrl);

            return "http://localhost:8080/" + key;
     }
     public String getLongUrl(String key){
          return urls.get(key);
     }
}

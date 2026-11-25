package com.bit235.wikiapp.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    private final Map<String,String> userMap = new HashMap<>();

    public AuthService(){
        userMap.put("admin","admin123");
        userMap.put("wiki1","wiki2024");
        userMap.put("john","password1");
    }

    public boolean verify(String username, String password){
        if(!userMap.containsKey(username)) return false;
        return userMap.get(username).equals(password);
    }
}

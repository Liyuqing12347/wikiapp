package com.bit235.wikiapp.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @GetMapping("/")
    public String index(){
        return "redirect:/login";
    }

    @GetMapping("/login-error")
    public String loginErrorPage(){
        return "login-error";
    }

    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session){

        // 账号1：管理员 admin / 123456
        boolean admin = "admin".equals(username) && "123456".equals(password);
        // 账号2：普通使用者 wiki / 123456
        boolean wikiUser = "wiki".equals(username) && "123456".equals(password);

        if(admin || wikiUser){
            session.setAttribute("loginUser", username);
            return "redirect:/home";
        }else{
            return "redirect:/login-error";
        }
    }
}

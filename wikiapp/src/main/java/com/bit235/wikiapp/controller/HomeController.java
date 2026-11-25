package com.bit235.wikiapp.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(HttpSession session, Model model){
        Object loginUser = session.getAttribute("loginUser");
        if(loginUser == null){
            // 未登录，强制跳登录
            return "redirect:/login";
        }
        model.addAttribute("username", loginUser);
        return "home";
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}

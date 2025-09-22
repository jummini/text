package com.spring.application.controller;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.application.dto.MemberVO;
import com.spring.application.exception.InvalidPasswordException;
import com.spring.application.exception.NotFoundIDException;
import com.spring.application.service.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/common")
public class CommonController {

    @Autowired
    private MemberService memberService;

    @GetMapping("/loginForm")
    public void loginForm(String retUrl, Model model) {
        model.addAttribute("retUrl", retUrl);
    }

    @PostMapping("/login")
    public String login(String id, String pwd, String retUrl, HttpSession session, RedirectAttributes rttr) {
        String url = "redirect:/index.html";

        try {
            MemberVO loginUser = memberService.login(id, pwd);
            session.setAttribute("loginUser", loginUser);
            session.setMaxInactiveInterval(6*60);

            if(retUrl!=null && !retUrl.isEmpty()) {
                url = "redirect"+retUrl;
            }
        } catch (NotFoundIDException | InvalidPasswordException e) {
            url = "redirect:/common/loginForm";
            rttr.addFlashAttribute("msg",e.getMessage());

            if(retUrl != null && !retUrl.isEmpty()){
                rttr.addAttribute("retUrl", retUrl);
            }
        } catch (Exception e) {
            url = "/error/500";
        }
        return url;
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        String url = "redirect:/";
        session.invalidate();
        return url;
    }

}

package com.example.alexeyhvantesttask.lalafo.controller;

import com.example.alexeyhvantesttask.lalafo.model.Post;
import com.example.alexeyhvantesttask.lalafo.service.LalafoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@Slf4j
public class TestResultController {
    private final LalafoService lalafoService;

    @GetMapping("/test-result")
    public String tshowResult(Model model) {
        log.info("Обработка запроса. test-result");
        List<Post> posts = lalafoService.getPosts();
        model.addAttribute("posts", posts);
        return "test-result";
    }
}

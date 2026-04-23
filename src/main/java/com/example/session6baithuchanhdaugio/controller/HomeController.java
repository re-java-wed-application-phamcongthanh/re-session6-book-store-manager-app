package com.example.session6baithuchanhdaugio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * Đường dẫn "/" đại diện cho trang chủ (Root URL)
     */
    @GetMapping("/")
    public String home() {
        // Trả về view có tên là "index"
        // ViewResolver sẽ tìm file tại: /WEB-INF/views/index.html
        return "index";
    }
}
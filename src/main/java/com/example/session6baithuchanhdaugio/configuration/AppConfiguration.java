package com.example.session6baithuchanhdaugio.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Import các thư viện của Thymeleaf cho Spring 6 (hỗ trợ Jakarta EE)
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import nz.net.ultraq.thymeleaf.layoutdialect.LayoutDialect; // Bắt buộc cho Layout Dialect

@Configuration
@EnableWebMvc
@ComponentScan("com.example.session6baithuchanhdaugio")
public class AppConfiguration implements WebMvcConfigurer {

    /**
     * Bean 1: Template Resolver (Bộ định vị tệp tin giao diện)
     * Logic: Khi Controller trả về một chuỗi String (ví dụ: "books/list"),
     * Spring cần biết đi đâu để tìm file vật lý tương ứng.
     */
    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        // Tiền tố: Thư mục chứa các file giao diện (Bảo mật trong WEB-INF để client không gõ URL truy cập trực tiếp được)
        resolver.setPrefix("/WEB-INF/views/");
        // Hậu tố: Định dạng của file giao diện
        resolver.setSuffix(".html");
        // Đảm bảo tiếng Việt hiển thị đúng, không bị lỗi font
        resolver.setCharacterEncoding("UTF-8");
        // (Tùy chọn) Tắt cache trong quá trình dev để code HTML xong f5 thấy luôn, không cần restart server
        resolver.setCacheable(false);
        return resolver;
    }

    /**
     * Bean 2: Template Engine (Động cơ xử lý cú pháp Thymeleaf)
     * Logic: File HTML thuần không hiểu được các thẻ th:text, th:each,...
     * Engine này sẽ nhận file HTML từ Resolver bên trên, sau đó dịch các thẻ th:
     * thành dữ liệu thực tế (bơm dữ liệu từ Model vào HTML).
     */
    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine engine = new SpringTemplateEngine();
        // Cấp cho Engine bộ định vị file
        engine.setTemplateResolver(templateResolver());
        // Kích hoạt Layout Dialect để dùng được Fragment (th:replace, th:insert) như yêu cầu đề bài
        engine.addDialect(new LayoutDialect());
        return engine;
    }

    /**
     * Bean 3: View Resolver (Người đại diện báo cáo kết quả cho DispatcherServlet)
     * Logic: Đây là mảnh ghép cuối cùng. DispatcherServlet chỉ làm việc với ViewResolver.
     * ViewResolver này sử dụng Template Engine ở trên để tạo ra kết quả cuối cùng
     * (mã HTML đã có data) và trả về cho trình duyệt của người dùng.
     */
    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver resolver = new ThymeleafViewResolver();
        // Bơm Template Engine vào cho View Resolver
        resolver.setTemplateEngine(templateEngine());
        // Set encoding cho toàn bộ view
        resolver.setCharacterEncoding("UTF-8");
        return resolver;
    }
}
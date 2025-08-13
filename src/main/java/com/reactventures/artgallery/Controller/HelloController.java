package com.reactventures.artgallery.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @Secured("ADMIN")
    @GetMapping("/admin/hello")
    public String greet(HttpServletRequest request){
        return "hello admin "+  request.getSession().getId();
    }
}

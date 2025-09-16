package grupo3mtech.co.ao.website.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String telaIndex() {
        return "landing/index"; 
    }
    /*
    @GetMapping("/sobre")
    public String telaSobre() {
        return "landing/sobre"; 
    }
    */
}

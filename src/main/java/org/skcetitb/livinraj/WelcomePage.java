package org.skcetitb.livinraj;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class WelcomePage {
    @GetMapping("/welcome")
    // public String getMethodName(@RequestParam String param) {
    //     return new String();
    // }
    
    public String welcome() {
        return "Welcome to Livinraj Application";
    }
    
}

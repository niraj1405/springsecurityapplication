package cyb.edu.springsecurity.baseapplication.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class welcomeController {

    @GetMapping("/test1")
    public String test() {
        return "Application Launched";
    }

    @GetMapping("/csrf-token")
    public CsrfToken retrieveCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    private List<String> students = new ArrayList<>(Arrays.asList("Niraj", "Amit", "Rahul"));

    // 1. GET - Saare students dekhne ke liye
    @GetMapping("/names")
    public List<String> getAllStudents() {
        return students;
    }

    // 2. POST - Naya student add karne ke liye
    @PostMapping("/addnames")
    public String addStudent(@RequestBody String name) {
        students.add(name);
        return "Student " + name + " successfully add ho gaya!";
    }
    //WE will use DB for username and password
      @GetMapping("/helloUser")
    public String helloUser() {
        return "Hello USER ✅";
    }

    @GetMapping("/helloAdmin")
    public String helloAdmin() {
        return "Hello ADMIN 🔥";
    }
}

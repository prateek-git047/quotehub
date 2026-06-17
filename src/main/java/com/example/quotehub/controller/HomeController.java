package com.example.quotehub.controller;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.GetMapping;
import java.time.*;import java.util.*;
@Controller public class HomeController{
List<String> q=List.of("Believe in yourself.","Stay consistent.","Small steps matter.","Keep learning.","Dream big.");
@GetMapping("/") public String home(Model m){
m.addAttribute("quote",q.get(new Random().nextInt(q.size())));
m.addAttribute("time",LocalDateTime.now());
m.addAttribute("java",System.getProperty("java.version"));
m.addAttribute("os",System.getProperty("os.name"));
return "index";}}
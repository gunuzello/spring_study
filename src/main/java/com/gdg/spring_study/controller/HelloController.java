package com.gdg.spring_study.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // 이 클래스가 REST API를 처리하는 컨트롤러임을 선언
public class HelloController {

    @GetMapping("/hello")  // GET 요청이 /hello로 오면 이 메서드 실행
    public String hello() {
        return "Hello, World!";
    }
}

package com.mcp.addition.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/mcp")
public class AdditionController {

    @PostMapping("/add")
    public Map<String, Object> addNumbers(@RequestBody Map<String, Object> payload) {
        try {
            int a = (int) payload.get("a");
            int b = (int) payload.get("b");
            int result = a + b;

            return Map.of(
                "success", true,
                "a", a,
                "b", b,
                "result", result,
                "message", "Addition successful"
            );
        } catch (Exception e) {
            return Map.of(
                "success", false,
                "error", e.getMessage()
            );
        }
    }
}


package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class TaskController {

    // API này sẽ trả về dữ liệu khi bạn truy cập /api/tasks
    @GetMapping("/api/tasks")
    public List<Task> getAllTasks() {
        return Arrays.asList(
                new Task(1L, "Học Java Spring Boot"),
                new Task(2L, "Deploy lên Render"),
                new Task(3L, "Tạo frontend deploy lên Vercel")
        );
    }
}
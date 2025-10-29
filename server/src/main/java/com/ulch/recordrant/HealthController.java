package com.ulch.recordrant;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/health")
public class HealthController {
  @GetMapping public String ok() { return "ok"; }
}

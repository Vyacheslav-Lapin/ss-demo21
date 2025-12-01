package ibs.training.spring.security.ssdemo2.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AboutController {

  @GetMapping("/about")
  public ResponseEntity<String> about() {
    return ResponseEntity.ok("Lorem ipsum dolor sit amet");
  }

  @GetMapping("/greeting")
  public ResponseEntity<String> greeting(@AuthenticationPrincipal(expression = "username") String username) {
    return ResponseEntity.ok("Hello, %s!".formatted(username));
  }
}

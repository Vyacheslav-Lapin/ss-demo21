package ibs.training.spring.security.ssdemo2.controllers;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AboutController {

  @GetMapping("/about")
  public ResponseEntity<@NonNull String> about() {
    return ResponseEntity.ok("Lorem ipsum dolor sit amet");
  }

  @GetMapping("/greeting")
  public ResponseEntity<@NonNull String> greeting(@AuthenticationPrincipal(expression = "username") String userName) {
    return ResponseEntity.ok("Hello, %s!".formatted(userName));
  }
}

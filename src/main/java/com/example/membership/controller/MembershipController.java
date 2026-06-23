
package com.example.membership.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MembershipController {

 @GetMapping("/plans")
 public String plans(){ return "Plans API"; }

 @PostMapping("/subscriptions")
 public String subscribe(){ return "Subscribe"; }

 @PutMapping("/subscriptions/{userId}/upgrade")
 public String upgrade(@PathVariable String userId){ return userId; }

 @PutMapping("/subscriptions/{userId}/downgrade")
 public String downgrade(@PathVariable String userId){ return userId; }

 @DeleteMapping("/subscriptions/{userId}")
 public String cancel(@PathVariable String userId){ return userId; }
}

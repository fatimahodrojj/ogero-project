package lb.gov.ogero.ogero_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api")
public class PingController {
 
    @GetMapping("/ping")
    public ResponseEntity<?> ping() {
       
        return ResponseEntity.ok(new Msg("pong", "الخادم شغال ✅"));
    }


    record Msg(String status, String message) {}
}

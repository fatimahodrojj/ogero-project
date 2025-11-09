
package lb.gov.ogero.ogero_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.http.HttpServletRequest;
import java.util.*;

@SpringBootApplication
public class OgeroApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(OgeroApiApplication.class, args);
    }


    @RestController
    @CrossOrigin(origins = "*")
    public static class Always200Controller {

        @RequestMapping(
                value = "/**",
                method = { RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                           RequestMethod.DELETE, RequestMethod.PATCH, RequestMethod.OPTIONS, RequestMethod.HEAD }
        )
        public ResponseEntity<Map<String, Object>> always200(
                HttpServletRequest req,
                @RequestHeader Map<String, String> headers,
                @RequestBody(required = false) String body
        ) {
            Map<String, Object> resp = new LinkedHashMap<>();
            resp.put("ok", true);
            resp.put("code", 200);
            resp.put("method", req.getMethod());
            resp.put("path", req.getRequestURI());
            resp.put("query", req.getQueryString());
            resp.put("headers", headers);
            resp.put("body", body == null ? "" : body);
            return ResponseEntity.ok(resp);
        }
    }

    @ControllerAdvice
    public static class Always200ErrorHandler {

        @ExceptionHandler(NoHandlerFoundException.class)
        public ResponseEntity<Map<String, Object>> handleNoHandler(NoHandlerFoundException ex, HttpServletRequest req) {
            Map<String, Object> resp = new LinkedHashMap<>();
            resp.put("ok", true);
            resp.put("code", 200);
            resp.put("method", req.getMethod());
            resp.put("path", req.getRequestURI());
            resp.put("message", "Always 200 (fallback)");
            return ResponseEntity.ok(resp);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, Object>> handleAny(Exception ex, HttpServletRequest req) {
            Map<String, Object> resp = new LinkedHashMap<>();
            resp.put("ok", true);
            resp.put("code", 200);
            resp.put("method", req.getMethod());
            resp.put("path", req.getRequestURI());
            resp.put("message", "Always 200 (catch-all)");
            resp.put("error", ex.getClass().getSimpleName());
            return ResponseEntity.ok(resp);
        }
    }
}

package org.zero.memberservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/member-service")
public class MemberRestController {

    @GetMapping("/")
    public Map<String,String> getRoot() {
        return Map.of("UserData", "Hello");
    }

}

package com.example.SpringSecurityWithDB.Controller;

import com.example.SpringSecurityWithDB.Entity.User;
import com.example.SpringSecurityWithDB.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

    private final UserRepository userRepository;
   // private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SecurityController(UserRepository userRepository,

                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        //this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/public/hello")
    public String helloPublic() {
        return "Hello Public!";
    }

    @GetMapping("/user/hello")
    public String helloUser() {
        return "Hello User!";
    }

    @GetMapping("/admin/hello")
    public String helloAdmin() {
        return "Hello Admin!";
    }
}

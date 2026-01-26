package com.example.SpringBootConceptsPractice.JWT;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/inventory")
public class InventoryController {

    @RequestMapping(method = RequestMethod.GET, path = "/get")
    public String greetWithId(@RequestParam("identifier") String id) {

        SecurityContext context = SecurityContextHolder.getContext();
        System.out.println(context.getAuthentication().getPrincipal().toString());
        for(GrantedAuthority authority : context.getAuthentication().getAuthorities()){
            System.out.println("Authority: " + authority.getAuthority());
        }


        System.out.println("Recieved request for inventory item with id: " + id);
        return "Here are the details for inventory item with id: " + id;
    }
}

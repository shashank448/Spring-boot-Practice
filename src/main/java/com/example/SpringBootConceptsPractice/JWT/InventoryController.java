package com.example.SpringBootConceptsPractice.JWT;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/inventory")
public class InventoryController {

    @RequestMapping(method = RequestMethod.GET, path = "/get")
    public String greetWithId(@RequestParam("identifier") String id) {
        System.out.println("Recieved request for inventory item with id: " + id);
        return "Here are the details for inventory item with id: " + id;
    }
}

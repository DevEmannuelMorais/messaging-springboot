package br.com.devemannuelmorais.messagingspringboot;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final HelloProducer service;


    public KafkaController(HelloProducer service) {
        this.service = service;
    }

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name ) {
        service.sendMessage(name);
        return "Hello " + name;
    }
}

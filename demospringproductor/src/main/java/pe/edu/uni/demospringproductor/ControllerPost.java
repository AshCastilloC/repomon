package pe.edu.uni.demospringproductor;

import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ControllerPost {
    @Autowired 
    JmsTemplate jmsTemplate;

    @PostMapping("/enviar")
    public GuiaRemision postMethodName(@RequestBody GuiaRemision entity) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);
        jmsTemplate.convertAndSend("AshlyCas", json);
        System.out.println(">>> Mensaje enviado correctamente");
        return entity;
    }
    
}
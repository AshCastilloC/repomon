package edu.pe.uni.democonsumidor;

import java.util.Map;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component 
public class ConsumidorComponent {

    @JmsListener(destination = "cola.demo", containerFactory = "queueListenerFactory")
    public void recibirMensajeDeCola(String mensaje) {
        System.out.println("Mensaje recibido de cola: " + mensaje);
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        System.out.println("Recibido: " + map);
    }

    // Escucha el primer tópico (topic.demo)
    @JmsListener(destination = "topic.demo", containerFactory = "topicListenerFactory")
    public void recibirDeTopic(String mensaje) {
        System.out.println("Mensaje recibido de topic.demo: " + mensaje);
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        System.out.println("Recibido: " + map);
    }

    
    @JmsListener(destination = "topic.nuevo", containerFactory = "topicListenerFactory")
    public void recibirDeTopicNuevo(String mensaje) {
        System.out.println("Mensaje recibido de topic.nuevo: " + mensaje);
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        System.out.println("Recibido en nuevo topic: " + map);
    }
}
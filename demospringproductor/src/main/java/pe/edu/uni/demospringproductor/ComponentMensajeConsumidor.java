package pe.edu.uni.demospringproductor;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentMensajeConsumidor {

    @JmsListener(destination = "AshlyCas")
    public void recibir(String json) {
        ObjectMapper om = new ObjectMapper();
        GuiaRemision g = om.readValue(json, GuiaRemision.class);
        System.out.println("<<< Mensaje recibido de Ashly");
        System.out.println("Transportista: " + g.transportista() + " | Placa: " + g.placa());
        double pesoTotal = 0;
        for (ItemGuia i : g.items()) {
            System.out.println("  - " + i.producto() + " x" + i.cantidad() + " (" + i.pesoKg() + " kg)");
            pesoTotal += i.pesoKg();
        }
        System.out.println("Peso total: " + pesoTotal + " kg");
    }
}
package pe.edu.uni.demospringproductor;

import java.util.List;

public record GuiaRemision(String transportista, String placa, List<ItemGuia> items) {
}
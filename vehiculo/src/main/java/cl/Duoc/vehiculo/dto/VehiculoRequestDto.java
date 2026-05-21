package cl.Duoc.vehiculo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoRequestDto {
    
    long id;
    String marca;
    String modelo;
    Integer ano;
    String color;
    String tipoCombustible;
}
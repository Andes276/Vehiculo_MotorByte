package cl.Duoc.vehiculo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
//import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;  

@Getter
@Setter
@NoArgsConstructor

public class VehiculoResponseDto {


    //se crea nuevamente el constructor
    public VehiculoResponseDto(long id, String marca, String modelo, Integer ano, String color, Integer kilometraje, String tipoCombustible) {  
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.color = color;
        this.kilometraje = kilometraje;
        this.tipoCombustible = tipoCombustible;
    }   
    
    @NotNull
    long id;
    @NotBlank
    String marca;
    @NotBlank
    String modelo;
    @NotNull
    Integer ano;
    @NotBlank
    String color;
    @NotNull
    Integer kilometraje;
    @NotBlank
    String tipoCombustible; 


//List<HistoryVehiculoResponseDto> history; // Relación con la entidad HistoryVehiculo    




}

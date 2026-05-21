package cl.Duoc.vehiculo.dto;

//se importan las anotaciones de validación de Jakarta Bean Validation para validar los campos del DTO.
//se importan las anotaciones de lombok para generar los métodos getter, setter, constructor sin argumentos y constructor con argumentos. 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class VehiculoResponseDto {


    //se crea nuevamente el constructor
    //public VehiculoResponseDto(long id, String marca, String modelo, Integer ano, String color, Integer kilometraje, String tipoCombustible) {  
    //    this.id = id;
    //    this.marca = marca;
    //    this.modelo = modelo;
    //    this.ano = ano;
    //    this.color = color;
    //    this.kilometraje = kilometraje;
    //    this.tipoCombustible = tipoCombustible;
    //}   
    

    //se definen los atributos del DTO con anotaciones de validación para asegurar que los datos sean correctos antes de ser procesados.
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
    List<HistoryVehiculoResponseDto> history; // Relación con la entidad HistoryVehiculo    




}

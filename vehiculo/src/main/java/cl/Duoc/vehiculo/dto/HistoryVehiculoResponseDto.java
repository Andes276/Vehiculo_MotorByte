package cl.Duoc.vehiculo.dto;

import cl.Duoc.vehiculo.model.Vehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class HistoryVehiculoResponseDto {

    @NotNull
    long id;
    @NotBlank
    String descripcion;   
    //@NotNull
    VehiculoResponseDto vehiculo;

    public HistoryVehiculoResponseDto(long id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

}

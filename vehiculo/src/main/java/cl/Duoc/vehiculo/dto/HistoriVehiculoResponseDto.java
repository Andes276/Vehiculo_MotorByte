package cl.Duoc.vehiculo.dto;

import cl.Duoc.vehiculo.model.vehiculo;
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


public class HistoriVehiculoResponseDto {



    @NotNull
    long id;
    @NotBlank
    String descripcion;   
    @NotNull
    VehiculoResponseDto vehiculo;
    //List<HistoriVehiculoResponseDto> history; // Relación con la entidad HistoryVehiculo

}

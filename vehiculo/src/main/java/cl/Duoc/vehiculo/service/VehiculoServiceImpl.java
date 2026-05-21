package cl.Duoc.vehiculo.service;

import cl.Duoc.vehiculo.dto.HistoryVehiculoResponseDto;
import cl.Duoc.vehiculo.dto.VehiculoRequestDto;
import cl.Duoc.vehiculo.dto.VehiculoResponseDto;
import cl.Duoc.vehiculo.model.Vehiculo;
import cl.Duoc.vehiculo.model.HistoryVehiculo;
import cl.Duoc.vehiculo.repository.HistoryVehiculoRepository;
import cl.Duoc.vehiculo.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;


@Service
@RequiredArgsConstructor

public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository Repository;   


    private Vehiculo toEntity(VehiculoResponseDto dto) {
        return new Vehiculo(
                dto.getId(),
                dto.getMarca(),
                dto.getModelo(),
                dto.getAno(),
                dto.getColor(),
                dto.getTipoCombustible()
        );  
    }



    private Vehiculo toEntity(VehiculoRequestDto dto) {
        return new Vehiculo(
                dto.getId(),
                dto.getMarca(),
                dto.getModelo(),
                dto.getAno(),
                dto.getColor(),
                dto.getTipoCombustible()
    );
}


    //se declara el método toDto para convertir una entidad vehiculo a un objeto VehiculoResponseDto.
private VehiculoResponseDto toDto(Vehiculo entity) { 
        if (entity.getHistory() != null) {
            return new VehiculoResponseDto(
                    entity.getId(),
                    entity.getMarca(),
                    entity.getModelo(),
                    entity.getAno(),
                    entity.getColor(),
                    entity.getKilometraje(),
                    entity.getTipoCombustible(),
                    entity.getHistory().stream().map(this::toDto).toList()
            );
        }
        return new VehiculoResponseDto(
                entity.getId(),
                entity.getMarca(),
                entity.getModelo(),
                entity.getAno(),
                entity.getColor(),
                entity.getKilometraje(),
                entity.getTipoCombustible(),
                null
        );
    }

private HistoryVehiculoResponseDto toDto(HistoryVehiculo entity) {
        return new HistoryVehiculoResponseDto(
                entity.getId(),
                entity.getDescripcion()
        );
    }
    



    @Override
    public VehiculoResponseDto findById(Long id) {
        return (Repository.findById(id).map(this::toDto).orElse(null));  
    }

    //el findAll traera todos los vehiculos de la base de datos y los convertira a una lista de objetos VehiculoResponseDto utilizando el método toDto.
    @Override
    public List<VehiculoResponseDto> findAll() {
        return Repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public VehiculoResponseDto Create(VehiculoResponseDto dto) {
        return toDto(Repository.save(toEntity(dto)));
    }

    //@Override
    //public VehiculoResponseDto Update(VehiculoResponseDto dto) {
    //    return toDto(Repository.save(toEntity(dto)));
    //}

    @Override
    public boolean DeleteById(Long id) {
        if (Repository.existsById(id)) {
            Repository.deleteById(id);
            return true;
        }         
        return false;
    }


    @Override
    public VehiculoResponseDto Update(Long id, VehiculoResponseDto vehiculoResponseDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Update'");
    }   


}
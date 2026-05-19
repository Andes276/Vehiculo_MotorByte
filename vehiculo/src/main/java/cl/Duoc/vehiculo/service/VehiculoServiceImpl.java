package cl.Duoc.vehiculo.service;

import cl.Duoc.vehiculo.dto.HistoriVehiculoResponseDto;
import cl.Duoc.vehiculo.dto.VehiculoResponseDto;
import cl.Duoc.vehiculo.model.vehiculo;
import cl.Duoc.vehiculo.repository.HistoryVehiculoRepository;
import cl.Duoc.vehiculo.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;


@Service
@RequiredArgsConstructor

public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository Repository;   

  // public VehiculoServiceImpl(repository.HistoryVehiculoRepository historyVehiculoRepository) {
    //this.repository = repository;
    

    private vehiculo toEntity(VehiculoResponseDto dto) {
        return new vehiculo(
                dto.getId(),
                dto.getMarca(),
                dto.getModelo(),
                dto.getAno(),
                dto.getColor(),
                dto.getTipoCombustible()
        );  
    }

    //se declara el método toDto para convertir una entidad vehiculo a un objeto VehiculoResponseDto.
    private VehiculoResponseDto toDto(vehiculo entity) {
        return new VehiculoResponseDto(
                entity.getId(),
                entity.getMarca(),
                entity.getModelo(),
                entity.getAno(),
                entity.getColor(),
                entity.getKilometraje(),
                entity.getTipoCombustible()
                //entity.getHistoryVehiculo().stream().map(this::toDtoHistory).toList()
        );
    }

//    private historiVehiculoResponseDto toDtoHistory(vehiculo entity) {
//        return new historiVehiculoResponseDto(
//                entity.getId(),
//                entity.getDescripcion(),
//                toDto(entity.getVehiculo()
//        );
//    }


    @Override
    public VehiculoResponseDto findById(Long id) {
        return toDto(Repository.findById(id).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado")));   
    }

    //el findAll traera todos los vehiculos de la base de datos y los convertira a una lista de objetos VehiculoResponseDto utilizando el método toDto.
    @Override
    public java.util.List<VehiculoResponseDto> findAll() {
        return Repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public VehiculoResponseDto Create(VehiculoResponseDto vehiculoResponseDto) {
        return toDto(Repository.save(toEntity(vehiculoResponseDto)));
    }

    @Override
    public VehiculoResponseDto Update(Long id, VehiculoResponseDto vehiculoResponseDto) {
        return toDto(Repository.save(toEntity(vehiculoResponseDto)));
    }

    @Override
    public boolean DeleteById(Long id) {
        if (Repository.existsById(id)) {
            Repository.deleteById(id);
            return true;
        }         
        return false;
    }   


}
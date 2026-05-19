package cl.Duoc.vehiculo.service;

import cl.Duoc.vehiculo.dto.VehiculoResponseDto;
import java.util.List;

public interface VehiculoService { 
  VehiculoResponseDto findById(Long id); 
  List<VehiculoResponseDto> findAll();
  VehiculoResponseDto Create(VehiculoResponseDto vehiculoResponseDto);
  VehiculoResponseDto Update(Long id, VehiculoResponseDto vehiculoResponseDto);
  boolean DeleteById(Long id);
} 



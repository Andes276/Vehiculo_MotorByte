package cl.Duoc.vehiculo.controller;

import cl.Duoc.vehiculo.dto.VehiculoResponseDto;
import cl.Duoc.vehiculo.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
@RequiredArgsConstructor
public class VehiculoController {

    private final VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<VehiculoResponseDto>> findAll() {
        return ResponseEntity.ok(vehiculoService.findAll());
    }
}
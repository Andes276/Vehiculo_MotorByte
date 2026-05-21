package cl.Duoc.vehiculo.controller;

import cl.Duoc.vehiculo.dto.VehiculoResponseDto;
import cl.Duoc.vehiculo.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
//import org.hibernate.engine.jdbc.env.internal.LobCreationLogging_.logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/vehiculos")
@RequiredArgsConstructor
public class VehiculoController {

    private final VehiculoService Service;
    private static final Logger logger = LoggerFactory.getLogger(VehiculoController.class);

    @GetMapping
    public ResponseEntity<List<VehiculoResponseDto>> findAll() {
        logger.info("Obteniendo todos los vehículos");
        return ResponseEntity.ok(Service.findAll());
    }


}
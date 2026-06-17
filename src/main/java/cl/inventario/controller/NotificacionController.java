package cl.inventario.controller;

import cl.inventario.dto.request.InventarioRequestDTO;
import cl.inventario.dto.response.InventarioResponseDTO;
import cl.inventario.service.InventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
@Tag(name = "Inventarios", description = "Operaciones relacionadas con los inventarios")
public class NotificacionController {

    @Autowired
    private final InventarioService inventarioService;

    @GetMapping("/{id}")
    @Operation(summary = "Buscar inventario por Id", description = "Obtiene buscar un inventario por su Id.")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        return ResponseEntity.ok(inventarioService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Buscar todos los inventarios", description = "Obtiene toda una lista de los inventarios.")
    public ResponseEntity<?> buscarTodo(){
        return ResponseEntity.ok(inventarioService.buscarTodo());
    }

    @PostMapping
    @Operation(summary = "Agregar inventario", description = "Obtiene agregar inventario.")
    public ResponseEntity<?> agregar(@Valid @RequestBody InventarioRequestDTO dto) {
        return ResponseEntity.status(201).body(inventarioService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar inventario por Id", description = "Obtiene eliminar un inventario por su Id.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        if (inventarioService.buscarPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        inventarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar inventario", description = "Obtiene actualizar un inventario por su Id.")
    public ResponseEntity<InventarioResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody InventarioRequestDTO dto) {
        return inventarioService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}

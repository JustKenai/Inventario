package cl.inventario.service;

import cl.inventario.dto.request.InventarioRequestDTO;
import cl.inventario.dto.response.InventarioResponseDTO;
import cl.inventario.model.Inventario;
import cl.inventario.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final InventarioRepository inventarioRepository;

    private InventarioResponseDTO mapToDTO(Inventario i) {
        return new InventarioResponseDTO(
                i.getId(),
                i.getNombre(),
                i.getCategoria(),
                i.getCantidad(),
                i.getFechaUltimoMantenimiento()
        );
    }

    public Optional<InventarioResponseDTO> buscarPorId(Long id){
        return inventarioRepository.findById(id).map(this::mapToDTO);

    }

    public void eliminar(Long id){
        inventarioRepository.deleteById(id);
    }

    public InventarioResponseDTO guardar(InventarioRequestDTO dto){
        Inventario inventario = new Inventario(
                null,
                dto.getNombre(),
                dto.getCategoria(),
                dto.getCantidad(),
                dto.getFechaUltimoMantenimiento()
        );
        return mapToDTO(inventarioRepository.save(inventario));
    }

    public List<InventarioResponseDTO> buscarTodo(){
        return inventarioRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<InventarioResponseDTO> actualizar(Long id, InventarioRequestDTO dto) {
        return inventarioRepository.findById(id).map(existente -> {
            existente.setNombre(dto.getNombre());
            existente.setCategoria(dto.getCategoria());
            existente.setCantidad(dto.getCantidad());
            existente.setFechaUltimoMantenimiento(dto.getFechaUltimoMantenimiento());
            return mapToDTO(inventarioRepository.save(existente));
        });
    }
}
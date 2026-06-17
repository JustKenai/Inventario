package cl.inventario.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventarioResponseDTO {
    private Long id;
    private String nombre;
    private String categoria;
    private Integer cantidad;
    private Date fechaUltimoMantenimiento;
}

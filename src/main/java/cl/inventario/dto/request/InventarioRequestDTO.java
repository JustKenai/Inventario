package cl.inventario.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventarioRequestDTO {

    @NotBlank(message = "Ingrese algun mensaje para el socio")
    private String nombre;

    @NotBlank(message = "Ingrese algun mensaje para el socio")
    private String categoria;

    @PositiveOrZero (message = "Ingrese algun mensaje para el socio")
    private Integer cantidad;

    @NotBlank(message = "Ingrese algun mensaje para el socio")
    private Date fechaUltimoMantenimiento;
}

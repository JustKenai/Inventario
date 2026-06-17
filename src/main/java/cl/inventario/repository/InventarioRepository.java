package cl.inventario.repository;

import cl.inventario.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;


/*
 * JpaRepository<Entidad, TipoPK> hereda:
 * save()        → INSERT o UPDATE automático
 * findById()    → SELECT WHERE id = ?
 * findAll()     → SELECT * FROM categorias
 * deleteById()  → DELETE WHERE id = ?
 * count()       → SELECT COUNT(*)
 * existsById()  → comprueba si existe un id
 * */

public interface InventarioRepository extends JpaRepository<Inventario, Long> {

}

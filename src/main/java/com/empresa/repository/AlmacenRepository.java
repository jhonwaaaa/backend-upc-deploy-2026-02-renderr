
package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.entity.Almacen;
import com.empresa.dto.AlmacenUbicacionDTO;
import com.empresa.dto.AlmacenTipoDTO;
import com.empresa.dto.AlmacenEstadoDTO;

public interface AlmacenRepository extends JpaRepository<Almacen, Integer> {

    // Comprobar nombre duplicado en cualquier estado
    @Query("SELECT COUNT(a) FROM Almacen a " +
           "WHERE LOWER(TRIM(a.nombre)) = LOWER(TRIM(:nombre))")
    long contarPorNombre(@Param("nombre") String nombre);

    // Al actualizar, excluir el propio almacen
    @Query("SELECT COUNT(a) FROM Almacen a " +
           "WHERE LOWER(TRIM(a.nombre)) = LOWER(TRIM(:nombre)) " +
           "AND a.idAlmacen <> :id")
    long contarPorNombreEnOtroAlmacen(
            @Param("nombre") String nombre,
            @Param("id") Integer id);

    // Consulta dinamica por Nombre y Tipo
    @Query("SELECT a FROM Almacen a WHERE " +
           "LOWER(a.nombre) LIKE ?1 AND " +
           "(?2 = -1 OR a.tipoAlmacen.idDataCatalogo = ?2) " +
           "ORDER BY a.idAlmacen ASC")
    public List<Almacen> consultaDinamica(
            String nombre, int tipo);

    // Reporte por ubicacion
    @Query("SELECT new com.empresa.dto.AlmacenUbicacionDTO(" +
           "a.ubicacionAlmacen.descripcion, COUNT(a)) " +
           "FROM Almacen a " +
           "GROUP BY a.ubicacionAlmacen.descripcion " +
           "ORDER BY COUNT(a) DESC")
    public List<AlmacenUbicacionDTO> cantidadPorUbicacion();

    // Reporte por tipo
    @Query("SELECT new com.empresa.dto.AlmacenTipoDTO(" +
           "a.tipoAlmacen.descripcion, COUNT(a)) " +
           "FROM Almacen a " +
           "GROUP BY a.tipoAlmacen.descripcion " +
           "ORDER BY COUNT(a) DESC")
    public List<AlmacenTipoDTO> cantidadPorTipo();

    // Reporte por estado
    @Query("SELECT new com.empresa.dto.AlmacenEstadoDTO(" +
           "CASE WHEN a.estado = '1' " +
           "THEN 'Activo' ELSE 'Inactivo' END, " +
           "COUNT(a)) " +
           "FROM Almacen a " +
           "GROUP BY a.estado")
    public List<AlmacenEstadoDTO> cantidadPorEstado();
}

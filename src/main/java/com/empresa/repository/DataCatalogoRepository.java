package com.empresa.repository;

import com.empresa.entity.DataCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DataCatalogoRepository extends JpaRepository<DataCatalogo, Integer> {
    List<DataCatalogo> findByDescripcionContainingIgnoreCase(String descripcion);
	@Query("Select r from DataCatalogo r where r.catalogo.idCatalogo =  ?1 order by descripcion asc")
	List<DataCatalogo> listaDataCatalogo(int idTipo);
}

package com.empresa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Almacen;
import com.empresa.entity.DataCatalogo;
import com.empresa.entity.Producto;
import com.empresa.entity.Proveedor;
import com.empresa.service.AlmacenService;
import com.empresa.service.DataCatalogoService;
import com.empresa.service.ProductoService;
import com.empresa.service.ProveedorService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/util")
@RequiredArgsConstructor
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class UtilController {

	private final DataCatalogoService dataCatalogoService;
	private final AlmacenService almacenService;
	private final ProveedorService proveedorService;
	private final ProductoService productoService;

	// ---------------------------------------------------------------
	// Combos de claves foraneas hacia otras tablas
	// ---------------------------------------------------------------

	// OrdenCompra (idAlmacen), StockAlmacen (idAlmacen)
	@GetMapping("/listaAlmacenes")
	@ResponseBody
	public List<Almacen> listaAlmacenes() {
		return almacenService.listaAlmacen();
	}

	// OrdenCompra (idProveedor)
	@GetMapping("/listaProveedores")
	@ResponseBody
	public List<Proveedor> listaProveedores() {
		return proveedorService.listaProveedor();
	}

	// StockAlmacen (idProducto)
	@GetMapping("/listaProductos")
	@ResponseBody
	public List<Producto> listaProductos() {
		return productoService.listaProducto();
	}

	// ---------------------------------------------------------------
	// Combos de claves foraneas hacia datacatalogo
	// ---------------------------------------------------------------

	// Producto (idCategoria)
	@GetMapping("/listaCategoriaDeProducto")
	@ResponseBody
	public List<DataCatalogo> listaCategoriaDeProducto() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_01_CATEGORIA_DE_PRODUCTO);
	}

	// Producto (idUnidadMedida)
	@GetMapping("/listaUnidadDeMedida")
	@ResponseBody
	public List<DataCatalogo> listaUnidadDeMedida() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_03_UNIDAD_DE_MEDIDA);
	}

	// OrdenCompra (idEstadoOrden)
	@GetMapping("/listaEstadoDeOrden")
	@ResponseBody
	public List<DataCatalogo> listaEstadoDeOrden() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_04_ESTADO_DE_ORDEN);
	}

	// Almacen (idUbicacionAlmacen)
	@GetMapping("/listaUbicacionDeAlmacen")
	@ResponseBody
	public List<DataCatalogo> listaUbicacionDeAlmacen() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_05_UBICACION_DE_ALMACEN);
	}

	// Almacen (idTipoAlmacen)
	@GetMapping("/listaTipoDeAlmacen")
	@ResponseBody
	public List<DataCatalogo> listaTipoDeAlmacen() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_06_TIPO_DE_ALMACEN);
	}

	// Proveedor (idTipoProveedor)
	@GetMapping("/listaTipoDeProveedor")
	@ResponseBody
	public List<DataCatalogo> listaTipoDeProveedor() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_07_TIPO_DE_PROVEEDOR);
	}

	// Proveedor (idCondicionPago)
	@GetMapping("/listaCondicionDePago")
	@ResponseBody
	public List<DataCatalogo> listaCondicionDePago() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_08_CONDICION_DE_PAGO);
	}

	// Pertenece a MovimientoInventario (no lo usan los cinco registros de los alumnos)
	@GetMapping("/listaTipoDeMovimiento")
	@ResponseBody
	public List<DataCatalogo> listaTipoDeMovimiento() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_02_TIPO_DE_MOVIMIENTO);
	}
}

package com.uisrael.consumoapi.modelo.dto.request;

import lombok.Data;

@Data
public class ProductoRequestDTO {
	
	private int idProducto;
	private String nombreProdcuto;
	private int precio;
	private int stock;

}

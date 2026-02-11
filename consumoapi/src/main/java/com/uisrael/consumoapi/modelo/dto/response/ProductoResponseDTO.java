package com.uisrael.consumoapi.modelo.dto.response;

import lombok.Data;

@Data
public class ProductoResponseDTO {

	private int idProducto;
	private String nombreProdcuto;
	private int precio;
	private int stock;
}

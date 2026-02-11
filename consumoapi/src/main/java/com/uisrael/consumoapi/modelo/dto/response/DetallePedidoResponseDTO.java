package com.uisrael.consumoapi.modelo.dto.response;

import lombok.Data;

@Data
public class DetallePedidoResponseDTO {

	private int idDetallePedido;
	private int total;
	private String estadoPedido;
	private int precioPedido;	
}

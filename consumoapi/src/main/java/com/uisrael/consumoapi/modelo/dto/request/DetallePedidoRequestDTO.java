package com.uisrael.consumoapi.modelo.dto.request;

import lombok.Data;

@Data
public class DetallePedidoRequestDTO {

	private int idDetallePedido;
	private int total;
	private String estadoPedido;
	private int precioPedido;
}

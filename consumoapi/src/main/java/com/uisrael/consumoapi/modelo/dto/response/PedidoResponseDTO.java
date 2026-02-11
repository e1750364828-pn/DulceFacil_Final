package com.uisrael.consumoapi.modelo.dto.response;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PedidoResponseDTO {


	private int idPedido;
	private LocalDate fechaPedido;
	private int cantidadPedido;
	
	
}

package com.uisrael.consumoapi.modelo.dto.request;

import java.time.LocalDate;
import lombok.Data;

@Data
public class PedidoRequestDTO {
	
	private int idPedido;
	private LocalDate fechaPedido;
	private int cantidadPedido;

}

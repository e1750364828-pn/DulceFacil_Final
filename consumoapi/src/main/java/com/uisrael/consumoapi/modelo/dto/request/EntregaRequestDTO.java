package com.uisrael.consumoapi.modelo.dto.request;

import java.time.LocalDate;


import lombok.Data;

@Data
public class EntregaRequestDTO {
 
	private int idEntrega;
	private LocalDate fechaEntrega;
	private Boolean estado;

}

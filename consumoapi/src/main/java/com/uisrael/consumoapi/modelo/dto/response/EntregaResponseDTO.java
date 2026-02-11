package com.uisrael.consumoapi.modelo.dto.response;

import java.time.LocalDate;


import lombok.Data;

@Data
public class EntregaResponseDTO {
	
	private int idEntrega;
	private LocalDate fechaEntrega;
	private Boolean estado;

}

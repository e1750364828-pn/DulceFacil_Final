package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.DetallePedidoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.DetallePedidoResponseDTO;
import com.uisrael.consumoapi.service.IDetallePedidoServicio;

@Controller
@RequestMapping("/detallepedido") // url
public class DetallePedidoControlador {

	@Autowired
	private IDetallePedidoServicio servicioDetallePedido;

	@GetMapping
	public String listarDetallePedido(Model model) {

		List<DetallePedidoResponseDTO> contenidoBD =
				servicioDetallePedido.listarDetallePedido(); // recuperar datos de la BD por medio de la API
		model.addAttribute("listadetallepedido", contenidoBD); // paso info al html
		return "/detallepedido/listardetallepedido"; // ubicacion fisica
	}

	@GetMapping("/nuevo") // url
	public String nuevoDetallePedido(Model model) {

		model.addAttribute("detallePedido", new DetallePedidoRequestDTO());
		// crea o envia objeto vacio al html para ser llenado
		return "/detallepedido/NuevoDetallepedido"; // ubicacion fisica
	}

	@PostMapping
	public String guardarDetallePedido(@ModelAttribute DetallePedidoRequestDTO detallePedido) {
		servicioDetallePedido.crearDetallePedido(detallePedido); // enviar al api para guardar
		return "redirect:/detallepedido";
	}

}

package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.PedidoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.PedidoResponseDTO;
import com.uisrael.consumoapi.service.IPedidoServicio;

@Controller
@RequestMapping("/pedido") // url
public class PedidoControlador {

	@Autowired
	private IPedidoServicio servicioPedido;

	@GetMapping
	public String listarPedido(Model model) {

		List<PedidoResponseDTO> contenidoBD =
				servicioPedido.listarPedido(); // recuperar datos de la BD por medio de la API
		model.addAttribute("listapedido", contenidoBD); // paso info al html
		return "/pedido/listarpedido"; // ubicacion fisica
	}

	@GetMapping("/nuevo") // url
	public String nuevoPedido(Model model) {

		model.addAttribute("pedido", new PedidoRequestDTO());
		// crea o envia objeto vacio al html para ser llenado
		return "/pedido/NuevoPedido"; // ubicacion fisica
	}

	@PostMapping
	public String guardarPedido(@ModelAttribute PedidoRequestDTO pedido) {
		servicioPedido.crearPedido(pedido); // enviar al api para guardar
		return "redirect:/pedido";
	}

}

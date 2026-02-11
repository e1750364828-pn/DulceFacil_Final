package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.ClienteRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.ClienteResponseDTO;
import com.uisrael.consumoapi.service.IClienteServicio;

@Controller
@RequestMapping("/cliente")    // url
public class ClienteControlador {
	
	@Autowired
	private IClienteServicio servicioCliente;
	
	@GetMapping
	public String listarCliente(Model model) {
		
		List<ClienteResponseDTO> contenidoBD= servicioCliente.listarCliente(); //recuperar detaos de la BD por medio de la API
		model.addAttribute("listacliente", contenidoBD); //paso info al html
		return "/cliente/listarcliente";  //ubicacion fisica
	}
	
	@GetMapping("/nuevo")    // url
	public String NuevoCliente(Model model) {
		
		model.addAttribute("cliente", new ClienteRequestDTO());  // crea o envia objeto vacio al html para ser llenado
		return "/cliente/NuevoCliente";  //ubicacion fisica
	}

	@PostMapping
	public String guardarCliente(@ModelAttribute ClienteRequestDTO cliente) {
		servicioCliente.crearCliente(cliente); //enviar al api para guardar
		return "redirect:/cliente";
	}

}

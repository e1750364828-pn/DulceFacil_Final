package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.UsuarioRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.UsuarioResponseDTO;
import com.uisrael.consumoapi.service.IUsuarioServicio;

@Controller
@RequestMapping("/usuario") // url
public class UsuarioControlador {

	@Autowired
	private IUsuarioServicio servicioUsuario;

	@GetMapping
	public String listarUsuario(Model model) {

		List<UsuarioResponseDTO> contenidoBD =
				servicioUsuario.listarUsuario(); // recuperar datos de la BD por medio de la API
		model.addAttribute("listausuario", contenidoBD); // paso info al html
		return "/usuario/listarusuario"; // ubicacion fisica
	}

	@GetMapping("/nuevo") // url
	public String nuevoUsuario(Model model) {

		model.addAttribute("usuario", new UsuarioRequestDTO());
		// crea o envia objeto vacio al html para ser llenado
		return "/usuario/NuevoUsuario"; // ubicacion fisica
	}

	@PostMapping
	public String guardarUsuario(@ModelAttribute UsuarioRequestDTO usuario) {
		servicioUsuario.crearUsuario(usuario); // enviar al api para guardar
		return "redirect:/usuario";
	}

}

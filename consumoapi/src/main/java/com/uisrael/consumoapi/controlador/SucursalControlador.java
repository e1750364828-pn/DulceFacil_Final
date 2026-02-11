package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.SucursalRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.SucursalResponseDTO;
import com.uisrael.consumoapi.service.ISucursalServicio;

@Controller
@RequestMapping("/sucursal") // url
public class SucursalControlador {

	@Autowired
	private ISucursalServicio servicioSucursal;

	@GetMapping
	public String listarSucursal(Model model) {

		List<SucursalResponseDTO> contenidoBD =
				servicioSucursal.listarSucursal(); // recuperar datos de la BD por medio de la API
		model.addAttribute("listasucursal", contenidoBD); // paso info al html
		return "/sucursal/listarsucursal"; // ubicacion fisica
	}

	@GetMapping("/nuevo") // url
	public String nuevaSucursal(Model model) {

		model.addAttribute("sucursal", new SucursalRequestDTO());
		// crea o envia objeto vacio al html para ser llenado
		return "/sucursal/NuevaSucursal"; // ubicacion fisica
	}

	@PostMapping
	public String guardarSucursal(@ModelAttribute SucursalRequestDTO sucursal) {
		servicioSucursal.crearSucursal(sucursal); // enviar al api para guardar
		return "redirect:/sucursal";
	}

}

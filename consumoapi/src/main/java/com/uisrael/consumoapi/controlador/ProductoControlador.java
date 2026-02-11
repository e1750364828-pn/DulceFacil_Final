package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.ProductoResponseDTO;
import com.uisrael.consumoapi.service.IProductoServicio;

@Controller
@RequestMapping("/producto") // url
public class ProductoControlador {

	@Autowired
	private IProductoServicio servicioProducto;

	@GetMapping
	public String listarProducto(Model model) {

		List<ProductoResponseDTO> contenidoBD =
				servicioProducto.listarProducto(); // recuperar datos de la BD por medio de la API
		model.addAttribute("listaproducto", contenidoBD); // paso info al html
		return "/producto/listarproducto"; // ubicacion fisica
	}

	@GetMapping("/nuevo") // url
	public String nuevoProducto(Model model) {

		model.addAttribute("producto", new ProductoRequestDTO());
		// crea o envia objeto vacio al html para ser llenado
		return "/producto/NuevoProducto"; // ubicacion fisica
	}

	@PostMapping
	public String guardarProducto(@ModelAttribute ProductoRequestDTO producto) {
		servicioProducto.crearProducto(producto); // enviar al api para guardar
		return "redirect:/producto";
	}

}

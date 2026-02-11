package com.uisrael.consumoapi.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.consumoapi.modelo.dto.request.EntregaRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.EntregaResponseDTO;
import com.uisrael.consumoapi.service.IEntregaServicio;

@Controller
@RequestMapping("/entrega")    // url
public class EntregaControlador {

    @Autowired
    private IEntregaServicio servicioEntrega;

    @GetMapping
    public String listarEntrega(Model model) {

        List<EntregaResponseDTO> contenidoBD = servicioEntrega.listarEntrega(); // recuperar datos de la BD por medio de la API
        model.addAttribute("listaentrega", contenidoBD); // paso info al html
        return "/entrega/listarentrega";  // ubicación física
    }

    @GetMapping("/nueva")    // url
    public String NuevaEntrega(Model model) {

        model.addAttribute("entrega", new EntregaRequestDTO()); // objeto vacío al html
        return "/entrega/NuevaEntrega";  // ubicación física
    }

    @PostMapping
    public String guardarEntrega(@ModelAttribute EntregaRequestDTO entrega) {
    	servicioEntrega.crearEntrega(entrega); // enviar al api para guardar
        return "redirect:/entrega";
    }
}
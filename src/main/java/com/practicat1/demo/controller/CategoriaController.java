package com.practicat1.demo.controller;


import com.practicat1.demo.model.Categoria;
import com.practicat1.demo.repository.CategoriaRepository;
import com.practicat1.demo.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;


    @GetMapping("/lista")
    public String listarCategorias(Model model) {

        List<Categoria> categorias = categoriaService.obtenerCategorias();

        model.addAttribute("categorias", categorias);
        return "categoria/lista";

    }

    @GetMapping("/crear")
    public String mostrarFormCrear(Model model) {

        model.addAttribute("categoria", new Categoria());
        return "categoria/crear";
    }

    @PostMapping("/crear")
    public String procesarFormCrear(@ModelAttribute Categoria categoria) {
        categoriaService.guardarCategoria(categoria);

        return "redirect:/categorias/lista";
    }

}

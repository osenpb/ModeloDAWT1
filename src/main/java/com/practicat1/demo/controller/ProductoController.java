package com.practicat1.demo.controller;


import com.practicat1.demo.model.Producto;
import com.practicat1.demo.repository.ProductoRepository;
import com.practicat1.demo.service.CategoriaService;
import com.practicat1.demo.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;



    @GetMapping("/lista")
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.obtenerProductos();

        model.addAttribute("productos", productos);
        return "producto/lista";

    }


    @GetMapping("/crear")
    public String mostrarFormCrear(Model model) {

        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.obtenerCategorias());
        return "producto/crear";

    }

    @PostMapping("/crear")
    public String procesarFormCrear(@ModelAttribute Producto producto) {
        productoService.guardarProducto(producto);
        return "redirect:/productos/lista";

    }


}

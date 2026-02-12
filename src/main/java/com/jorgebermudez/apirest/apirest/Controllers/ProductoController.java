package com.jorgebermudez.apirest.apirest.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jorgebermudez.apirest.apirest.Repositories.ProductoRepository;
import com.jorgebermudez.apirest.apirest.Entities.Producto;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/productos")

public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping // http get de todos los productos/ CRUD : R
    public List<Producto> obteneProductos(){
        return productoRepository.findAll();
    }

    @GetMapping("/{id}") // http para un solo producto/ CRUD: R
        public Producto obtenerProductoPorId(@PathVariable Long id){
            return productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("No se encontró el producto con el Id: " + id));
    }


    @PostMapping // http post/ CRUD : C
    public Producto crearProducto(@RequestBody Producto producto){
        return productoRepository.save(producto);
    }

    @PutMapping("/{id}") // http put/ CRUD : U
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto detallesProducto){
         Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No se encontró el producto con el Id: " + id));

        producto.setNombre(detallesProducto.getNombre());
        producto.setPrecio(detallesProducto.getPrecio());

        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}") // http Delete/ CRUD : D
    public String borrarProducto(@PathVariable Long id){
        Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No se encontró el producto con el Id: " + id));

        productoRepository.delete(producto);
        return "El producto con el Id: " + id + "fue eliminado correctamente";
    }
        

    

    
}

package com.ariel.ferreteria.controller;


import com.ariel.ferreteria.model.Herramienta;
import com.ariel.ferreteria.service.IHerramientaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RestController
public class HerramientaController {
    
    @Autowired 
    private IHerramientaService interHerramienta;
    
    @GetMapping("/herramientas/traer")
    public List<Herramienta> getHerramientas() {
        return interHerramienta.getHerramientas();
    }

    @PostMapping("/herramientas/crear")
    public String createHerramienta(@RequestBody Herramienta herra) {
        interHerramienta.saveHerramienta(herra);
        return "La herramienta fue creada correctamente";
    }
    
    @GetMapping("herramientas/buscar/{id}")
    public Herramienta findById(@PathVariable Long id){     
    return interHerramienta.findHerramienta(id);
    }
    @DeleteMapping("/herramientas/borrar/{id}")
    public String deleteHerramienta(@PathVariable Long id) {
        interHerramienta.deleteHerramienta(id);
        return "La herramienta fue eliminada correctamente";
    }

    @PutMapping("/herramientas/editar/{id_original}")
    public Herramienta editHerramienta(
            @PathVariable Long id_original,
            @RequestParam(required = false, name = "id") Long nuevaId,
            @RequestParam(required = false, name = "nombre") String nuevoNombre,
            @RequestParam(required = false, name = "marca") String nuevaMarca,
            @RequestParam(required = false, name = "categoria") String nuevaCategoria,
            @RequestParam(required = false, name = "precio") Double nuevoPrecio,
            @RequestParam(required = false, name = "cantidadDisponibleStock") int nuevaCantidadDisponibleStock,
            @RequestParam(required = false, name = "descripcion") String nuevaDescripcion) {

        // 1. Buscar la herramienta existente
        Herramienta herra = interHerramienta.findHerramienta(id_original);

        if (herra == null) {
            throw new RuntimeException("No se encontró la herramienta con id: " + id_original);
        }

        // 2. Actualizar solo los campos que vienen (los que no son null)
        if (nuevaId != null) herra.setId(nuevaId);
        if (nuevoNombre != null) herra.setNombre(nuevoNombre);
        if (nuevaMarca != null) herra.setMarca(nuevaMarca);
        if (nuevaCategoria != null) herra.setCategoria(nuevaCategoria);
        if (nuevoPrecio != null) herra.setPrecio(nuevoPrecio);
        herra.setCantidadDisponibleStock(nuevaCantidadDisponibleStock);
        if (nuevaDescripcion != null) herra.setDescripcion(nuevaDescripcion);

        // 3. Guardar los cambios
        interHerramienta.saveHerramienta(herra);

        // 4. Retornar la herramienta actualizada
        return herra;
    }
}
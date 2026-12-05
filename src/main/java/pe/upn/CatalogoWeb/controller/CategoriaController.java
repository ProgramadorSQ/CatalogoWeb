package pe.upn.CatalogoWeb.controller;

import java.net.URI;
import java.util.List;

import pe.upn.CatalogoWeb.dto.CategoriaRequest;
import pe.upn.CatalogoWeb.entity.Categorias;
import pe.upn.CatalogoWeb.service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/Categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<Categorias> obtenerCategorias() {
            return categoriaService.obtenerCategorias();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categorias> obtenerCategoriaPorId(@PathVariable Long id){
        return categoriaService.obtenerCategoriaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()); 
    }

    @PostMapping
    public ResponseEntity<Categorias> crearContacto(@RequestBody CategoriaRequest solicitud) {
        Categorias guardado = categoriaService.crearCategorias(solicitud);

        return ResponseEntity
                .created(URI.create("/api/Categorias/" + guardado.getid()))
                .body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categorias> actualizarContacto(
            @PathVariable Long id,
            @RequestBody CategoriaRequest solicitud) {
        return categoriaService.actualizarCategoria(id, solicitud)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarContacto(@PathVariable Long id) {
        if (categoriaService.eliminarCategoria(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}

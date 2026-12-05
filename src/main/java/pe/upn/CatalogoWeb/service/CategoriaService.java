package pe.upn.CatalogoWeb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.upn.CatalogoWeb.dto.CategoriaRequest;
import pe.upn.CatalogoWeb.entity.Categorias;
import pe.upn.CatalogoWeb.repository.CategoriaRepository;

@Service
@Transactional
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }    

    @Transactional(readOnly = true)
    public List<Categorias> obtenerCategorias(){
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Categorias> obtenerCategoriaPorId(Long id){
        return categoriaRepository.findById(id);
    }

    public Categorias crearCategorias(CategoriaRequest solicitud){
        Categorias  categoria = new Categorias(
            solicitud.Categoria()
        );
        return categoriaRepository.save(categoria);
    }

    public Optional<Categorias> actualizarCategoria(Long id, CategoriaRequest solicitud){
        return categoriaRepository.findById(id)
                .map(categoria -> {
                    categoria.actualizarDatos(
                        solicitud.Categoria());
                    return categoriaRepository.save(categoria);
                });
    }

    public boolean eliminarCategoria(Long id){
        return categoriaRepository.findById(id)
                .map(categria -> {
                    categoriaRepository.delete(categria);
                    return true;
                })
                .orElse(false);
    }

}

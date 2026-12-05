package pe.upn.CatalogoWeb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "\"Categorias\"")
public class Categorias {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "\"Categoria\"")
    private String categoria; 
    
    protected Categorias(){        
    }

    public Categorias(String Categoria){
        this.categoria = Categoria;
    }

    public void actualizarDatos(String Categoria){
        this.categoria = Categoria;
    }

    public Long getid(){
        return id;
    }

    public String getCategoriaString(){
        return categoria;
    }

}

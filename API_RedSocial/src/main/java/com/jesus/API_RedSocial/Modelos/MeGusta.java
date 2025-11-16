package com.jesus.API_RedSocial.Modelos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "me_gusta")
public class MeGusta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name ="idUsuario" ,referencedColumnName = "id",nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Usuarios usuarios;


    @ManyToOne
    @JoinColumn(name ="idPost" ,referencedColumnName = "id",nullable = true)
    @JsonIgnoreProperties({"comentarios", "meGusta", "imagenes", "hibernateLazyInitializer", "handler"})
    private Post post;


    public MeGusta() {
    }

    public MeGusta(int id, Usuarios usuarios, Post post) {
        this.id = id;
        this.usuarios = usuarios;
        this.post = post;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuarios getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Usuarios usuarios) {
        this.usuarios = usuarios;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }
}

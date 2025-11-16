package com.jesus.API_RedSocial.Modelos;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "comentarios" )
public class Comentarios {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        private String texto;


        @ManyToOne
        @JoinColumn(name ="idUsuario" ,referencedColumnName = "id",nullable = true)
        @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
        private Usuarios usuarios;

        @ManyToOne
        @JoinColumn(name ="idPost" ,referencedColumnName = "id",nullable = true)
        @JsonIgnoreProperties({"comentarios", "meGusta", "imagenes", "hibernateLazyInitializer", "handler"})
        private Post post;

    public Comentarios() {
    }

    public Comentarios(int id, String texto, Usuarios usuarios, Post post) {
        this.id = id;
        this.texto = texto;
        this.usuarios = usuarios;
        this.post = post;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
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

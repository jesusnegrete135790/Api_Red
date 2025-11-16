package com.jesus.API_RedSocial.Modelos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "imagenes_post")
public class ImagenesPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String url;

    @ManyToOne
    @JoinColumn(name ="idPost" ,referencedColumnName = "id",nullable = true)
    @JsonIgnoreProperties({"comentarios", "meGusta", "imagenes", "hibernateLazyInitializer", "handler"})
    private Post post;

    public ImagenesPost() {
    }

    public ImagenesPost(int id, String url, Post post) {
        this.id = id;
        this.url = url;
        this.post = post;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getPost() {
        return post.getTexto();
    }

    public void setPost(Post post) {
        this.post = post;
    }
}



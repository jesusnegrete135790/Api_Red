package com.jesus.API_RedSocial.Controller;

import com.jesus.API_RedSocial.Modelos.ImagenesPost;
import com.jesus.API_RedSocial.Modelos.Post;
import com.jesus.API_RedSocial.Modelos.PostConImagen;
import com.jesus.API_RedSocial.Repository.ImagenesPostRepository;
import com.jesus.API_RedSocial.Repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.HashMap;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostRepository postRepository;
    @Autowired
    private ImagenesPostRepository imagenesPostRepository;

    // http://localhost:8080/post/obtener
    //
    @GetMapping("/obtener")
    public HashMap<String,Object> obtenerPost(){

        List<Post> post = postRepository.findAll();
        List<ImagenesPost> imagenesPost =imagenesPostRepository.findByPostIn(post);
        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("post",post);

        return respuesta;
    }
    // http://localhost:8080/post/obtener/2
    @GetMapping("/obtener/{id}")
    public HashMap<String,Object>obtenerPostPorId(@PathVariable int id){

        Post post = postRepository.findById(id).orElseThrow();
        List <ImagenesPost>imagenesPost =imagenesPostRepository.findByPost(post);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("post",post);
        respuesta.put("datosPost",imagenesPost);
        return respuesta;
    }


    // http://localhost:8080/post/añadirsimple
    //post solo para subir un post
    @PostMapping("/añadirsimple")
    public HashMap<String,Object>nuevoPostSimple(@RequestBody Post nuevosDatos){

        postRepository.save(nuevosDatos);

        HashMap<String,Object> respuesta = new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje", "Datos guardados exitosamente");
        respuesta.put("post", nuevosDatos);

        return respuesta;
    }

    //http://localhost:8080/post/añadirimagen
    //añadido adicionalmente para subir post con imagen
    @PostMapping("/añadirimagen")
    public HashMap<String,Object>nuevoPost(@RequestBody PostConImagen postConImagen){

        Post nuevosDatos = postConImagen.getPost();
        String url = postConImagen.getUrl();

        postRepository.save(nuevosDatos);

        ImagenesPost imagenesPost = new ImagenesPost();
        imagenesPost.setPost(nuevosDatos);
        imagenesPost.setUrl(url);
        imagenesPostRepository.save(imagenesPost);

        HashMap<String,Object> respuesta = new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje", "Datos guardados exitosamente");
        respuesta.put("post", nuevosDatos);

        return respuesta;
    }

    // http://localhost:8080/post/modificar/1
    @PutMapping("/modificar/{id}")
    public HashMap<String,Object>modificar(@PathVariable int id,@RequestBody Post nuevosDatos ){

        Post post_existente = postRepository.findById(id).orElseThrow();

        post_existente.setTexto(nuevosDatos.getTexto());
        post_existente.setFecha(nuevosDatos.getFecha());

        postRepository.save(post_existente);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos modificados exitosamente");
        respuesta.put("post",post_existente);

        return respuesta;
    }

    //http://localhost:8080/post/borrar/1
    @DeleteMapping("/borrar/{id}")
    public HashMap<String,Object>Eliminar(@PathVariable int id){

        HashMap<String,Object> respuesta = new HashMap<>();
        if(postRepository.existsById(id)){

            postRepository.deleteById(id);

            respuesta.put("Status",200);
            respuesta.put("Mensaje","Registro eliminado correctamente");
        }else{
            respuesta.put("Status",404);
            respuesta.put("Mensaje","Registro no encontrado");
        }
        return respuesta;
    }
}

/*
Ruta que obtenga todos los post junto con su imagen		GEt Post
Ruta que obtenga un post por su id				        GEt Post por id
Ruta que permita crear un post					        Post post
Ruta que permita editar un post					        Put Post

Ruta que permita eliminar un post					    Delete post*/



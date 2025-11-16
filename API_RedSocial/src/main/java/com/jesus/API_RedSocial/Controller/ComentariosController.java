package com.jesus.API_RedSocial.Controller;

import com.jesus.API_RedSocial.Modelos.Comentarios;
import com.jesus.API_RedSocial.Repository.ComentariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/comentarios")
public class ComentariosController {

    @Autowired
    private ComentariosRepository comentariosRepository;

    // http://localhost:8080/comentarios/obtener/1
    @GetMapping("/obtener/{id}")
    public HashMap<String,Object> obtenerComentariosPorId(@PathVariable int id){

        List<Comentarios>listaComentarios = comentariosRepository.findByPostId(id);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("comentarios",listaComentarios);

        return respuesta;
    }

    //http://localhost:8080/comentarios/añadir
    @PostMapping("/añadir")
    public HashMap<String,Object> AñadirComentarios(@RequestBody Comentarios nuevoComentario) {

        comentariosRepository.save(nuevoComentario);

        HashMap<String, Object> respuesta = new HashMap<>();
        respuesta.put("Status", 201);
        respuesta.put("mensaje", "Datos comentario exitosamente");
        respuesta.put("Comentario", nuevoComentario);
        return respuesta;
    }


    //http://localhost:8080/comentarios/modificar/1
    @PutMapping("/modificar/{id}")
    public HashMap<String,Object>ModificarComentarios(@PathVariable int id,@RequestBody Comentarios nuevosDatos ){


        Comentarios comentarios = comentariosRepository.findById(id).orElseThrow();

        comentarios.setTexto(nuevosDatos.getTexto());

        comentariosRepository.save(comentarios);

        HashMap<String,Object> respuesta= new HashMap<>();
        respuesta.put("Status", 201);
        respuesta.put("mensaje","comentarios modificados exitosamente");
        respuesta.put("comentarios", comentarios);
        return respuesta;
    }

    //http://localhost:8080/comentarios/eliminar/1
    @DeleteMapping("/eliminar/{id}")
    public HashMap<String,Object>borrarComentario(@PathVariable int id){

        HashMap<String,Object> respuesta= new HashMap<>();

        if (comentariosRepository.existsById(id)){
            comentariosRepository.deleteById(id);
            respuesta.put("Status", 200);
            respuesta.put("Mensaje","comentario eliminado exitosamente");
        }else {
            respuesta.put("Status", 404);
            respuesta.put("mensaje","comentarios no encontrado");
        }

        return respuesta;
    }


}
/*
Ruta que obtenga los comentarios de un post en especifico	    Get Comentarios
Ruta que permita comentar  un post				                Post Comentario
Ruta que permita editar un comentario realizado en un post	    Put Comentario por id
Ruta que permita eliminar un comentario 			            Delete comentario

* */
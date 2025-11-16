package com.jesus.API_RedSocial.Controller;

import com.jesus.API_RedSocial.Modelos.ImagenesPost;
import com.jesus.API_RedSocial.Repository.ImagenesPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/imagenes")
public class ImagenesPostController {

    @Autowired
    private ImagenesPostRepository imagenesPostRepository;

    //
    // añadidos adicionalmente
    //


    // http://localhost:8080/imagenes/obtener
    @GetMapping("/obtener")
    public HashMap<String,Object> obtenerImagenes(){

        List<ImagenesPost> imagenesPost = imagenesPostRepository.findAll();

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("Me gusta",imagenesPost);

        return respuesta;
    }

    // http://localhost:8080/imagenes/añadir
    @PostMapping("/añadir")
    public HashMap<String,Object> Añadirimagenes(@RequestBody ImagenesPost nuevaImagen) {

        imagenesPostRepository.save(nuevaImagen);

        HashMap<String, Object> respuesta = new HashMap<>();
        respuesta.put("Status", 201);
        respuesta.put("mensaje", "Datos comentario exitosamente");
        respuesta.put("imagenes", nuevaImagen);
        return respuesta;
    }

    //
    // //
    // // //  metodos Put
    // //
    //

    // http://localhost:8080/imagenes/modificar/1
    @PutMapping("/modificar/{id}")
    public HashMap<String,Object>Modificarimagenes(@PathVariable int id,@RequestBody ImagenesPost nuevosDatos ){


        ImagenesPost nuevaImagen = imagenesPostRepository.findById(id).orElseThrow();

        nuevaImagen.setUrl(nuevosDatos.getUrl());

        imagenesPostRepository.save(nuevaImagen);

        HashMap<String,Object> respuesta= new HashMap<>();
        respuesta.put("Status", 201);
        respuesta.put("mensaje","Imagen modificados exitosamente");
        respuesta.put("Imagen url", nuevaImagen);
        return respuesta;
    }

    // http://localhost:8080/imagenes/eliminar/
    @DeleteMapping("/eliminar/{id}")
    public HashMap<String,Object>borrarimagenes(@PathVariable int id){

        HashMap<String,Object> respuesta= new HashMap<>();

        if (imagenesPostRepository.existsById(id)){
            imagenesPostRepository.deleteById(id);
            respuesta.put("Status", 200);
            respuesta.put("Mensaje","imagen eliminada exitosamente");
        }else {
            respuesta.put("Status", 404);
            respuesta.put("mensaje","imagen no encontrado");
        }
        return respuesta;
    }
}

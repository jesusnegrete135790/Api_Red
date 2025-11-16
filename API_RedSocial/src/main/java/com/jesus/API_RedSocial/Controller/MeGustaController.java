package com.jesus.API_RedSocial.Controller;

import com.jesus.API_RedSocial.Modelos.MeGusta;
import com.jesus.API_RedSocial.Repository.MeGustaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/Megusta")
public class MeGustaController {

    @Autowired
    private MeGustaRepository meGustaRepository;

    // http://localhost:8080/Megusta/obtener/1
    @GetMapping("/obtener/{id}")
    public HashMap<String,Object> obtenerMegustaId(@PathVariable int id){

        List<MeGusta>listaMeGusta = meGustaRepository.findByPostId(id);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("Me gusta",listaMeGusta);

        return respuesta;
    }


    // http://localhost:8080/Megusta/añadir
    @PostMapping("/añadir")
    public HashMap<String,Object>nuevosMeGusta(@RequestBody MeGusta nuevosMeGusta){

        meGustaRepository.save(nuevosMeGusta);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos guardados exitosamente");
        respuesta.put("Me Gusta",nuevosMeGusta);

        return respuesta;
    }

        /*

            Ruta que obtenga los me gusta de un post en especifico	Get Me gusta
            Ruta que permita darle me gusta a un post			Post me gusta

        */



    //
    // añadidos adicionalmente
    //

    //http://localhost:8080/Megusta/modificar/1
    @PutMapping("/modificar/{id}")
    public HashMap<String,Object>modificarMegusta(@PathVariable int id,@RequestBody MeGusta nuevosDatos ){

        MeGusta meGustaExistente = meGustaRepository.findById(id).orElseThrow();

        meGustaExistente.setPost(nuevosDatos.getPost());
        meGustaExistente.setUsuarios(nuevosDatos.getUsuarios());


        meGustaRepository.save(meGustaExistente);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos modificados exitosamente");
        respuesta.put("Me gusta",meGustaExistente);

        return respuesta;
    }

    // http://localhost:8080/Megusta/borrar/1
    @DeleteMapping("/borrar/{id}")
    public HashMap<String,Object>EliminarMegusta(@PathVariable int id){

        HashMap<String,Object> respuesta = new HashMap<>();
        if(meGustaRepository.existsById(id)){

            meGustaRepository.deleteById(id);

            respuesta.put("Status",200);
            respuesta.put("Mensaje","Registro eliminado correctamente");
        }else{
            respuesta.put("Status",404);
            respuesta.put("Mensaje","Registro no encontrado");
        }
        return respuesta;
    }

}



package com.jesus.API_RedSocial.Controller;

import com.jesus.API_RedSocial.Modelos.Usuarios;
import com.jesus.API_RedSocial.Repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/usuario")
public class UsuariosController {

    @Autowired
    private UsuariosRepository usuariosRepository;


    // http://localhost:8080/usuario/obtener
    @GetMapping("/obtener")
    public HashMap<String,Object>obtenerUsuarios(){

        List<Usuarios>usuarios = usuariosRepository.findAll();

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("Usuario",usuarios);

        return respuesta;
    }

    // http://localhost:8080/usuario/obtener/1
    @GetMapping("/obtener/{id}")
    public HashMap<String,Object>obtenerUsuariosPorID(@PathVariable int id){

        Usuarios usuario = usuariosRepository.findById(id).orElseThrow();

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos obtenidos exitosamente");
        respuesta.put("Usuario",usuario);

        return respuesta;
    }

    // http://localhost:8080/usuario/añadir
    @PostMapping("/añadir")
    public HashMap<String,Object>nuevoUsuario(@RequestBody Usuarios nuevosDatos){

        usuariosRepository.save(nuevosDatos);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos guardados exitosamente");
        respuesta.put("Usuario",nuevosDatos);

        return respuesta;
    }



        /*
        Ruta que obtenga todos los usuarios      			Get  Usuario
        Ruta que obtenga un usuario por su id 				GEt Usuarios por id
        */


        //
        // añadidos adicionalmente
        //

    // http://localhost:8080/usuario/modificar/1
    @PutMapping("/modificar/{id}")
    public HashMap<String,Object>modificar(@PathVariable int id,@RequestBody Usuarios nuevosDatos ){

        Usuarios usuario_existente = usuariosRepository.findById(id).orElseThrow();

        usuario_existente.setNombre(nuevosDatos.getNombre());
        usuario_existente.setCorreo(nuevosDatos.getCorreo());
        usuario_existente.setPassword(nuevosDatos.getPassword());

        usuariosRepository.save(usuario_existente);

        HashMap<String,Object>respuesta=new HashMap<>();

        respuesta.put("Status", 200);
        respuesta.put("mensaje","Datos modificados exitosamente");
        respuesta.put("Usuario",usuario_existente);

        return respuesta;
    }

    // http://localhost:8080/usuario/borrar/1
    @DeleteMapping("/borrar/{id}")
    public HashMap<String,Object>Eliminar(@PathVariable int id){

        HashMap<String,Object> respuesta = new HashMap<>();
        if(usuariosRepository.existsById(id)){

            usuariosRepository.deleteById(id);

            respuesta.put("Status",200);
            respuesta.put("Mensaje","Registro eliminado correctamente");
        }else{
            respuesta.put("Status",404);
            respuesta.put("Mensaje","Registro no encontrado");
        }
        return respuesta;
    }

}



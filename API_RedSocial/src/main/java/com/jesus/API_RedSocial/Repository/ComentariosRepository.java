package com.jesus.API_RedSocial.Repository;

import com.jesus.API_RedSocial.Modelos.Comentarios;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentariosRepository extends JpaRepository<Comentarios,Integer> {

    List<Comentarios> findByPostId(int id);
}

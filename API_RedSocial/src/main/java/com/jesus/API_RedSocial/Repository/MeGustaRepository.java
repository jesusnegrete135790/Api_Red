package com.jesus.API_RedSocial.Repository;

import com.jesus.API_RedSocial.Modelos.MeGusta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeGustaRepository extends JpaRepository<MeGusta,Integer> {

    List<MeGusta>findByPostId(int id);

}

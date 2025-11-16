package com.jesus.API_RedSocial.Repository;

import com.jesus.API_RedSocial.Modelos.ImagenesPost;
import com.jesus.API_RedSocial.Modelos.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImagenesPostRepository extends JpaRepository<ImagenesPost,Integer> {
    List<ImagenesPost> findByPost(Post post);
    List<ImagenesPost> findByPostIn(List<Post> posts);
}

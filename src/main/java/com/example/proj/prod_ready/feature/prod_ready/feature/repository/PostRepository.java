package com.example.proj.prod_ready.feature.prod_ready.feature.repository;

import com.example.proj.prod_ready.feature.prod_ready.feature.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<PostEntity, Long> {


}

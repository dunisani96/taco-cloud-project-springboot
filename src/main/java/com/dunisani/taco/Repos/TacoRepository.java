package com.dunisani.taco.Repos;

import com.dunisani.taco.models.Ingredient;
import com.dunisani.taco.models.Taco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TacoRepository extends CrudRepository<Taco,Long> {

}

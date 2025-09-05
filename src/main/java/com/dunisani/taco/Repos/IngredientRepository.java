package com.dunisani.taco.Repos;

import com.dunisani.taco.models.Ingredient;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientRepository  extends CrudRepository<Ingredient,String> {

}

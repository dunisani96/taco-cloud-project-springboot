package com.dunisani.taco.configuration;


import com.dunisani.taco.Repos.IngredientRepository;
import com.dunisani.taco.models.Ingredient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.dunisani.taco.models.Ingredient.Type;


import java.util.List;

@Configuration
public class IngredientsConfig {

    @Bean
    public CommandLineRunner dataLoader(IngredientRepository ingredientRepository){

        return  args -> {
            List < Ingredient> ingredientList = List.of(
                    new Ingredient("FLTO", "Flour Tortilla", Type.WRAP),
                    new Ingredient("COTO", "Corn Tortilla", Type.WRAP),
                    new Ingredient("GRBF", "Ground Beef", Type.PROTEIN),
                    new Ingredient("CARN", "Carnitas", Type.PROTEIN),
                    new Ingredient("TMTO", "Diced Tomatoes", Type.VEGGIES),
                    new Ingredient("LETC", "Lettuce", Type.VEGGIES),
                    new Ingredient("CHED", "Cheddar", Type.CHEESE),
                    new Ingredient("JACK", "Monterrey Jack", Type.CHEESE),
                    new Ingredient("SLSA", "Salsa", Type.SAUCE),
                    new Ingredient("SRCR", "Sour Cream", Type.SAUCE)

            );

            ingredientRepository.saveAll(ingredientList);

        };
    }
}

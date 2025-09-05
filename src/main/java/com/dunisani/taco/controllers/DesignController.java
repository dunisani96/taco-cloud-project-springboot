package com.dunisani.taco.controllers;


import com.dunisani.taco.Repos.IngredientRepository;
import com.dunisani.taco.Repos.TacoRepository;
import com.dunisani.taco.models.Ingredient;
import com.dunisani.taco.models.Order;
import com.dunisani.taco.models.Taco;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.dunisani.taco.models.Ingredient.*;

@Controller
@Slf4j
@RequestMapping("/design")
@SessionAttributes("order")
public class DesignController {

    private final IngredientRepository ingredientRepository;
    private final TacoRepository tacoRepository;

    public DesignController(IngredientRepository ingredientRepository, TacoRepository tacoRepository) {
        this.ingredientRepository = ingredientRepository;
        this.tacoRepository = tacoRepository;
    }

    @GetMapping()
    public String showDesignForm(Model model) {

        List<Ingredient> ingredients= new ArrayList<>();
        ingredientRepository.findAll().forEach(ingredients::add);

        Type[] types = Ingredient.Type.values();
        for (Type type : types) {
            model.addAttribute(type.toString().toLowerCase(), filterByType(ingredients, type));
        }

        model.addAttribute("design", new Taco());
        return "design";
    }

    private List<Ingredient> filterByType(List<Ingredient> ingredients, Type type) {
        return ingredients.stream()
                .filter(ingredient -> ingredient.getType() == type)
                .collect(Collectors.toList());
    }
    @ModelAttribute(name="order")
    public Order  order(){
        return new Order();

    }
    @ModelAttribute(name = "taco")
    public Taco taco(){
        return new Taco();
    }
    @PostMapping
    public String processDesign(@Valid Taco design, Errors errors, @ModelAttribute Order order){

        if(errors.hasErrors()){
            return "design";
        }

        Taco saved= tacoRepository.save(design);
        order.addDesign(saved);
        log.info("Processing design: "+ design);
        return "redirect:/orders/current";
    }


}

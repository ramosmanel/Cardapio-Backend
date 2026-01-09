package br.com.cardapio.controller;

import br.com.cardapio.food.Food;
import br.com.cardapio.food.FoodRepository;
import br.com.cardapio.food.FoodRequestDTO;
import br.com.cardapio.food.FoodResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("food")
public class FoodController {

    @Autowired
    private FoodRepository repository;

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping
    public ResponseEntity<FoodResponseDTO> saveFood(@RequestBody FoodRequestDTO data) {

        Food food = new Food(data);
        Food savedFood = repository.save(food);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new FoodResponseDTO(savedFood));
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping
    public List<FoodResponseDTO> getAll(){
        return repository.findAll()
                .stream()
                .map(FoodResponseDTO::new)
                .toList();
    };
}

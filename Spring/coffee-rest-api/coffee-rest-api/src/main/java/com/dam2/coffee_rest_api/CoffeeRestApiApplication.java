package com.dam2.coffee_rest_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootApplication
public class CoffeeRestApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoffeeRestApiApplication.class, args);
	}

}

class Coffee {
    private String id;
    private String nombre;

    public Coffee(){
    }

    public Coffee(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Coffee(String nombre) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

@RestController
@RequestMapping("/coffees")
class CoffeeApiController {
    private List<Coffee> coffees = new ArrayList<>();

    public CoffeeApiController() {
        coffees.addAll(List.of(
                new Coffee("Café Cereza"),
                new Coffee("Café Ganador"),
                new Coffee("Café Lareño"),
                new Coffee("Café Tres Pontas")
        ));
    }

    // Mostrar todos los cafes
    @GetMapping
    Iterable<Coffee> getCoffees() {
        return coffees;
    }

    // Monstrar el café por id
    @GetMapping("/coffees/{id}")
    Optional<Coffee> getCoffeeById(@PathVariable String id){
        for (Coffee c: coffees){
            if (c.getId().equals(id)){
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    // Añadir un café
    @PostMapping
    Coffee postCoffee(@RequestBody Coffee coffee){
        coffees.add(coffee);
        return coffee;
    }

    // Eliminar un café
    @DeleteMapping
    Coffee deleteCoffee(@RequestBody Coffee coffee){
        coffees.remove(coffee);
        return coffee;
    }

    // Eliminar un café por id
    @DeleteMapping("/{id}")
    void deleteCoffee(@PathVariable String id){
        coffees.removeIf(c -> c.getId().equals(id));
    }

    // Modificar un café por id
    @PutMapping("/{id}")
    Coffee putCoffe(@PathVariable String id, @RequestBody Coffee coffee){
        int coffeeIndex = -1;

        for (Coffee c : coffees){
            if (c.getId().equals(id)){
                coffeeIndex = coffees.indexOf(c);
                coffees.set(coffeeIndex, coffee);
            }
        }
        return (coffeeIndex == -1) ? postCoffee(coffee) : coffee;
    }

}
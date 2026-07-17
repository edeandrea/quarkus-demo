package com.ibm.funfact.ai;

import jakarta.enterprise.context.ApplicationScoped;

import com.ibm.fruit.persistence.FruitRepository;
import dev.langchain4j.agent.tool.Tool;

@ApplicationScoped
class FruitTool {

    private final FruitRepository fruitRepository;

    FruitTool(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @Tool("Look up fruit details by name from the database")
    String lookUpFruit(String fruit_name) {
        return fruitRepository.findByName(fruit_name)
                .map(fruit -> "Name: %s, Description: %s".formatted(fruit.getName(), fruit.getDescription()))
                .orElse("No fruit found with name: " + fruit_name);
    }
}

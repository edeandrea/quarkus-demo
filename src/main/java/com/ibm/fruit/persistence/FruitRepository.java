package com.ibm.fruit.persistence;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import com.ibm.fruit.domain.Fruit;

@ApplicationScoped
public class FruitRepository implements PanacheRepository<Fruit> {

    public Optional<Fruit> findByName(String name) {
        return find("name", name).firstResultOptional();
    }
}

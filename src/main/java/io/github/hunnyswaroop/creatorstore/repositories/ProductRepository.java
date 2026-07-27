package io.github.hunnyswaroop.creatorstore.repositories;

import io.github.hunnyswaroop.creatorstore.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> { // for implementing <>product> entity (product.java) & it's unique identifier is of datatype <Long>
    // thats it, we dont have to add any more methods in this interface, the underlying orm is going to do all heavy lifting
}

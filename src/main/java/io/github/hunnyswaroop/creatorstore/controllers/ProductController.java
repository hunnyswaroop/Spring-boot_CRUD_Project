package io.github.hunnyswaroop.creatorstore.controllers;

// As we had operations designed as <read single product>, <read all products>, <update a specific product>, <delete a specific product>
// These are the REST Endpoints which will enable the clients(Frontend, MobileApp, Website, Requestly, Postman or all external systems) to communicate with our this backend app
// Our Controller is responsible for defining this particular backend endpoints and tells which particular function will run for which operation which is requested by client
// This Controller file is handling single responsibility that it maps the endpoints and handing over its task to the service layer classes.

import io.github.hunnyswaroop.creatorstore.entities.Product;
import io.github.hunnyswaroop.creatorstore.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//class level annotations ->

@RestController                            // this annot says to the ide that this class is going to be used as rest api operations
@RequestMapping("/api/products")           // this annot provides a particular path under which all methods implemented below will be available to the clients
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product createProduct(@Valid @RequestBody Product product){  //<@valid> - checks all constraints mentioned in product entity class is validated & <@RequestBody> - As this info is an object and can't be passed in url so we are going to accept it in the requestBody
        return productService.createProduct(product); // after receiving a create product request we pass on the request to service layer by using the productService class object
    }

    @PutMapping("/{id}")
    public  Product updateProduct(@PathVariable Long id,@Valid @RequestBody Product product){
        return productService.updateProduct(id, product);
    }

    @GetMapping
    public List<Product> getProducts(){
        return productService.getProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }
}

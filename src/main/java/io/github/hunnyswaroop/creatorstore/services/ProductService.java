package io.github.hunnyswaroop.creatorstore.services;

import io.github.hunnyswaroop.creatorstore.entities.Product;
import io.github.hunnyswaroop.creatorstore.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

  //in this class we are having all the methods which are present in productController class so that has its service method is also available
  //the methods here will be called by productController class to actually perform the actions <we are following SOLID Principles in making our CRUD application> basically
  //This service layer is responsible for doing all business logic and talking to the DB when necessary and all the methods are invoked by Controller Class

@Service
@RequiredArgsConstructor
public class ProductService {

    //we need to communicate to DB in order to create,update,read & delete a product,So we use productRepository interface by injecting it here (as it has some inbuilt methods)
    private final ProductRepository productRepository;

    public Product createProduct(Product product){

        //the request this service class got i.e. <product object(our entity)> is passed on to the productRepository interface
        //the repository has builtin methods via Hibernate(ORM) which has all the implementations of CREATE,INSERT etc. which is performed in the DB automatically
        //and it creates the product with its provided details here in our DB hassle-freely w/o we writing any SQL commands for it.

        return productRepository.save(product);
    }

    // Client gives the product info along with its id to this updateProduct method(Function)
    public  Product updateProduct(Long id, Product product){

        //first we check if product is present in db or not by passing the id of that product to the appropriate productRepository method, if not throw an exception
        //If Found, fetch the product by id from DB & store that product in the existingProduct object as follows
        Product existingProduct = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id " + id));

        // After successful exec, we copy the values of product object that came from client, to the existingProduct object & update it with new values(in system memory)
        existingProduct.setName(product.getName()); // we are here using these prebuilt getters and setters methods which is on the go provided by Lombok library
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStockQuantity(product.getStockQuantity());

        //then tell the productRepository to update/save the values of current product with all the new details we copied to existingProduct obj onto our DB via Hibernate(ORM)
        return productRepository.save(existingProduct);
    }


    public List<Product> getProducts(){
        return productRepository.findAll(); //it automatically gives all the data in the datatype we are requesting
    }


    public Product getProductById(Long id){

        //There is chance that there may not be any product in the DB with the id the client has provided so we throw exception if not found.
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("product not found with id " + id));
    }


    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}

// THIS IS ENTIRE MVC FLOW
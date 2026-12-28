package com.hcl.spring_demo.controller;



import com.hcl.spring_demo.model.Product;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// CRUD

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products =  new ArrayList<>();

    //Create the data
    @PostMapping
    public Product addProduct(@RequestBody Product product){
        products.add(product);
        return product;
    }

    //r get//method Read all
    @GetMapping
    public List<Product> getAllProducts(){
        return products;
    }

    //read by ID

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id){

        for(Product product : products){
            if(product.getId() == id){
                return product;
            }
        }
        return null;
    }

    //Update
    @PutMapping("/{id}")
    public Product updateProduc(
            @PathVariable int id,
            @RequestBody Product updateProduct

    ){

        for(Product product : products){
            if(product.getId() == id){

                product.setName(updateProduct.getName());
                product.setPrice(updateProduct.getPrice());
                product.setQuantity(updateProduct.getQuantity());
                return product;
            }
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable int id){

        for(Product product : products){

            if(product.getId() == id){
                products.remove(product);
                return "Product deleted successfully";
            }

        }

        return "Product not found";
    }


}
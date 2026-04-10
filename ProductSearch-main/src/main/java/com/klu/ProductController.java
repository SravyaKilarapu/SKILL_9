package com.klu;

import java.util.List;
import java.util.Optional;

import com.klu.exception.ProductNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepo repo;

    // FIND BY CATEGORY
    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category){
        return repo.findByCategory(category);
    }

    // AND
    @GetMapping("/category/{category}/price/{price}")
    public List<Product> byCategoryAndPrice(@PathVariable String category,
                                            @PathVariable double price){
        return repo.findByCategoryAndPriceGreaterThan(category, price);
    }

    // OR
    @GetMapping("/or")
    public List<Product> byCategoryOrName(@RequestParam String category,
                                          @RequestParam String name){
        return repo.findByCategoryOrName(category, name);
    }

    // BETWEEN
    @GetMapping("/filter")
    public List<Product> between(@RequestParam double min,
                                 @RequestParam double max){
        return repo.findByPriceBetween(min, max);
    }

    // LIKE
    @GetMapping("/search")
    public List<Product> like(@RequestParam String keyword){
        return repo.findByNameLike("%"+keyword+"%");
    }

    // GREATER THAN
    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price){
        return repo.findByPriceGreaterThan(price);
    }

    // COUNT
    @GetMapping("/count/{category}")
    public long count(@PathVariable String category){
        return repo.countByCategory(category);
    }

    // EXISTS
    @GetMapping("/exists/{name}")
    public boolean exists(@PathVariable String name){
        return repo.existsByName(name);
    }

    // DELETE BY NAME
    @DeleteMapping("/delete/{name}")
    public String delete(@PathVariable String name){
        repo.deleteByName(name);
        return "Deleted Successfully";
    }

    // SORT JPQL
    @GetMapping("/sorted")
    public List<Product> sorted(){
        return repo.sortByPrice();
    }
    
  //Add the following code to the existing program.

    @GetMapping("/name/{name}")
    public Product byName(@PathVariable String name){

        Optional<Product> product = repo.findByName(name);

        if(product.isPresent())
            return product.get();
        else
            throw new ProductNotFoundException("Product with name '" + name + "' not found");
    }

}

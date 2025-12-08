package com.ngantcb.esb.controller;

import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.ngantcb.esb.service.ElasticSearchService;
import com.ngantcb.esb.service.ProductService;
import com.ngantcb.esb.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;
    @Autowired
    private ElasticSearchService eService;

    // Get all products
    @GetMapping
    public Iterable<Product> getAll() {
        return service.getAll();
    }

    @GetMapping("/matchAll")
    public SearchResponse<Map> matchAll() throws IOException {
        return eService.matchAllService();
    }

    @GetMapping("/matchAllProducts")
    public List<Product> matchAllProducts() throws IOException {
        SearchResponse<Product> searchResponse = eService.matchAllProductsService();
        List<Hit<Product>> hits = searchResponse.hits().hits();
        List<Product> products = new ArrayList<>();
        for(Hit<Product> hit: hits) {
            products.add(hit.source());
        }
        return products;
    }
    @GetMapping("/matchProducts/{fieldValue}")
    public List<Product> matchProductsWithName(@PathVariable String fieldValue) throws IOException {
        SearchResponse<Product> searchResponse = eService.matchProductsWithNameService(fieldValue);
        List<Hit<Product>> hits = searchResponse.hits().hits();
        List<Product> products = new ArrayList<>();
        for(Hit<Product> hit: hits) {
            products.add(hit.source());
        }
        return products;
    }

    @GetMapping("/autoSuggest/{fieldValue}")
    public List<Product> matchProductsWithNameSuggestion(@PathVariable String fieldValue) throws IOException {
        SearchResponse<Product> searchResponse = eService.matchProductsWithNameSuggestionService(fieldValue);
        List<Hit<Product>> hits = searchResponse.hits().hits();
        List<Product> products = new ArrayList<>();
        for(Hit<Product> hit: hits) {
            products.add(hit.source());
        }
        return products;
    }

    @GetMapping("/boolQuery/{productName}/{qty}")
    public List<Product> boolQuery(@PathVariable String productName,@PathVariable Integer qty) throws IOException {
        SearchResponse<Product> searchResponse = eService.boolQueryService(productName,qty);
        List<Hit<Product>> hits = searchResponse.hits().hits();
        List<Product> products = new ArrayList<>();
        for(Hit<Product> hit: hits) {
            products.add(hit.source());
        }
        return products;
    }
    // Get product by id
//    @GetMapping("/{id}")
//    public Product getById(@PathVariable String id) {
//        return service.getById(id)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//    }

    // Create product
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.insert(product);
    }

    // Update product
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.update(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

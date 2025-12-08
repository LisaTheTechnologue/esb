package com.ngantcb.esb.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.ngantcb.esb.entity.Product;
import com.ngantcb.esb.utils.ElasticSearchUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;
import java.util.function.Supplier;

@Service
public class ElasticSearchService {

    @Autowired
    private ElasticsearchClient client;

    public SearchResponse<Map> matchAllService() throws IOException {
        Supplier<Query> supplier = ElasticSearchUtil.supplier();
        SearchResponse<Map> response = client.search(s -> s.query(supplier.get()), Map.class);
        System.out.println("elastic search query is" + supplier.get().toString() );
        return response;
    }

    public SearchResponse<Product> matchAllProductsService() throws IOException {
        Supplier<Query> supplier = ElasticSearchUtil.supplier();
        SearchResponse<Product> response = client.search(s -> s.index("products").query(supplier.get()), Product.class);
        System.out.println("elastic search query is" + supplier.get().toString() );
        return response;
    }

    public SearchResponse<Product> matchProductsWithNameService(String fieldValue) throws IOException {
        Supplier<Query> supplierWithNameField = ElasticSearchUtil.supplierWithNameField(fieldValue);
        SearchResponse<Product> response = client.search(s -> s.index("products").query(supplierWithNameField.get()), Product.class);
        System.out.println("elastic search query is" + supplierWithNameField.get().toString() );
        return response;
    }

    public SearchResponse<Product> matchProductsWithNameSuggestionService(String partialProductName) throws IOException {
        Supplier<Query> supplierWithNameSuggestionField = ElasticSearchUtil.supplierWithNameSuggestionField(partialProductName);
        SearchResponse<Product> response = client.search(s -> s.index("products").query(supplierWithNameSuggestionField.get()), Product.class);
        System.out.println("elastic search query is" + supplierWithNameSuggestionField.get().toString() );
        return response;
    }

    public SearchResponse<Product> boolQueryService(String productName, Integer qty) throws IOException {
        Supplier<Query> supplierQueryForBoolQueryField = ElasticSearchUtil.supplierQueryForBoolQuery(productName,qty);
        SearchResponse<Product> response = client.search(s -> s.index("products").query(supplierQueryForBoolQueryField.get()), Product.class);
        System.out.println("elastic search query is" + supplierQueryForBoolQueryField.get().toString() );
        return response;
    }
}

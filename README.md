## Install Elastic and Kibana
Open cmd where docker-compose file is.
```docker
docker compose up
```
This file:
- Pull and run the ElasticSearch 8.15.0
- Pull and run the Kibana 8.15.0
- Set the security to false. Not ask for token or password

After working, run this command to safely shut down containers
```docker
docker compose down
```
Images not delete yet.

### Error
- ElasticSearch Version should not be too old or too new
- Spring Boot should be compatible
- Make sure to set no security username/password and no SSL cert

## Test
- Use browser to check if index is create: http://localhost:9200/products
- Use POSTMAN to send other request: http://localhost:8081/products
- POST: add the product in Body (json)
```
{
    "id":1,
    "name":"car",
    "desc":"new brand car",
    "quantity":1,
    "price":80000.00
}
```

## Elastic
### MatchAll
- Create the `Supplier<Query>` for MatchAll Query
- Using Supplier<Query> is useful for:
    - Lazy evaluation: The Query is built only when needed.
    - Reusability: The supplier can be stored and reused in multiple calls.
    - Functional style: Fits nicely with other lambdas and builder patterns.

- Add `@JsonIgnoreProperties` to Product entity: only show Product properties (info we need)

### Match Fields
Match words in certain field(s)
`matchQuery.field("name").query(fieldValue).build()`

### Match Fields With Suggestion
Add analyzer
`matchQuery.field("name").query(partialProductName).analyzer("standard").build()`

### Bool Query
`boolQuery.filter(termQuery(productName)).must(matchQuery(qty)).build();`
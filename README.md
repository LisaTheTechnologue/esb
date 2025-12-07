## Install Elastic and Kibana
Open cmd where docker-compose file is.
```docker
docker compose up
```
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
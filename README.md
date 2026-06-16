# JBoss EAP 8.2 Example App for Resteasy gzip encoded bodies
## Build and deploy
```
mvn wildfly:deploy
```

## Get current Person
```
curl -v localhost:8080/rest-gzip/api/v1/person
```

## Update Person without gzip
```
echo '{"name":"Franz"}' | curl -X PUT -v -i --data-binary @- -H "Content-Type: application/json" localhost:8080/rest-gzip/api/v1/person
```

## Update Person with gzip encoded body
```
echo '{"name":"Hubert"}' | gzip | curl -X PUT -v -i --data-binary @- -H "Content-Encoding: gzip" -H "Content-Type: application/json" localhost:8080/rest-gzip/api/v1/person
```

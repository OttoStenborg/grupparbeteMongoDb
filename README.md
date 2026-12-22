# grupparbeteMongoDb
# we can write here
Java version: 25
Spring Boot version: the latest stable 4.x version
Ordinary database name: lab3_group5_db
Test database name: lab3_group5_test

# otto todo
i will make a todos collection
my validation is 
{
  $jsonSchema: {
    required: [
      'title'
    ],
    properties: {
      text: {
        bsonType: 'string'
      }
    }
  }
}
title is a must for a todo. rest is optinal. 

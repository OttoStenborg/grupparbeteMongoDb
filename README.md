# Group database project (Spring Data MongoDB)

## Application
A Java application built with Spring Boot 4 and Spring Data MongoDB. 
Each group member owns one collection, with its own document class, 
repository, and repository tests. All members share the same application
code.

## Shared decisions
- Java version: 25
- Spring Boot version: 4.2.0
- Ordinary database name: `lab3_group_db`
- Test database name: `lab3_group_test`

Every student uses these exact names. Cluster addresses and login credentials are individual.

## Collections

### Part 1
- Student name: Yaping Li
- Collection name: `recipe_data`
- Java class name: `Recipe`
- Fields and types:
    - `title`: String (required)
    - `minutes`: Integer
    - `servings`: Integer
- Required field: `title`
- Validation rule (JSON):
```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": ["title"],
    "properties": {
      "title": { "bsonType": "string" },
      "minutes": { "bsonType": "int" },
      "servings": { "bsonType": "int" }
    }
  }
}
```

### Part 2
- Student name: Otto Stenborg
- Collection name: notes
- Java class name: Note
- Fields and types:
  - : `title` : String(required)
  - : `completed` : Boolean
- Required field: `title`
- Validation rule (JSON):
```json
{
  "$jsonSchema": {
    "required": [
      "title"
    ],
    "properties": {
      "title": {
        "bsonType": "string",
        "minLength": 1
      },
      "text": {
        "bsonType": "string"
      },
      "completed": {
        "bsonType": "bool"
      }
    }
  }
}
```

### Part 3
- Student name: Pial
- Collection name: `animal`
- Java class name: `Animal`
- Fields and types:
  - `name`: String (required)
  - `species`: String
  - `age`: Integer
- Required field: `name`
- Validation rule (JSON):
```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": ["name"],
    "properties": {
      "name": { "bsonType": "string" },
      "species": { "bsonType": "string" },
      "age": { "bsonType": "int" }
    }
  }
}
```

## Database setup
Every student creates all three collections in both `lab3_group_db` 
and `lab3_group_test`, with the same validation rule in each. 
Validation Action: Error. Validation Level: Strict. Documents may
differ between students.

## Environment variables
Set these in the run configurations in IntelliJ. Do not commit real values.

| Variable | Used by | Value |
|---|---|---|
| `MONGODB_URI` | `Main` (running the app) | Your Atlas connection string for `lab3_group_db` |
| `MONGODB_TEST_URI` | Tests | Your Atlas connection string for `lab3_group_test` |

Tests set `app.run.enabled=false`, so the startup code in `Main` does not run during tests.



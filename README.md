# ElasticSearch-Learn

A Spring Boot application demonstrating integration with Elasticsearch for document indexing and search operations.

## Project Overview

This project provides a RESTful API for managing person documents in Elasticsearch. It showcases Spring Data Elasticsearch integration with a simple CRUD implementation.

## Why Elasticsearch?

- **Full-Text Search**: Powerful text search capabilities with relevance scoring, fuzzy matching, and advanced query DSL
- **Near Real-Time Search**: Documents are searchable within seconds of indexing
- **Scalability**: Horizontally scalable with distributed architecture supporting petabytes of data
- **High Performance**: Optimized for fast search and analytics on large datasets
- **Schema-Free**: Dynamic mapping allows flexible document structures without predefined schemas
- **Analytics & Aggregations**: Built-in support for complex aggregations, metrics, and data analysis
- **RESTful API**: Simple HTTP-based API for easy integration
- **Multi-Tenancy**: Support for multiple indices with different configurations
- **Geospatial Search**: Native support for location-based queries
- **Logging & Monitoring**: Widely used in ELK stack (Elasticsearch, Logstash, Kibana) for log analysis

## Elasticsearch vs MongoDB

| Feature | Elasticsearch | MongoDB |
|---------|--------------|---------|
| **Primary Use Case** | Search engine and analytics | General-purpose database |
| **Search Capabilities** | Advanced full-text search with relevance scoring | Basic text search with limited relevance |
| **Query Language** | Query DSL (JSON-based) | MQL (MongoDB Query Language) |
| **Data Model** | Document-oriented (JSON) | Document-oriented (BSON) |
| **Indexing** | Inverted index for fast text search | B-tree indexes for general queries |
| **ACID Transactions** | Limited (single document) | Full ACID support (multi-document) |
| **Aggregations** | Powerful analytics aggregations | Aggregation pipeline framework |
| **Real-Time Updates** | Near real-time (1s default refresh) | Immediate consistency |
| **Write Performance** | Optimized for bulk writes | Optimized for transactional writes |
| **Read Performance** | Extremely fast for search queries | Fast for indexed queries |
| **Data Relationships** | Denormalized (nested documents) | Supports references and embedded docs |
| **Schema** | Dynamic mapping (schema-free) | Flexible schema with validation |
| **Best For** | Search, logs, analytics, metrics | CRUD operations, transactional data |
| **Scalability** | Horizontal (sharding) | Horizontal (sharding) and vertical |
| **Use Cases** | E-commerce search, log analysis, monitoring | Web apps, mobile backends, IoT |

### When to Choose Elasticsearch

- Need advanced full-text search with relevance scoring
- Building search features for e-commerce or content platforms
- Log aggregation and analysis (ELK stack)
- Real-time analytics and metrics
- Autocomplete and suggestion features
- Geospatial search requirements

### When to Choose MongoDB

- Primary database for transactional applications
- Need strong ACID guarantees
- Complex data relationships and joins
- Real-time data consistency is critical
- General-purpose CRUD operations
- Mobile and web application backends

## Technology Stack

- **Java**: 17
- **Spring Boot**: 4.0.5
- **Spring Data Elasticsearch**: Included via spring-boot-starter-data-elasticsearch
- **Maven**: Build and dependency management
- **Elasticsearch**: 9.6.0+ (based on index version)

## Project Structure

```
src/main/java/com/learn/elasticsearch/
├── ElasticSearchLearnApplication.java    # Main application entry point
├── config/
│   └── RegisterConfig.java               # Elasticsearch configuration
├── controller/
│   ├── IndexController.java              # Index management endpoints
│   └── PersonController.java             # Person CRUD endpoints
├── dto/
│   └── PersonDTO.java                    # Data Transfer Object
├── mapper/
│   └── PersonMapper.java                 # DTO to Document mapper
├── model/
│   └── PersonDocument.java               # Elasticsearch document model
├── repository/
│   └── PersonRepository.java             # Spring Data repository
└── service/
    ├── IndexService.java                 # Index management service
    └── PersonService.java                # Person business logic
```

## Configuration

### Application Configuration

Edit `src/main/resources/application.yaml`:

```yaml
spring:
  application:
    name: ElasticSearch-Learn

register:
  elasticsearch:
    user: elastic
    password: your_password_here
```

**Note**: Update the Elasticsearch credentials before running the application.

## Prerequisites

1. **Java 17** or higher installed
2. **Maven** installed
3. **Elasticsearch** running locally or remotely
   - Default connection: `http://localhost:9200`
   - Ensure Elasticsearch is accessible with the configured credentials

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Rajkumar-Sony/ElasticSearch-Learn
cd ElasticSearch-Learn
```

### 2. Configure Elasticsearch Credentials

Update the `application.yaml` file with your Elasticsearch credentials.

### 3. Build the Project

```bash
./mvnw clean install
```

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Create Index

Creates Elasticsearch indices for the application.

```http
GET http://localhost:8080/api/index
```

### Save Person Document

Creates or updates a person document in Elasticsearch.

```http
POST http://localhost:8080/api/person
Content-Type: application/json

{
  "id": "1",
  "name": "John Doe"
}
```

## Elasticsearch Operations

### View All Indices

```bash
GET _cat/indices
```

**Sample Output:**
```
yellow open person nC5L6f8UQ_-PZ7cloRLQPA 1 1 1 0 5.5kb 5.5kb 5.5kb
```

### Search Person Documents

```bash
GET person/_search
```

**Sample Response:**
```json
{
  "took": 0,
  "timed_out": false,
  "_shards": {
    "total": 1,
    "successful": 1,
    "skipped": 0,
    "failed": 0
  },
  "hits": {
    "total": {
      "value": 1,
      "relation": "eq"
    },
    "max_score": 1,
    "hits": [
      {
        "_index": "person",
        "_id": "1",
        "_score": 1,
        "_source": {
          "_class": "com.learn.elasticsearch.model.PersonDocument",
          "id": "1",
          "name": "John Doe"
        }
      }
    ]
  }
}
```

### View Index Settings

```bash
GET person/_settings
```

**Sample Response:**
```json
{
  "person": {
    "settings": {
      "index": {
        "routing": {
          "allocation": {
            "include": {
              "_tier_preference": "data_content"
            }
          }
        },
        "refresh_interval": "1s",
        "number_of_shards": "1",
        "provided_name": "person",
        "number_of_replicas": "1"
      }
    }
  }
}
```

### Delete Index

```bash
DELETE person
```

**Response:**
```json
{
  "acknowledged": true
}
```

## Document Model

### PersonDocument

```java
@Document(indexName = "person")
public class PersonDocument {
    private String id;
    private String name;
    // getters and setters
}
```

## Development

### Running Tests

```bash
./mvnw test
```

### Building for Production

```bash
./mvnw clean package
java -jar target/ElasticSearch-Learn-0.0.1-SNAPSHOT.jar
```

## Common Issues

### Yellow Index Status

The `person` index shows a yellow status because it's configured with 1 replica but running on a single-node cluster. This is normal for development environments. To resolve:

1. **Option 1**: Set replicas to 0 for single-node setup
2. **Option 2**: Add more Elasticsearch nodes to the cluster

### Connection Refused

If you encounter connection errors:
- Verify Elasticsearch is running: `curl http://localhost:9200`
- Check credentials in `application.yaml`
- Ensure firewall allows connections to Elasticsearch

## Future Enhancements

- [ ] Add search endpoints with query parameters
- [ ] Implement pagination for search results
- [ ] Add update and delete operations
- [ ] Implement full-text search capabilities
- [ ] Add aggregation queries
- [ ] Implement bulk operations
- [ ] Add API documentation with Swagger/OpenAPI

## License

This project is for learning purposes.

## Contributing

Feel free to submit issues and enhancement requests.

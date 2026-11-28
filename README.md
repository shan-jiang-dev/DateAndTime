 # DateAndTime

A Spring Boot REST API project that demonstrates how to work with different Java date and time types and persist them to a MySQL database using Spring Data JPA.

## Overview

This project explores the differences between the legacy Java `Date` class and the modern Java Date and Time API (`java.time`).

It demonstrates how different date and time types are handled when receiving JSON requests, converting data into Java objects, and saving entities to a relational database.

## Technologies

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Date and Time Types

The `DateAndTime` entity includes the following date and time types:

| Java Type | Description |
|---|---|
| `Date` | Legacy date and time class |
| `LocalDate` | Date without time or time zone |
| `LocalDateTime` | Date and time without a time zone |
| `LocalTime` | Time without a date or time zone |
| `OffsetDateTime` | Date and time with a UTC offset |
| `ZonedDateTime` | Date and time with time zone information |

This project also demonstrates how time zone conversions can affect the values stored in the database.

## API Endpoint

### Create Date and Time

**Endpoint:** `POST /x/createdateandtime`

**Request URL:**

```text
http://localhost:8080/x/createdateandtime
```

**Request Body:**

```json
{
  "localDate": "1988-11-22"
}
```

The request body is converted into a `DateAndTime` entity using `@RequestBody`.

The entity is then saved to the database through Spring Data JPA.

**Response:**

```text
HTTP 200 OK
```

The endpoint returns an empty response body.


## Testing the API

You can use Postman to test the endpoint.

1. Select `POST` as the HTTP method.
2. Enter the request URL.
3. Select **Body → raw → JSON**.
4. Send a JSON request containing the date and time fields you want to test.

## Learning Objectives

- Understand the differences between legacy and modern Java date and time types.
- Learn how Spring MVC converts JSON into Java objects.
- Practice building REST APIs with Spring Boot.
- Use Spring Data JPA to persist entities.
- Explore date, time, and time zone behavior in MySQL.

## License

This project is licensed under the MIT License.


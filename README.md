# traffic-light-demo

A Spring Boot–based REST application that simulates and manages traffic lights at an intersection.

## Features

- Manage traffic light states (`RED`, `YELLOW`, `GREEN`) for multiple directions
- Prevent conflicting directions from being `GREEN` simultaneously
- Pause and resume traffic light operations
- Retrieve current traffic state
- Maintain and expose state change history
- Centralized exception handling
- RESTful APIs with proper HTTP responses

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Maven


## Prerequisites

Ensure the following are installed on your system:

```bash
java -version   # Java 17 or higher
mvn -version    # Maven 3.8+

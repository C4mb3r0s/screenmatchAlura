# ScreenMatch

Full-stack TV series catalog application that fetches series and episode data from the OMDB API, persists it to a PostgreSQL database, and serves it through a REST API designed to power a local HTML/JS frontend.

---

## Technologies

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Web | — |
| Spring Data JPA | — |
| PostgreSQL | — |
| Jackson Databind | — |
| Java HttpClient (built-in) | — |

---

## Project Structure

```
src/main/
├── java/com/aluracursos/screenmatch/
│   ├── ScreenmatchApplication.java
│   ├── principal/
│   │   └── Principal.java
│   ├── model/
│   │   ├── Serie.java
│   │   ├── Episodio.java
│   │   ├── Categoria.java
│   │   ├── DatosSerie.java
│   │   ├── DatosTemporadas.java
│   │   └── DatosEpisodio.java
│   ├── repository/
│   │   └── SerieRepository.java
│   ├── service/
│   │   ├── SerieService.java
│   │   ├── ConsumoAPI.java
│   │   ├── ConvierteDatos.java
│   │   └── IConvierteDatos.java
│   ├── controller/
│   │   └── SerieController.java
│   ├── dto/
│   │   ├── SerieDTO.java
│   │   └── EpisodioDTO.java
│   └── config/
│       └── CorsConfiguration.java
└── resources/
    └── application.properties
```

---

## REST Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/series` | All series |
| GET | `/series/top5` | Top 5 by rating |
| GET | `/series/lanzamientos` | Most recent releases |
| GET | `/series/{id}` | Series by ID |
| GET | `/series/{id}/temporadas/todas` | All seasons of a series |
| GET | `/series/{id}/temporadas/{num}` | Episodes of a specific season |
| GET | `/series/categoria/{genero}` | Series by genre |
| GET | `/series/{id}/temporadas/Top` | Top 5 episodes of a series |

---

## Getting Started

### Prerequisites

- Java 17
- PostgreSQL running locally
- Maven
- OMDB API key — get one at [omdbapi.com](https://www.omdbapi.com/apikey.aspx)

### Environment Variables

```bash
export DB_HOST=localhost
export DB_USER=your_user
export DB_PSSWD=your_password
export OMDB_API_KEY=your_omdb_key
```

### Run

```bash
./mvnw spring-boot:run
```

---

## Author

**C4mb3r0s** — [github.com/C4mb3r0s](https://github.com/C4mb3r0s)

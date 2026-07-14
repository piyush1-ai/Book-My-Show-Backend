# BookMyShow Clone — Backend

A Spring Boot REST API for a movie ticket booking system, inspired by BookMyShow. Built as a placement-prep project focused on backend fundamentals: JPA relationships, transactional writes, and clean REST API design.

## Tech Stack
- Java, Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Lombok
- Maven

No Spring Security — authentication is handled with basic register/login endpoints; not intended for production use as-is.

## Entity Relationships
- `City` → has many `Theater`
- `Theater` → has many `Screen`
- `Screen` → has many `Seat`, has many `Show`
- `Movie` → has many `Show`
- `Show` → belongs to `Movie` and `Screen`, has many `Booking`
- `Booking` → belongs to `User` and `Show`, many-to-many with `Seat` (via `booking_seats` join table)
- `User` → has many `Booking`

## Design Decisions Worth Noting
- **FK-safe deletes**: deleting a `City`, `Theater`, `Screen`, `Movie`, or `Show` checks for dependent records first and throws a clear error instead of letting the database raise a raw constraint violation.
- **`@Transactional`** on all write operations (create/update/delete) across the service layer.
- Services depend directly on repositories where needed to avoid circular dependencies between service classes (e.g. `ShowService` and `BookingService` both touch bookings/shows, so repository injection was used instead of cross-service calls in a couple of spots).

## API Endpoints

### Users
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users/register` | Register a new user |
| POST | `/api/users/login` | Login |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by id |
| PUT | `/api/users/{id}` | Update user (name, email, phone, optionally password) |
| DELETE | `/api/users/{id}` | Delete user |

### Cities
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/cities` | Add a city |
| GET | `/api/cities` | Get all cities |
| GET | `/api/cities/{id}` | Get city by id |
| PUT | `/api/cities/{id}` | Update city |
| DELETE | `/api/cities/{id}` | Delete city (blocked if it has theaters) |

### Theaters
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/theaters` | Add a theater |
| GET | `/api/theaters` | Get all theaters |
| GET | `/api/theaters/{id}` | Get theater by id |
| GET | `/api/theaters/city/{cityId}` | Get theaters by city |
| PUT | `/api/theaters/{id}` | Update theater |
| DELETE | `/api/theaters/{id}` | Delete theater (blocked if it has screens) |

### Screens
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/screens` | Add a screen |
| GET | `/api/screens` | Get all screens |
| GET | `/api/screens/{id}` | Get screen by id |
| GET | `/api/screens/theater/{theaterId}` | Get screens by theater |
| PUT | `/api/screens/{id}` | Update screen |
| DELETE | `/api/screens/{id}` | Delete screen (blocked if it has shows) |

### Seats
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/seats` | Add a seat |
| GET | `/api/seats/screen/{screenId}` | Get seats by screen |
| GET | `/api/seats/{id}` | Get seat by id |
| PUT | `/api/seats/{id}` | Update seat |
| DELETE | `/api/seats/{id}` | Delete seat (blocked if it has confirmed bookings) |

### Movies
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/movies` | Add a movie |
| GET | `/api/movies` | Get all movies |
| GET | `/api/movies/{id}` | Get movie by id |
| GET | `/api/movies/search?title=` | Search movies by title |
| GET | `/api/movies/genre/{genre}` | Get movies by genre |
| GET | `/api/movies/language/{language}` | Get movies by language |
| PUT | `/api/movies/{id}` | Update movie |
| DELETE | `/api/movies/{id}` | Delete movie (blocked if it has shows) |

### Shows
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/shows` | Add a show |
| GET | `/api/shows` | Get all shows |
| GET | `/api/shows/{id}` | Get show by id |
| GET | `/api/shows/movie/{movieId}` | Get shows by movie |
| GET | `/api/shows/movie/{movieId}/date?date=` | Get shows by movie and date |
| GET | `/api/shows/screen/{screenId}` | Get shows by screen |
| PUT | `/api/shows/{id}` | Update show |
| DELETE | `/api/shows/{id}` | Delete show (blocked if it has bookings) |

### Bookings
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/bookings` | Create a booking |
| GET | `/api/bookings/{id}` | Get booking by id |
| GET | `/api/bookings/user/{userId}` | Get bookings by user |
| GET | `/api/bookings/seats/{showId}` | Get available seats for a show |
| PUT | `/api/bookings/{id}` | Update a booking |
| PUT | `/api/bookings/{id}/cancel` | Cancel a booking |

## Running Locally
1. Create a MySQL database (schema auto-creates on first run via `createDatabaseIfNotExist=true`)
2. Set environment variables for your DB credentials:
   ```
   DB_USERNAME=root
   DB_PASSWORD=your_password
   ```
3. Run:
   ```
   mvn spring-boot:run
   ```
4. API available at `http://localhost:8080`

## Known Limitations
- No authentication/authorization (Spring Security intentionally out of scope for this project)
- Passwords stored in plain text — not production-safe
- No pagination on list endpoints

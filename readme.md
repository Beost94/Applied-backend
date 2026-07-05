## Prosjektoversikt

Dette er et fullstackprosjekt bygget med React, Spring Boot og PostgreSQL.

Applikasjonen lar brukeren importere stillingsannonser fra URLer, hente ut strukturert informasjon fra annonseteksten ved hjelp av en LLM, og lagre resultatet i en PostgreSQL-database.

## Tech stack

### Frontend

- React
- Vite
- JavaScript
- Docker-ready frontend-oppsett

### Backend

- Java
- Spring Boot
- Spring Web
- Spring Security
- JWT-autentisering
- PostgreSQL
- Flyway migrations
- Spring JDBC
- Spring Boot Actuator
- Docker / Docker Compose
- OpenAI API-integrasjon
- Jsoup for HTML-scraping

## Backend-funksjonalitet

Backend er et Spring Boot REST API som håndterer autentisering, import av stillingsannonser, strukturering av data og lagring.

Noen av funksjonalitetene:

- JWT-basert innlogging og beskyttede API-endepunkter
- Passordhashing med Spring Security
- Import av stillingsannonser fra eksterne URL-er
- Scraping av annonseinnhold med Jsoup
- Rensing og validering av tekst før prosessering
- Bruk av LLM for å hente ut strukturert informasjon fra stillingsannonser
- Lagring av stillingsdata i PostgreSQL
- Henting av aktive og inaktive stillingsannonser
- Deaktivering av lagrede stillingsannonser
- Sjekk for duplikate URL-er
- Input-validering på requests
- Sentralisert feilhåndtering
- Rate limiting på utvalgte endepunkter
- CORS-konfigurasjon for frontend/backend-kommunikasjon
- Health check-endepunkt med Spring Boot Actuator
- Miljøbasert konfigurasjon for secrets og deployment-verdier

## Database

Prosjektet bruker PostgreSQL med Flyway migrations for å håndtere databaseskjema og versjonering.

Databasen lagrer blant annet:

- Stillingsannonser
- Kontaktpersoner
- E-postadresser
- Telefonnummer
- Ferdigheter
- Kvalifikasjonskrav
- Nøkkeltemaer
- Brukere
- Refresh token-tabell klargjort for videre auth-utvidelse

Ved lokal kjøring med Docker Compose persisteres databasedata gjennom Docker volumes.

## Lokal kjøring med Docker

Prosjektet er satt opp for lokal kjøring med Docker Compose.

Docker Compose starter:

1. PostgreSQL-database
2. Spring Boot-backend
3. React-frontend

Backend venter på at databasen er klar før den starter, og frontend venter på at backend svarer på health check før den starter.

Konfigurasjon håndteres med miljøvariabler, blant annet databasekobling, JWT-secret, OpenAI API-nøkkel, CORS origins og frontendens API base URL.
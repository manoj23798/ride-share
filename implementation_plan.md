# implementation_plan.md - Ride Share App Development

This document outlines the step-by-step implementation guide for building the Quick Ride clone.
**Current Status:** Phase 1 (Infrastructure) initiated.

## User Requirement
- **Goal:** Build a Web & Mobile Ride Sharing App (like Quick Ride).
- **Learning Mode:** User wants to write/copy-paste the code themselves to understand the flow.
- **Role:** I (Antigravity) will act as the Lead Architect, providing the design, code snippets, and detailed explanations.

## Architecture: Microservices
We are building a distributed system. Instead of one big app, we have small, specific apps talking to each other.

### 1. The Foundation (Infrastructure) - **Partially Complete**
These services do not handle business logic (rides/users) but help the system run.
-   **Discovery Service (Eureka):** The "Phonebook". Every service registers here so others can find it.
    -   *Action:* User to verify `backend/discovery-service`.
-   **API Gateway:** The "Receptionist". It takes requests from the Web/Mobile app and routes them to the correct service.
    -   *Action:* User to verify `backend/api-gateway`.

### 2. Identity & Security (The Next Step)
-   **Service Name:** `identity-service`
-   **Tech:** Spring Security, JWT (JSON Web Tokens).
-   **Purpose:**
    -   Register Users (Riders/Drivers).
    -   Login & Generate Tokens.
    -   Validate Tokens for other services.

### 3. User Service
-   **Service Name:** `user-service`
-   **Purpose:**
    -   Manage User Profiles.
    -   KYC Verification.
    -   Driver License details.

### 4. Ride Service
-   **Service Name:** `ride-service`
-   **Purpose:**
    -   Drivers publish ride details (Source, Dest, Time, Cost).
    -   Riders search for rides.

### 5. Booking Service
-   **Service Name:** `booking-service`
-   **Purpose:**
    -   Handle booking requests.
    -   Manage seats availability.

## Detailed Plan for Next Session (Identity Service)

We will build the `identity-service` together.

**Step 1: Project Initialization**
- Create `backend/identity-service`.
- Add dependencies: Web, JPA (Database), MySQL Driver, Spring Security.

**Step 2: Database Configuration**
- Configure `application.yml` to connect to MySQL.

**Step 3: User Entity**
- Create the Java class representing the User table.

**Step 4: Security Config**
- Write the Security Filter Chain to handle passwords and encryption.

**Step 5: Auth Controller**
- Create endpoints: `/auth/register`, `/auth/login`.

---

## User Instructions
1.  **Review:** Read the explanations for Discovery Service and API Gateway below.
2.  **Decide:** Do you want to keep the files I created, or delete them and re-create them yourself?
3.  **Proceed:** We will start Phase 2 (Identity Service).

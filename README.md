<div align="center">

<img src="docs/images/banner.webp" alt="GymZ, one app to run a gym: QR code entry, classes, trainers and workout plans made by AI" width="100%">

![Java](https://img.shields.io/badge/Java_17-101326?logo=openjdk&logoColor=f89820)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.5-101326?logo=springboot&logoColor=6db33f)
![MySQL](https://img.shields.io/badge/MySQL_8-101326?logo=mysql&logoColor=4f9fd0)
![Flutter](https://img.shields.io/badge/Flutter-101326?logo=flutter&logoColor=54c5f8)
![Docker](https://img.shields.io/badge/Docker-101326?logo=docker&logoColor=2496ed)

**[See it on my portfolio →](https://adem-massous.dev/#gymz)**

</div>

> [!NOTE]
> This repository holds the **Spring Boot API** of GymZ. The pictures show the full app; the Flutter code and the AI generator are not published here.

## Why GymZ

Entry checks, class sign-ups, trainer bookings and workout plans are often spread over several tools. GymZ brings them into one app, with three roles: member, trainer and admin.

I designed and built it on my own (app, API and database) during my internship at 9antra.tn – The Bridge, in Sousse, Tunisia, in July and August 2025.

<div align="center">
<img src="docs/images/demo.webp" alt="A tour of the app: QR code entry, exercises by muscle, AI workout plans, class enrollment and the admin dashboard" width="460">
</div>

## What it does

<table>
<tr>
<td width="25%" valign="top"><img src="docs/images/qr-code.webp" alt="The QR code of a member, with access granted"><br><b>Opens the door.</b> Each member has a QR code that refreshes regularly. Access depends on an active membership.</td>
<td width="25%" valign="top"><img src="docs/images/ai-plan.webp" alt="The form of the AI workout generator"><br><b>Plans the week.</b> A pretrained AI model fills it from the goal, the level and the days chosen.</td>
<td width="25%" valign="top"><img src="docs/images/classes.webp" alt="A dance class with its schedule and remaining places"><br><b>Books classes.</b> Members see the schedule and the places left, then enroll.</td>
<td width="25%" valign="top"><img src="docs/images/dashboard.webp" alt="The admin dashboard with the number of members, trainers and bookings"><br><b>Runs the gym.</b> Admins follow users, memberships and bookings.</td>
</tr>
</table>

## How it works

```mermaid
flowchart LR
    APP["Mobile app<br/>Flutter"] <--> API["REST API<br/>Spring Boot"]
    API <--> DB[("MySQL")]
    API <--> AI["Workout generator<br/>pretrained AI model"]
    API <--> FILES["Uploaded pictures"]
```

1. **Create an account.** Passwords are hashed with BCrypt and never sent back by the API.
2. **Start a membership.** It lasts 30, 90 or 365 days. An admin can pause it, and entry is refused when it isn't active.
3. **Enroll in a class.** The member gets a notification with the time.
4. **Book a trainer.** The request stays pending until the trainer accepts it.
5. **Build the plan.** Each day of the week has its own exercises, sorted by muscle group.

**The hardest part** was the exercises: finding the best source, one complete enough to cover every muscle group and every kind of exercise.

## Run it

You only need [Docker](https://docs.docker.com/get-docker/):

```bash
git clone https://github.com/TheMassous/GymZ.git
cd GymZ
docker compose up
```

The API is ready at http://localhost:8080 when the log says `Started GymAppApplication`. The first start takes a few minutes, because it downloads the libraries and creates the database.

Try it from a second terminal:

```bash
# Create a member
curl -H "Content-Type: application/json" \
  -d '{"fullName":"Sam","email":"sam@example.com","password":"demo1234","role":"MEMBER"}' \
  http://localhost:8080/api/auth/users

# Start a one-month membership, then check the entry
curl -X POST "http://localhost:8080/api/memberships/create?userEmail=sam@example.com&type=MONTHLY"
curl http://localhost:8080/api/memberships/check-access/sam@example.com
```

The last command answers `"hasAccess":true`.

<details>
<summary><b>Without Docker</b></summary>

You need Java 17 or newer and a running MySQL 8 server. The `gymx` database is created on its own.

```bash
export DB_USER=root
export DB_PASSWORD=your-password
sh ./mvnw spring-boot:run
```

`DB_URL` changes the address of the database.

</details>

## API

| Route | What it handles |
|---|---|
| `/api/auth` | Registration with a photo, login, lists of members and admins |
| `/api/profile` | Name, password and photo |
| `/api/memberships` | Create, pause or delete a membership, and check the entry |
| `/api/classes` | Classes, their photos and enrollment |
| `/api/trainer-bookings` | Requests to trainers and their answers |
| `/api/workouts` | Exercises, all or by muscle group |
| `/api/dailyworkouts` | The weekly plan of each member |
| `/api/notifications` | Messages to a member |
| `/api/activities` | Recent activity, for the dashboard |

## Inside the repository

| Folder | Role |
|---|---|
| `src/main/java/…/controller` | The API routes |
| `src/main/java/…/service` | The rules: memberships, bookings, plans |
| `src/main/java/…/entity` | The tables of the database |
| `src/main/java/…/repository` | The database queries |
| `compose.yaml` | Starts the API and MySQL together |

## Limits and next steps

- **Local use only for now.** The API checks the password at login, but its routes don't ask for a login token yet. That comes first.
- **No exercises included.** The database starts empty: add them with `/api/workouts/create`.
- **More tests.** The only automated test checks that the application starts.

## Author

**Adem Massous**, engineering student in AI, data and computer science at EILCO.
[Portfolio](https://adem-massous.dev) · [LinkedIn](https://www.linkedin.com/in/ademmassous/) · [GitHub](https://github.com/TheMassous)

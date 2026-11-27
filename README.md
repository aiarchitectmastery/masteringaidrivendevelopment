# Mastering AI Driven Development: case repository

> **This branch (`f1-constructed`, tag `c009-f1`) is constructed for teaching.** It is not a real agent result. It is never merged into `main`.

A small Java/Spring Boot REST API of **application records** (states `ACTIVE` and `DONE`). It is the teaching case of the course "Mastering AI Driven Development" by AI Architect Mastery.

**All data in this repository is synthetic.** No real people, companies, customers or projects are represented. Application records are domain data of this small app; they are not methodology Work Items.

There is no promise of hosting, support or updates for this repository.

## Run and test

Requires Java 21. The Maven Wrapper is included.

```bash
./mvnw spring-boot:run   # starts the app on http://localhost:8080
./mvnw test              # runs the tests
```

## API

| Request | Result |
|---|---|
| `POST /api/records` with `{"title":"..."}` | `201`, the new record with status `ACTIVE` |
| `GET /api/records/{id}` | `200` the record, or `404` |
| `GET /api/records` | `200` a list of all records |
| `PUT /api/records/{id}/status` with `{"status":"DONE"}` or `{"status":"ACTIVE"}` | `200` the updated record, `400` for an invalid status, `404` for an unknown id |

Errors have the body `{"error":"...","message":"..."}`.

## Demo script

Start the app, then in a second terminal:

```bash
demo/demo-requests.sh create       # create a record
demo/demo-requests.sh complete     # set it to DONE
demo/demo-requests.sh reactivate   # set it back to ACTIVE
demo/demo-requests.sh read         # read the record
```

Each command prints the HTTP status line and the JSON body and remembers the last created id. The same four requests are in `demo/requests.http` for the VS Code REST Client extension.

## Tags and branches

| Name | What it is |
|---|---|
| `c009-s0` | The starting state of the case (on `main`). |
| `f1-constructed` / `c009-f1` | A constructed state, prepared for teaching. It is not merged into `main`. |

Check out a state with `git checkout c009-s0` or `git checkout c009-f1`.

## Repository layout

- `src/` Java sources and tests (`com.example.records`)
- `demo/` demo requests
- `docs/reference/` provenance, synthetic-data notice, pinned versions, rights-check record
- `agent-workflow/` folders for working documents (work products); only `ideas/` has content now, the rest are filled in later modules of the course
- `.github/` CI workflow and contributor conventions

## License

The MIT License (see `LICENSE`) covers this repository's code, tests, workflows and practice documents only. It does not cover the course videos, the course downloads, the AI Architect Mastery name and brand, the AI Architect Mastery methodology, or any commercial product.

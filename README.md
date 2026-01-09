# idisco

This is a sample project to demonstrate how components could work using
gradle's [subprojects](https://docs.gradle.org/current/userguide/multi_project_builds.html)

## Building & Running

To get setup with asdf:
`asdf install`

To test or run the project, use one of the following tasks:

| Task                                     | Description                                   |
|------------------------------------------|-----------------------------------------------|
| `./gradlew test`                         | Run the tests for all projects                |
| `./gradlew :components:pa-status:test`   | Run the tests for only pa-status subproject   |
| `./gradlew :components:eligibility:test` | Run the tests for only eligibility subproject |
| `./gradlew run`                          | Run the server                                |

## Endpoints

http://localhost:9090/
http://localhost:9090/eligibility
http://localhost:9090/pa-status

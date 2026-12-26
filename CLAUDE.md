# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Overview

A minimal Python project (Python 3.13). The only source file is `main.py`, which defines `hello_world()` and calls it when run as a script (`if __name__ == "__main__"` guard).

There are no dependencies, no build step, no linter configuration and no tests yet. The directory is a git repository (branch `main`); `target/` is ignored.

## Commands

- Run: `python main.py`

## `bonjour/` — Spring Boot app

Separate Maven project (Spring Boot 4.2.1, Java 25, `spring-boot-starter-webmvc`, Thymeleaf). `BonjourController` (a `@Controller`) puts `message` in the model and renders `src/main/resources/templates/bonjour.html` at `/` (port 8080). An optional `?prenom=` query parameter (blank is ignored, value is stripped) is added to the model and makes the heading "Bonjour <prenom>". The page also shows the current time (HH:mm), read from a `Clock` bean defined in `HorlogeConfig`; tests replace it with a fixed clock via a nested `@TestConfiguration`. Run these from `bonjour/`:

- Run: `mvn spring-boot:run`
- Test: `mvn test`; single test: `mvn test -Dtest=BonjourControllerTest#pageAfficheBonjour`
- Package: `mvn package`, then `java -jar target/bonjour-0.0.1-SNAPSHOT.jar`

## Environment

Windows 11. Commands can be run from PowerShell or Git Bash.

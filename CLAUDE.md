# CLAUDE.md

Ce fichier guide Claude Code (claude.ai/code) quand il travaille sur le code de ce dépôt.

## Présentation

Application web Spring Boot dans `bonjour/` (Spring Boot 4.2.1, Java 25, Maven, `spring-boot-starter-webmvc`, Thymeleaf). Elle affiche une page de bienvenue sur `/` (port 8080).

Dépôt git, branche principale `main`, poussée sur https://github.com/batobad/bonjour.git (`origin`). Le dossier `target/` est ignoré.

## Commandes

À lancer depuis `bonjour/` :

- Lancer : `mvn spring-boot:run`
- Tests : `mvn test` ; un seul test : `mvn test -Dtest=BonjourControllerTest#pageAfficheBonjour`
- Construire : `mvn package`, puis `java -jar target/bonjour-0.0.1-SNAPSHOT.jar` (autre port : `--server.port=8081`)

`mvn spring-boot:run` lance l'application dans un processus Java séparé : arrêter Maven ne suffit pas, il faut aussi arrêter ce processus, sinon il garde le port 8080 avec l'ancien code.

## Architecture

- `BonjourController` (un `@Controller`) répond sur `/`. Il place dans le modèle `message` (« Bonjour »), `prenom` et `heure`, puis affiche le template `src/main/resources/templates/bonjour.html`.
- `prenom` vient du paramètre facultatif `?prenom=` de l'adresse. Il est ignoré s'il est vide, et ses espaces de début et de fin sont retirés. Le titre devient alors « Bonjour <prenom> ». Thymeleaf échappe le texte avec `th:text`.
- `heure` (au format `HH:mm`) est lue dans un bean `Clock` défini dans `HorlogeConfig`, pas avec `LocalTime.now()` directement. Cela permet de tester l'heure.
- Les tests (`BonjourControllerTest`, `@WebMvcTest` avec MockMvc) remplacent cette horloge par une horloge fixée à 14:05 grâce à une `@TestConfiguration` imbriquée. `@WebMvcTest` ne charge pas `HorlogeConfig` : tout nouveau test web a besoin de cette horloge de test.

## Règles de l'équipe

1. Toujours travailler sur une branche : ne jamais commiter directement sur `main`. Créer une branche avant toute modification, puis la fusionner dans `main` par une pull request.
2. Chaque changement vient avec un test : toute modification du comportement de l'application est accompagnée d'un test qui la vérifie, et `mvn test` doit passer avant de commiter.
3. Jamais de mot de passe ou de clé d'API dans le code : ni dans les fichiers Java, ni dans `application.properties`, ni dans les tests, ni dans les messages de commit. Les lire depuis des variables d'environnement.
4. Le code est en anglais, les messages de commit en français : noms de classes, méthodes, variables et tests en anglais ; messages de commit rédigés en français.

## Environnement

Windows 11. Les commandes fonctionnent dans PowerShell ou Git Bash.

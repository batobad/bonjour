# Bonjour

Une petite application web Spring Boot qui dit bonjour au visiteur, en l'appelant par son prénom s'il le donne dans l'adresse.

| Adresse | Affichage |
|---|---|
| http://localhost:8080/ | **Bonjour** |
| http://localhost:8080/?prenom=Marie | **Bonjour Marie** |

Un prénom vide est ignoré et les espaces au début et à la fin sont retirés. Le prénom est toujours affiché comme du texte : si on y met du HTML, il n'est jamais interprété.

## Prérequis

- Java 25
- Maven 3.9 ou plus récent

## Lancer l'application

Depuis le dossier `bonjour/` :

```bash
mvn spring-boot:run
```

Ouvre ensuite http://localhost:8080/ dans ton navigateur, puis arrête l'application avec `Ctrl+C`.

Pour lancer l'application sous forme de fichier `.jar` :

```bash
mvn package
java -jar target/bonjour-0.0.1-SNAPSHOT.jar
```

Pour utiliser un autre port, par exemple quand le 8080 est déjà pris : ajoute `--server.port=8081` à la commande `java -jar`.

## Lancer les tests

Depuis le dossier `bonjour/` :

```bash
mvn test
```

Pour lancer un seul test :

```bash
mvn test -Dtest=BonjourControllerTest#pageDitBonjourAuVisiteurQuandLePrenomEstDansLAdresse
```

## Organisation du code

```
bonjour/
├── pom.xml                                   Configuration Maven et dépendances
└── src/
    ├── main/java/com/example/bonjour/
    │   ├── BonjourApplication.java           Démarre l'application
    │   └── BonjourController.java            Répond sur / et lit le paramètre prenom
    ├── main/resources/templates/
    │   └── bonjour.html                      Page HTML (template Thymeleaf)
    └── test/java/com/example/bonjour/
        └── BonjourControllerTest.java        Tests de la page
```

Quand on ouvre `/`, `BonjourController` place le message « Bonjour » et, s'il y en a un, le prénom dans le modèle. Thymeleaf les insère ensuite dans `bonjour.html` pour produire la page envoyée au navigateur.

## Technologies

- Spring Boot 4.2.1 (Spring MVC, serveur Tomcat intégré)
- Thymeleaf pour les pages HTML
- JUnit et MockMvc pour les tests

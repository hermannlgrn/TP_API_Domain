
## Sujet
Le sujet à réaliser était le suivant : https://chocolaterie.github.io/documentation/docs/spring/tp/domain/tp-1/

## Fonctionnement du projet
Il est nécessaire d’avoir installé SQL Workbench, SQL Server en version 8.45 minimum, et/ou MongoDB.  
Ensuite, il faut cloner ce repository avec git clone, en faisant attention à ne pas le placer dans un chemin d’accès trop long.  
Une fois le projet ouvert, rendez-vous dans le fichier : app/src/ressources/application.yml.

### Pour SQL
Il faudra modifier les lignes ci-dessous avec le nom de votre base de données, votre username et votre password.  
``url: jdbc:mysql://localhost:3306/db_tp?useSSL=false&serverTimezone=UTC``  
``username: root``  
``password: root``

### Pour MongoDB
Il faudra modifier la ligne ci-dessous avec le nom de votre base de données.  
```uri: mongodb://localhost:27017/db_tp```

### Pour Gradle
Dans le build.gradle de l’app, il faudra commenter ou retirer les commentaires sur adapter-jpa ou adapter-mongo selon la base de données utilisée.  
Il faudra faire de même pour le setting.gradle.
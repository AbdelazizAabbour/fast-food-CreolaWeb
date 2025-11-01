#  FastFoodInventory – Gestion de stock pour fast-food-CreolabWeb (Kotlin)

Une application console développée en **Kotlin** permettant de **gérer le stock d’un magasin de restauration rapide** .  
Elle aide à suivre les produits (burgers, frites, boissons, etc.), à enregistrer les ventes et à surveiller les faibles stocks.

---

##  Fonctionnalités principales
-  **Ajouter** de nouveaux produits (nom, prix, quantité)
-  **Réapprovisionner** le stock existant
-  **Enregistrer les ventes** et mettre à jour les quantités
-  **Afficher la liste complète** des produits
-  **Détecter les produits à stock faible**
-  **Exporter** le stock au format **CSV**

---

##  Tech Stack
-  **Langage** : Kotlin (JVM)
-  **Build system** : Gradle Kotlin DSL
-  **Interface** : Console interactive

---

##  Structure du projet
```
FastFoodInventory/
├── src/main/kotlin/
│   ├── model/Product.kt
│   ├── repo/Inventory.kt
│   └── Main.kt
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

##  Installation & Exécution

###  Prérequis
- Java **11+**
- Gradle ou le **Gradle Wrapper** (si ajouté)

### ▶ Exécution directe
```bash
./gradlew run
```

### Construction du JAR exécutable
```bash
./gradlew jar
java -jar build/libs/FastFoodInventory.jar
```

---

##  Exemple d’utilisation
```
=== FastFood Inventory Management ===

1) List inventory
2) Add product
3) Restock product
4) Sell product
5) Low-stock report
6) Export CSV
0) Exit
>
```

Tu peux ainsi gérer les produits d’un fast-food (burgers, frites, boissons…) directement depuis le terminal.

---

##  Exemple de sortie CSV
```
id,name,price,stock
1,Burger,25.0,18
2,Fries,10.0,24
3,Soda,6.0,40
```

---

## Améliorations possibles
-  Connexion à une **base de données SQLite ou MySQL**
-  Interface graphique (JavaFX ou Android)
-  Statistiques sur les ventes et bénéfices
-  Authentification des employés

---

##  Auteur
**Aziz Abour**  
Développement du projet en **Kotlin** pour la gestion de stock d’un **fast-food** rapide et efficace.  
 _"Un petit projet simple, pratique et extensible pour apprendre Kotlin tout en s’amusant."_

---

##  Licence
Ce projet est publié sous la licence **MIT**.  
Tu es libre de l’utiliser, le modifier et le partager à des fins éducatives ou personnelles.

---

###  N’hésite pas à mettre une  sur le dépôt si tu trouves ce projet utile !

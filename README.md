# Gestion de matériel

Application de gestion d’inventaire avec une API Spring Boot et une interface Vue 3.

## Fonctionnalités

- Tableau de bord avec références, unités, alertes de stock et matériel en maintenance.
- Recherche par nom, catégorie, numéro de série ou emplacement, et filtre par statut.
- Création, modification et suppression des équipements.
- Seuil de stock minimum configurable pour chaque référence.
- Persistance locale dans une base H2 fichier, avec quelques données de démonstration au premier démarrage.

## Prérequis

- Java 25 et Maven 3.9 ou supérieur.
- Node.js 26.14.0 ou supérieur et npm.

## Lancement

Dans un premier terminal, démarrer l’API :

```powershell
cd backend
mvn spring-boot:run
```

Dans un second terminal, installer les dépendances et lancer Vue :

```powershell
cd frontend
npm install
npm run dev
```

Ouvrir l’adresse indiquée par Vite, généralement `http://localhost:5173`. Le serveur de développement relaie les appels `/api` vers Spring Boot sur le port `8080`.

La base H2 est enregistrée dans `backend/data`. Ce projet de démarrage n’inclut pas encore de gestion des utilisateurs ni d’authentification ; ne l’exposez pas tel quel sur un réseau public.

## API

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/api/equipment?q=&status=` | Liste, recherche et filtre les équipements |
| `GET` | `/api/equipment/{id}` | Consulte un équipement |
| `POST` | `/api/equipment` | Ajoute un équipement |
| `PUT` | `/api/equipment/{id}` | Modifie un équipement |
| `DELETE` | `/api/equipment/{id}` | Supprime un équipement |

Les statuts acceptés sont `AVAILABLE`, `IN_USE` et `MAINTENANCE`.

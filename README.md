# TP_GestionPanne — Gestion des Pannes d'un Parc Informatique

Application web Jakarta EE développée dans le cadre du **TP N°7** (Module *Technologie Web Java*, 4ème année IID — ENSA Khouribga).  
Elle permet de déclarer, suivre et clôturer les pannes matérielles d'un parc informatique réparti sur plusieurs sites.

## Architecture

- **Couche Présentation (JSF / Facelets)** : `src/main/webapp/*.xhtml`, Managed Beans `@Named` / `@ViewScoped` (`com.beans`) et Converters (`com.converters`)
- **Couche Métier (EJB `@Stateless`)** : Session Beans dans `com.session` (`AbstractService`, `SiteService`, `UtilisateurService`, `TechnicienService`, `MaterielService`, `PanneService`)
- **Couche Persistance (JPA / Hibernate)** : Entités `@Entity` dans `com.entities` (`Site`, `Utilisateur`, `Technicien`, `Materiel`, `Panne`, `Priorite`, `StatutPanne`) mappées sur MySQL (`PannesPU`)

## Fonctionnalités

- **CRUD complet** sur les 5 entités : `Site`, `Utilisateur`, `Technicien`, `Materiel`, `Panne`
- **Gestion des matériels** : affectation à un site et à un utilisateur via listes déroulantes
- **Déclaration de pannes** : association à un matériel et un technicien, avec niveau de priorité (`BASSE`, `MOYENNE`, `HAUTE`, `CRITIQUE`)
- **Workflow de traitement** : `DECLAREE` → `EN_COURS` → `RESOLUE` → `CLOTUREE`
- **Filtrage** des pannes par statut sur la page de gestion
- **Tableau de bord** sur la page d'accueil (`index.xhtml`) affichant les pannes actuellement `EN_COURS`

## Déploiement (WildFly + MySQL)

1. Créer la base de données MySQL (`db_pannes`). Les tables sont générées automatiquement par Hibernate (`hibernate.hbm2ddl.auto = update`).
2. Configurer la datasource JTA `java:/PannesDS` dans WildFly (voir `src/main/java/META-INF/persistence.xml`).
3. Importer le projet dans Eclipse (adapter si besoin la référence à `jakarta.jakartaee-api-10.0.0.jar` dans `.classpath`).
4. Déployer `GestionPannes` sur WildFly et ouvrir :
   - `http://localhost:8080/GestionPannes/`

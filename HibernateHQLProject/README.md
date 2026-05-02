# Hibernate HQL Project — Service Entity
### KLEF University | FSAD End Exam

---

## 📁 Project Structure

```
HibernateHQLProject/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Service.java        ← Entity class
        │       └── ClientDemo.java     ← HQL operations demo
        └── resources/
            └── hibernate.cfg.xml       ← Hibernate + DB config
```

---

## ⚙️ Prerequisites

| Tool | Version |
|------|---------|
| JDK  | 11+     |
| Maven | 3.6+  |
| MySQL | 8.x   |

---

## 🛠️ Setup

### 1. Create the MySQL Database
```sql
CREATE DATABASE IF NOT EXISTS fsadendexam;
```
> Hibernate will auto-create the `services` table via `hbm2ddl.auto=update`.

### 2. Configure DB credentials
Edit `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">YOUR_PASSWORD</property>
```

### 3. Build the project
```bash
mvn clean compile
```

### 4. Run the demo
```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

---

## 🗃️ Entity: `Service`

| Field         | Column             | Type       | Notes            |
|---------------|--------------------|------------|------------------|
| id            | service_id         | INT (PK)   | Auto-generated   |
| name          | service_name       | VARCHAR    | Service title    |
| date          | service_date       | DATE       | Service date     |
| status        | service_status     | VARCHAR    | Active/Inactive… |
| description   | service_description| VARCHAR    | Details          |
| cost          | service_cost       | DOUBLE     | Cost in ₹        |
| provider      | service_provider   | VARCHAR    | Company name     |

---

## 🔷 HQL Operations Demonstrated

### I. Insert Records (Persistent Object)
```java
Service s1 = new Service("Web Development", LocalDate.of(2024,1,15),
                          "Active", "Full-stack web app development", 75000.0,
                          "TechCorp Pvt Ltd");
session.save(s1);
```

### II. Update Name & Status by ID (Named Parameters)
```java
String hql = "UPDATE Service s "
           + "SET s.name = :newName, s.status = :newStatus "
           + "WHERE s.id = :sid";

Query<?> query = session.createQuery(hql);
query.setParameter("newName",   "Advanced Database Administration");
query.setParameter("newStatus", "Completed");
query.setParameter("sid",       3);
query.executeUpdate();
```

### III. Select All Records
```java
Query<Service> q = session.createQuery("FROM Service s ORDER BY s.id", Service.class);
List<Service> list = q.getResultList();
```

### IV. Select by Status (Named Parameter)
```java
Query<Service> q = session.createQuery(
    "FROM Service s WHERE s.status = :statusParam", Service.class);
q.setParameter("statusParam", "Active");
```

### V. Delete by ID
```java
Query<?> q = session.createQuery(
    "DELETE FROM Service s WHERE s.id = :sid");
q.setParameter("sid", 5);
q.executeUpdate();
```

---

## 📦 Dependencies (pom.xml)

- `org.hibernate:hibernate-core:5.6.15.Final`
- `mysql:mysql-connector-java:8.0.33`
- `jakarta.xml.bind:jakarta.xml.bind-api:2.3.3`

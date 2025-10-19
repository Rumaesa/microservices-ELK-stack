# 📊 Spring Boot Microservices with ELK Stack (ElasticSearch, Logstash, Kibana)

This project demonstrates how to integrate **Spring Boot microservices** with the **ELK Stack** for centralized **logging, monitoring, and visualization**.  
It also includes a **Eureka Server** for service registration and discovery.

---

## 🧩 Stack Overview

| Component | Version | Purpose |
|------------|----------|----------|
| ElasticSearch | 7.17 | Stores and indexes logs |
| Logstash | 7.17 | Collects and processes logs |
| Kibana | 7.17 | Visualizes logs in dashboards |
| Spring Boot | Latest | Microservices and log generation |
| Eureka Server | Latest | Service Registry |

---

## ⚙️ Setup Summary

1. **Downloaded ELK Stack** (ElasticSearch, Logstash, Kibana) from [elastic.co](https://www.elastic.co/downloads/).  
2. In `kibana.yml`, uncommented `elasticsearch.hosts` and set it to `http://localhost:9200`.  
3. Started ElasticSearch and then Kibana.  
4. Created a **Logstash config file** to read Spring Boot log files and push them to ElasticSearch.  
5. Ran Logstash with the config file using the command `logstash -f <conf-file-name>`.

---

## 🏗️ Project Components

### 🔹 Eureka Server
- Added `Eureka Server` dependency.  
- Disabled self-registration and registry fetching.  
- Used `@EnableEurekaServer` annotation.  
- Acts as a central service registry for microservices.

### 🔹 Common Configurations
- Centralized `app.properties` stored in a Git repository for shared configurations across services.

### 🔹 Microservices (2)
- Added dependencies: `spring-web`, `eureka-client`, and `lombok`.  
- Configured log generation with log files stored at `C:/workspace/ms_logs/`.  
- Used `log.debug()` for generating logs.  
- Logs are picked up by Logstash and sent to ElasticSearch for visualization in Kibana.

---

## 🚀 Startup Order

1. Start **ElasticSearch**  
2. Start **Kibana**  
3. Start **Logstash** (with your config file)  
4. Start **Eureka Server**  
5. Start both **Microservices**

---

## 📊 Log Visualization

- Open Kibana at [http://localhost:5601](http://localhost:5601)  
- Create an index pattern for `spring-boot-logs*`  
- View and analyze logs from your microservices in real-time.

---

## 🌿 Author

**Rumaesa**  
*Java Spring Boot & Angular Fullstack Developer*  
💻 Practicing centralized logging using ELK Stack with Spring Boot Microservices

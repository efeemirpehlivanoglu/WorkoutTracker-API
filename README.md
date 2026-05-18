# 💪 Workout Tracker REST API

Bu proje, sporcuların antrenman set, tekrar ve ağırlık verilerini takip edebileceği, **Java ve Spring Boot** kullanılarak geliştirilmiş bir RESTful API servisidir. 

Veri modellemesi ve HTTP metotları (GET, POST) kullanılarak backend mimarisi temellerine ve temiz kod (Clean Code) prensiplerine uygun olarak tasarlanmıştır.

## 🚀 Özellikler
* **Antrenman Günlüğü:** Egzersiz adı, kaldırılan ağırlık (kg), set ve tekrar sayısını kaydetme.
* **Benzersiz Kimliklendirme:** Her bir antrenman kaydı için otomatik `UUID` ataması.
* **Geçmişi Görüntüleme:** Kaydedilen tüm antrenman verilerini JSON formatında listeleme.

## 🛠️ Kullanılan Teknolojiler
* Java 17
* Spring Boot (Spring Web)
* Maven
* JSON 

## 💻 API Endpoints (Kullanım)

**1. Yeni Antrenman Ekle (POST)**
Aşağıdaki cURL komutu ile terminal üzerinden yeni bir antrenman verisi ekleyebilirsiniz:
```bash
curl -X POST "http://localhost:8080/api/workouts/add?exercise=BenchPress&weight=80&sets=4&reps=10"

2. Antrenman Geçmişini Listele (GET)
Tarayıcınızdan veya terminalden aşağıdaki adrese istek atarak tüm antrenman geçmişini JSON formatında görebilirsiniz:

Bash
curl -X GET "http://localhost:8080/api/workouts/history"

⚙️ Kurulum
Projeyi kendi bilgisayarınızda çalıştırmak için:

Projeyi klonlayın.

Proje dizininde terminali açın.

Windows için .\mvnw spring-boot:run , Mac/Linux için ./mvnw spring-boot:run komutunu çalıştırın.

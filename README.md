# Online e-Devlet Entegrasyonu

## Proje Hakkında

Online e-Devlet Entegrasyonu, belediyelerin e-Devlet servisleri ile güvenli veri alışverişi gerçekleştirebilmesi amacıyla geliştirilmiş Java tabanlı bir entegrasyon uygulamasıdır.

Proje; vatandaşların borç sorgulama, beyan bilgileri, ödeme işlemleri ve ödeme mutabakatı (reconciliation) süreçlerini SOAP tabanlı web servisleri üzerinden yönetmektedir. Apache CXF kullanılarak geliştirilen sistem, katmanlı mimari prensiplerine uygun şekilde tasarlanmış olup sürdürülebilir, genişletilebilir ve bakımı kolay bir yapı sunmaktadır.

Veri erişim katmanında SQL Server kullanılmakta, HikariCP ile veritabanı bağlantıları optimize edilmekte, MapStruct ve ModelMapper ile nesne dönüşümleri gerçekleştirilmektedir. Projede DAO, Repository, Service ve Mapper katmanları birbirinden ayrılarak temiz kod prensipleri uygulanmıştır.

Bu proje gerçek kurum entegrasyon senaryoları dikkate alınarak geliştirilmiş olup SOAP servisleri, XML tabanlı veri iletişimi ve belediye bilgi sistemleri entegrasyonu konusunda kapsamlı bir örnek oluşturmaktadır.

## Kullanılan Teknolojiler

* Java 8
* Maven
* Apache CXF
* JAX-WS / SOAP Web Services
* SQL Server
* HikariCP
* Lombok
* MapStruct
* ModelMapper
* Servlet API

## Öne Çıkan Özellikler

* e-Devlet SOAP servisleri ile entegrasyon
* Borç sorgulama işlemleri
* Beyan bilgisi sorgulama
* Online ödeme entegrasyonu
* Banka ödeme mutabakatı (Reconciliation)
* Katmanlı mimari (DAO - Repository - Service - Mapper)
* XML tabanlı veri alışverişi
* Merkezi hata yönetimi
* Modüler ve sürdürülebilir proje yapısı

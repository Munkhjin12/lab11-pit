# Лаборатори 11 · PIT-ээр тестийн чанарыг хэмжих

**Оюутан** Л.Мөнхжин · **Оюутны код** B242270094  
**Хичээл** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

### Хэмжилтийн орчин

`java -version`

```text
openjdk version "17.0.18" 2026-01-20
OpenJDK Runtime Environment Homebrew (build 17.0.18+0)
OpenJDK 64-Bit Server VM Homebrew (build 17.0.18+0, mixed mode, sharing)
```

`mvn -version`

```text
Apache Maven 3.9.12 (848fbb4bf2d427b72bdb2471c22fced7ebd9a7a1)
Maven home: /opt/homebrew/Cellar/maven/3.9.12/libexec
Java version: 17.0.18, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.18/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8
OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
```

## Starter дээрх хэмжилт

Хавсаргасан логуудыг Codex бэлэн тестүүдээр автомат давтан хэмжилт хийж авсан. Maven команд бүр дууссанаас хоёр минутын дараа дараагийн командыг эхлүүлсэн. `Finished at` нь тухайн команд дууссан цагийг заана.

JaCoCo-оор `ScholarshipCalculator` ангийн **25/25 мөр (100%)**, **38/41 салаа** хамрагдаж, JUnit-ийн зургаан тест бүгд тэнцэв. Гэхдээ PIT-ийн `STRONGER` багцаар үүсгэсэн 63 мутантаас **17 нь илэрч (27%), 46 нь амьд үлдсэн**. Жишээлбэл, `letterGrade(95)` хоосон тэмдэгт мөр буцаасан ч `assertNotNull` тэнцдэг учраас A дүн буруу бодогдсоныг эхний тест илрүүлээгүй.

![JaCoCo-ийн эхний тайлан. Total мөрөнд 25 мөрөөс 0, 41 салаанаас 3 нь хамрагдаагүй.](images/jacoco-start.png)

[JaCoCo CSV](results/jacoco-start.csv) · [Maven verify гаралт](results/mvn-verify-start.txt) · [Эхний PIT гаралт](results/pit-start.txt)

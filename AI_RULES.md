# AI Rules – Standard: Clean Code

Ziel: Der Standard für dieses Repository ist Clean Code. Schreibe klaren, lesbaren, testbaren und wartbaren Code. Halte dich an die folgenden Leitlinien und setze sie automatisiert mit den Build-Tools durch.

Allgemeine Prinzipien
- Bevorzuge Lesbarkeit vor Cleverness. KISS, YAGNI, DRY.
- Kleine Einheiten: kurze Methoden, kleine Klassen mit klarer Verantwortlichkeit (Single Responsibility).
- Sinnvolle Namen: aussagekräftig, aussprechbar, keine Abkürzungen, Kontext durch Paket/Modul statt durch lange Namen.
- Keine toten/kommentierten Codeblöcke; entferne unbenutzte Importe und Parameter.
- Schreibe Kommentare für „Warum“, nicht für „Was“. Bevorzuge selbsterklärenden Code.
- Behandle Fehler explizit: Checked-Exceptions sparsam; spezifische Exceptions mit klarer Message.
- Keine globalen/statischen Zustände in Spring-Beans. Bevorzuge Immutability.

Java/Spring-spezifisch
- Java 21, Google Java Format (über Spotless erzwungen).
- Constructor Injection (kein @Autowired an Feldern). Services sind @Service, Datenzugriff @Repository.
- @Transactional nur auf Service-Ebene; Repositories bleiben schlank.
- DTOs/Requests als record, Entities ohne Lombok wenn möglich. Keine Reflection-Spielereien.
- Logging über slf4j; keine System.out. Logge Ereignisse, nicht Implementationdetails.
- Validierung mit jakarta.validation (@Valid, @NotNull, …) an Controller-Grenzen.

SOLID-Prinzipien
- Single Responsibility (SRP): Jede Klasse/Komponente hat genau eine Verantwortlichkeit. Aufteilen statt „God-Class“.
- Open/Closed (OCP): Offene Erweiterbarkeit, geschlossene Modifikation. Arbeite mit Interfaces/Strategien, nicht mit if/else-Kaskaden.
- Liskov Substitution (LSP): Subtypen dürfen überall dort eingesetzt werden, wo Basistypen erwartet werden – ohne Überraschungen.
- Interface Segregation (ISP): Mehrere kleine, spezifische Interfaces statt eines „Fat Interface“.
- Dependency Inversion (DIP): High-Level-Module hängen von Abstraktionen ab. Services hängen von Interfaces, nicht von konkreten Repositories.

Praktische Leitplanken für Spring (SOLID)
- Definiere Ports/Interfaces im Domain-/Service-Layer; Adapter (z. B. MongoRepository) implementieren diese Ports. (DIP)
- Controller kennen nur Services/Ports; niemals direkt Repositories ansprechen. (SRP/DIP)
- Vermeide „Feature Flags“ in Codepfaden via if/else; nutze Polymorphie/Strategie. (OCP)
- Keine Methoden, die mehr tun als ihre Signatur suggeriert; side effects minimieren. (SRP)
- Zerlege große Interfaces in mehrere Rollen-spezifische. (ISP)

Tests
- JUnit 5. Schnelle Unit-Tests bevorzugt. Eindeutige Given/When/Then-Struktur.
- Benenne Tests sprechend. Ein Aspekt pro Test. Vermeide versteckte Abhängigkeiten.

Git/CI
- Der Build bricht bei Formatierungsverstößen (Spotless). Bitte vor Commit `./gradlew spotlessApply` ausführen.
- PRs klein halten; Commit-Messages imperativ, kurz und beschreibend.

Do not
- Keine God-Classes, keine riesigen Methoden, keine duplicated code paths.
- Keine magischen Zahlen/Strings (Konstanten benennen).
- Kein Leaken sensibler Daten in Logs.

Wie anwenden
- Lies vor Änderungen diese Datei einmal durch.
- Nutze die Code-Beispiele/Patterns im Projekt als Referenz.
- Wenn ein Trade-off nötig ist, entscheide dich für Lesbarkeit und Testbarkeit.

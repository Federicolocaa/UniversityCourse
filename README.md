# Istruzioni Laboratorio: Registro Corso Universitario

## Parte 1: Il Modello (`model`)
1.  Crea l'**Enum** `Department` (package `it.unibo.model`).
    * Valori: `COMPUTER_SCIENCE`, `ENGINEERING`, `MATHEMATICS`.
    * Deve avere un campo `private final String fullName` e un costruttore `private` per inizializzarlo (es. `COMPUTER_SCIENCE("Ingegneria Informatica")`).
    * Implementa un getter `public String getFullName()`.
2.  Crea la **classe astratta** `Person` (package `it.unibo.model`).
    * Campi: `private final String name`.
    * Costruttore: `public Person(String name)`.
    * Metodo: `public String getName()`.
3.  Crea la classe `Student` (package `it.unibo.model`).
    * Deve **estendere `Person`**.
    * Campi: `private final String studentID`.
    * Costruttore: Accetta `name` e `studentID` (chiama `super(name)`).
    * Getter: `public String getStudentID()`.
    * **`equals/hashCode`**: Due `Student` sono uguali se hanno lo stesso **`studentID`**.

## Parte 2: L'Eccezione (`api`)
1.  Crea la **checked exception** `CourseException` (package `it.unibo.api`).
2.  Deve **estendere `Exception`** e avere un costruttore `public CourseException(String message)`.

## Parte 3: L'Implementazione `Course` (La sfida)
1.  Crea la classe `Course` (package `it.unibo.impl`) che **implementa `Iterable<Student>`**.
2.  **Campi:**
    * `private final String name`
    * `private final Department department`
    * `private final Map<String, Student> enrolledStudents` (userà `studentID` come chiave).
3.  **Costruttore:** Accetta `name` e `department`, e inizializza la mappa come `new HashMap<>()`.
4.  **Implementa `addStudent(Student s)`**:
    * Lancia `IllegalArgumentException` (unchecked) se `s` è `null`.
    * Aggiunge lo studente alla mappa. Usa `s.getStudentID()` come chiave.
5.  **Implementa `getStudentById(String id) throws CourseException`**:
    * Cerca lo studente nella mappa usando l' `id`.
    * Se non trovato (`null`), lancia una `CourseException("Studente non trovato")`.
    * Altrimenti, restituisce lo studente.
6.  **Implementa `iterator()` (Inner Class)**:
    * Il metodo `public Iterator<Student> iterator()` (richiesto da `Iterable`) deve restituire un'istanza di una **`private class StudentIterator`** (classe interna non-statica).
    * La classe `StudentIterator` deve implementare `Iterator<Student>` e usare la `Map` esterna (`enrolledStudents.values().iterator()`) per scorrere gli studenti.
7.  **Implementa `getStudentsSortedByName()` (Anonymous Class)**:
    * Metodo: `public List<Student> getStudentsSortedByName()`.
    * **Logica:**
        1.  Crea una `new ArrayList<>(this.enrolledStudents.values())`.
        2.  Usa `Collections.sort(list, ...)` per ordinarla.
        3.  Passa a `sort` una **classe anonima** (`new Comparator<Student>() { ... }`) che implementa il metodo `compare` per ordinare gli studenti **alfabeticamente per nome** (`s1.getName().compareTo(s2.getName())`).
        4.  Restituisci la `list` ordinata.
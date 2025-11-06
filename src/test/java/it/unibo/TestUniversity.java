package it.unibo;

import it.unibo.api.CourseException;
import it.unibo.impl.Course;
import it.unibo.model.Department;
import it.unibo.model.Person;
import it.unibo.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Iterator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TestUniversity {

    private Course oopCourse;
    private final Student mario = new Student("Mario Rossi", "1001");
    private final Student luigi = new Student("Luigi Bianchi", "1002");
    private final Student anna = new Student("Anna Verdi", "1003");

    @BeforeEach
    void setUp() {
        oopCourse = new Course("OOP", Department.COMPUTER_SCIENCE);
        oopCourse.addStudent(mario);
        oopCourse.addStudent(luigi);
        oopCourse.addStudent(anna);
    }

    @Test
    void testDepartmentEnum() {
        assertEquals("Ingegneria Informatica", Department.COMPUTER_SCIENCE.getFullName());
    }

    @Test
    void testStudentEqualsAndHashCode() {
        Person s2 = new Student("Mario Neri", "1001"); // Stesso ID, nome diverso
        assertEquals(mario, s2, "Studenti con stesso ID devono essere 'equals'");
        assertEquals(mario.hashCode(), s2.hashCode(), "Studenti con stesso ID devono avere stesso hashCode");
    }

    @Test
    void testAddStudentAndGet() throws CourseException {
        assertEquals(mario, oopCourse.getStudentById("1001"));
        assertThrows(CourseException.class, () -> {
            oopCourse.getStudentById("9999");
        }, "Cercare uno studente inesistente deve lanciare CourseException (checked)");
    }

    @Test
    void testCourseIsIterableByInnerClass() {
        // Questo test usa il metodo iterator() (che usa la tua classe interna)
        int count = 0;
        for (Student s : oopCourse) {
            assertNotNull(s.getName());
            count++;
        }
        assertEquals(3, count, "Il ciclo 'for-each' deve iterare su 3 studenti");
    }

    @Test
    void testSortingByAnonymousClass() {
        // Questo test usa la tua classe anonima
        List<Student> sorted = oopCourse.getStudentsSortedByName();
        // L'ordine (per nome) deve essere: Anna, Luigi, Mario
        assertEquals(anna, sorted.get(0));
        assertEquals(luigi, sorted.get(1));
        assertEquals(mario, sorted.get(2));
    }
}
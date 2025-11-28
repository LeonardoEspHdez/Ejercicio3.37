package ejercicio3.pkg37;

/**
 *
 * @author Leonardo
 */
public class Ejercicio337 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Parte b
       
        Person p1 = new Person();
        Person p2 = new Person();
        PhDStudent phd1 = new PhDStudent();
        Teacher t1 = new Teacher();
        Student s1 = new Student();
        
        s1 = p1;
        s1 = p2;
        p1 = s1;
        t1 = s1;
        s1 = phd1;
        phd1 = s1;
    }

}

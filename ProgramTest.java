public class ProgramTest {

    public static void main(String[] args) {

        System.out.println("");
        System.out.println("############### Running Program ################");
        System.out.println("");

        // Builds object from the ProgramTest class.
        // Constuctor takes two parameters.
        // Constructor is called as soon as instance of a class is declared.
        Program myObject = new Program(1,2);

        // Mehtod call using object name.
        // Tates two arguments.
        myObject.outputSum();

        System.out.println("");
        System.out.println("################### Exiting Program ################");
        System.out.println("");

    }


}
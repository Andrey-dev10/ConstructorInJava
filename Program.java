public class Program {

    // Declares variable.
    int x;
    int y;

    // Builds constructor.
    // Constructor its called as soon
    // as intance of a class is declared.
    // Sets the variable.
    public Program(int x, int y) {

        this.x = x;
        this.y = y;

    }


    // Builds method.
    // Returns the sum of variable.
    public int getSum() {

        return x + y;

    }
    
    // Builds method.
    // Takes two parameters.
    // Outputs the sum.
    public void outputSum() {

        // Function call.
        // Takes two arguments.
        // Declares variable to store sum.
        int sum = getSum();

        // Outputs to the console.
        System.out.println("The sum between " + x + " and " + y  + " is " + sum) ;


    }

}

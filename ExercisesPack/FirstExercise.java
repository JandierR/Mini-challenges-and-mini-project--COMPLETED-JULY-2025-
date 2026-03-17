package ExercisesPack;

public class FirstExercise {
    public static void main(String[] args) {
        greetTheUser("Jan");
    }
    public static void greetTheUser(String name) {//Add static if I want to use this method within its class.
                                            // Or remove static to use it into another class.
        System.out.println("Hello " + name);
    }
}

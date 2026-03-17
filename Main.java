import ExercisesPack.FirstExercise;
import ExercisesPack.FourthExercise;
import ExercisesPack.SecondExercise;
import ExercisesPack.ThirdExercise;

public class Main {
    public static void main(String[] args) {
        FirstExercise firstExercise = new FirstExercise();
        firstExercise.greetTheUser("Jan");

        SecondExercise secondExercise = new SecondExercise();
        System.out.println(secondExercise.squareANumber(10));

        ThirdExercise thirdExercise = new ThirdExercise();
        System.out.println(thirdExercise.celsiusToFahrenheit(25));

        FourthExercise fourthExercise = new FourthExercise();
        System.out.println(fourthExercise.evenOrOdd(99));



    }


}

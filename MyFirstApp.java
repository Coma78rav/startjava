import java.util.Scaner;

public class MyFirstApp {
    public static void main(String[] args) {
        Scaner console = new Scaner(System.in, "cp866");
        System.out.print("Введите, пожалуйста свое имя: ");
        String name = console.next();

        System.out.println("У какого языка програмирования слоган: ");
        System.out.print("Написано однажды, ");
        System.out.println("работает везде");

        String answer = console.next();
        if (answer.equalsIgnoreCase("Java")){
            System.out.println(name +", Вы угадвли");
        } else {
            System.out.println("Увы, но - это Java");
        }
    }
}
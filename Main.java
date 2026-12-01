import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        student stdl = new student();
        stdl.getAdmin();

        Scanner scanner = new Scanner(System.in);
        String name=scanner.nextLine();
        System.out.println(name);
    }
    
}

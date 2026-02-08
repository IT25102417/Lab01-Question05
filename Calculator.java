public class Calculator {

    public static int add(int num1, int num2){
        return num1 + num2;
    }

    public static int multiply(int num1, int num2){
        return num1 * num2;
    }

    public static int square(int num){
        return num * num;
    }

    public static void main(String[] args) {
        System.out.println(square(add(multiply(3,4),multiply(5,7))));
        System.out.println(add(square(add(4,7)),square(add(8,3))));

    }
}

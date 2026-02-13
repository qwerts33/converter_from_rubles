import java.util.Scanner;

public class Control {
    int choiceall(){
        System.out.println("1 - RUB");
        System.out.println("2 - USD");
        System.out.println("3 - EUR");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            int choice = scanner.nextInt();
            if (choice > 0 && choice < 4) {
                return choice;
            } else {
                System.out.println("Введите цифру от 1 до 3 включая");
            }
        }
    }
    int choice2(){
        System.out.println("Выбери валюту, в которую хочешь преобразовать из рубля");
        return choiceall();
    }
    void convert(int ch2){
        double usd = 77.28;
        double eur = 91.62;
        System.out.println("Введите количество денег для конвертации");
        Scanner scanner = new Scanner(System.in);
        double sum = scanner.nextDouble();
        switch (ch2){
            case 1:
                System.out.println(sum);
                break;
                case 2:
                    System.out.println(sum/usd);
                    break;
                    case 3:
                        System.out.println(sum/eur);
                        break;
                        default:
                            System.out.println(sum);

        }
    }
}

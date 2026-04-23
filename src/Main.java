//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");

        int firstFriday = 1;
        for (int c = firstFriday; c <= 31; c = c + 7) {
            System.out.println("Сегодня пятница " + c + " число. Необходимо сдать отчёт.");
        }

        System.out.println("Задание 2");

        int distance = 0;
        do {
            System.out.println("Держись!Осталось " + (42195 - distance) + " метров");
            distance = distance + 500;
        } while (distance <= 42195);
        System.out.println("Ты завершил марафон!Поздравляю!!!");

        System.out.println("Задание 2");
        int distance1 = 0;
        for (int m = 0; distance1 + 500 <= 42195; m = m + 500) {
            distance1 = distance1 + 500;
            System.out.println("Держись!Осталось " + (42195 - distance1) + " метров");
        }
        System.out.println("Ты завершил марафон");


        System.out.println("Заданеи 3");


        int moneyParking = 1000;
        int daysParking = 1;
        while (moneyParking >= 100) {
            if (daysParking % 5 == 0 && daysParking != 0) {
                daysParking++;
                continue;
            }
            daysParking++;
            moneyParking = moneyParking - 100;
            if (moneyParking < 100) {
            }
        }
        System.out.println("Осталось дней " + daysParking);


        System.out.println("Задание 3");
        for (; moneyParking >= 100; ) {
            if (daysParking % 5 == 0 && daysParking != 0) {
                daysParking++;
                continue;
            }
            daysParking++;
            moneyParking = moneyParking - 100;
            if (moneyParking < 100) {
            }
        }
        System.out.println("Осталось дней " + daysParking);


        System.out.println("Задание 4");
        int salaryX = 15000;
        int month = 0;
        int totalX = 0;
        while (true) {
            month++;
            if (month % 6 == 0) {
                totalX = totalX + totalX / 100 * 7;
            }
            totalX = totalX + salaryX;


            System.out.println("Месяц " + month + " Сумма " + totalX);
            if (totalX >= 12_000_000) {
                break;
            }
        }


        System.out.println("Задание 5");


        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            charge = charge + 2;
            if (minute % 10 == 0) {
                overheats++;
                continue;
            }
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд " + charge);
                break;
            }
        }
        System.out.println("Время зарядки составило " + minute);

        }
    }
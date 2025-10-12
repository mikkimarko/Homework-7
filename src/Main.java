//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int month = 0;
        int total = 0;
        int salary = 15000;
        int goal = 2459000;
        while (total < goal) {
            month++;
            total += salary;
            System.out.println("Месяц " + month  + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println( );

        int i = 0;
        while (i < 10) {
            i += 1;
            System.out.print( i + " ");
        }
        System.out.println( );
        for(i = 10; i >= 1; i--){
            System.out.print(i + " ");
        }

        System.out.println( );

        int population = 12000000;
        double birthRate = 17.0/1000.0;
        double deathRate = 8.0/1000.0;
        double growthRate = birthRate - deathRate;
        for(int year = 1; year <= 10; year++) {
            population += population * growthRate;
            System.out.println("Год " + year + ": численность населения составляет " + population);
        }

        System.out.println( );


        total = 0;
        month = 0;
        int firstSum = 15000;
        while (total < 12000000) {
            total += total * 0.07;
            total += firstSum;
            month++;
                System.out.println("Месяц " + month + ": сумма накоплений " + total);

        }

            System.out.println();

        total = 0;
        month = 0;
        firstSum = 15000;
        while (total < 12000000) {
            total += total * 0.07;
            total += firstSum;
            month++;
            if (month % 6 ==0) {
                System.out.println("Месяц " + month + ": сумма накоплений " + total);
            }
        }

        System.out.println();






        month = 0;
        total = 0;
        while (month <= 108){
            total += total * 0.07;
            total += firstSum;
            month++;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ": сумма накоплений " + total);
            }
        }

        System.out.println( );


        int friday = 3;
        while (friday <= 31){
            System.out.println("Сегодня пятница " + friday + "-e число. Необходимо подготовить отчет.");
            friday = friday + 7;
        }

        System.out.println( );


        int curentYear = 2025;
        int period = 79;
        int firstYear = curentYear - 200;
        int lastYear = curentYear + 100;
        int cometYear = 0;
        while (cometYear <= lastYear) {
            if(cometYear >= firstYear){
                System.out.println(cometYear);
            }
            cometYear += period;
        }


    }
}
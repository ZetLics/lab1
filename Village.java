import java.util.Scanner;

class Culture {
    private double costPerHectare;
    private double incomePerHectare;

    public void init(double cost, double income) {
        this.costPerHectare = cost;
        this.incomePerHectare = income;
    }

    public void read() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите затраты на удобрение на гектар: ");
        this.costPerHectare = scanner.nextDouble();
        System.out.print("Введите доход с одного гектара: ");
        this.incomePerHectare = scanner.nextDouble();
    }

    public void display() {
        System.out.println("Затраты на гектар: " + costPerHectare);
        System.out.println("Доход с гектара: " + incomePerHectare);
        System.out.println("Прибыль с гектара: " + calculateProfitPerHectare());
    }

    public double calculateProfitPerHectare() {
        return incomePerHectare - costPerHectare;
    }

    public double getCostPerHectare() {
        return costPerHectare;
    }

    public double getIncomePerHectare() {
        return incomePerHectare;
    }
}

class Village {
    private String villageName;
    private Culture culture1;
    private Culture culture2;
    private Culture culture3;
    private int tons1;
    private int tons2;
    private int tons3;
    private double additionalProfit;

    public void init(String name, Culture c1, Culture c2, Culture c3, 
                    int t1, int t2, int t3, double addProfit) {
        this.villageName = name;
        this.culture1 = c1;
        this.culture2 = c2;
        this.culture3 = c3;
        this.tons1 = t1;
        this.tons2 = t2;
        this.tons3 = t3;
        this.additionalProfit = addProfit;
    }

    public void read() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите название села: ");
        this.villageName = scanner.nextLine();

        System.out.println("Введите данные для первой культуры:");
        this.culture1 = new Culture();
        culture1.read();
        System.out.print("Введите тонны первой культуры: ");
        this.tons1 = scanner.nextInt();

        System.out.println("Введите данные для второй культуры:");
        this.culture2 = new Culture();
        culture2.read();
        System.out.print("Введите тонны второй культуры: ");
        this.tons2 = scanner.nextInt();

        System.out.println("Введите данные для третьей культуры:");
        this.culture3 = new Culture();
        culture3.read();
        System.out.print("Введите тонны третьей культуры: ");
        this.tons3 = scanner.nextInt();

        System.out.print("Введите дополнительную прибыль: ");
        this.additionalProfit = scanner.nextDouble();
    }

    public void display() {
        System.out.println("Село: " + villageName);
        System.out.println("Дополнительная прибыль: " + additionalProfit);
        
        System.out.println("\nКультура 1:");
        culture1.display();
        System.out.println("Тонны: " + tons1);
        System.out.println("Прибыль: " + calculateProfitForCulture(1));
        
        System.out.println("\nКультура 2:");
        culture2.display();
        System.out.println("Тонны: " + tons2);
        System.out.println("Прибыль: " + calculateProfitForCulture(2));
        
        System.out.println("\nКультура 3:");
        culture3.display();
        System.out.println("Тонны: " + tons3);
        System.out.println("Прибыль: " + calculateProfitForCulture(3));
        
        System.out.println("\nМаксимальная прибыль у культуры: " + getMostProfitableCulture());
    }

    public double calculateProfitForCulture(int cultureNumber) {
        double profitPerHectare = 0;
        int tons = 0;
        
        switch(cultureNumber) {
            case 1:
                profitPerHectare = culture1.calculateProfitPerHectare();
                tons = tons1;
                break;
            case 2:
                profitPerHectare = culture2.calculateProfitPerHectare();
                tons = tons2;
                break;
            case 3:
                profitPerHectare = culture3.calculateProfitPerHectare();
                tons = tons3;
                break;
        }
        return profitPerHectare * tons;
    }

    public int getMostProfitableCulture() {
        double profit1 = calculateProfitForCulture(1);
        double profit2 = calculateProfitForCulture(2);
        double profit3 = calculateProfitForCulture(3);
        
        if (profit1 >= profit2 && profit1 >= profit3) return 1;
        if (profit2 >= profit1 && profit2 >= profit3) return 2;
        return 3;
    }

    public static void main(String[] args) {
        Culture wheat = new Culture();
        wheat.init(1500.0, 5000.0);
        
        Culture corn = new Culture();
        corn.init(2000.0, 6000.0);
        
        Culture barley = new Culture();
        barley.init(1200.0, 4000.0);
        
        Village myVillage = new Village();
        myVillage.init("Солнечное", wheat, corn, barley, 100, 80, 120, 50000.0);
        
        System.out.println("Демонстрация работы программы:");
        System.out.println("==============================");
        myVillage.display();
        
        System.out.println("\n\nТестирование с вводом данных:");
        System.out.println("=============================");
        Village newVillage = new Village();
        newVillage.read();
        newVillage.display();
    }
}
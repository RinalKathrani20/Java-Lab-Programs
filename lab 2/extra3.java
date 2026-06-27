//15 chocolates- each costs rupees 1. you get 1 chocolate for 3 wrappers how many chocolates you can eat?
class ChocolateWrapper {
    public static void main(String[] args) {

        int money = 15;
        int wrappersNeeded = 3;

        int chocolates = money;
        int wrappers = chocolates;
        int total = chocolates;

        while (wrappers >= wrappersNeeded) {
            wrappers -= wrappersNeeded;
            total++;
            wrappers++; // wrapper from the new chocolate
        }

        System.out.println("Total chocolates you can eat = " + total);
    }
}
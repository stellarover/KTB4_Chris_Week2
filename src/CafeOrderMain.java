import java.util.Scanner;

public class CafeOrderMain {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        OrderView view = new OrderView();

        view.printTitle();

        DrinkType drinkType = selectDrinkType(in, view);
        Temperature temperature = selectTemperature(in, view, drinkType);
        Size size = selectSize(in, view);
        Option option = selectOption(in, view);

        Drink drink = new Drink(drinkType, temperature, size, option);
        Order order = new Order(drink);

        view.printOrder(order);

        System.out.println();
        System.out.println("주문이 접수되었습니다.");
        System.out.println("예상 대기 시간을 안내합니다.");

        Thread waitingTimeThread = new Thread(new WaitingTime(order));
        waitingTimeThread.start();

        in.close();
    }

    private static DrinkType selectDrinkType(Scanner in, OrderView view) {

        while (true) {

            view.printDrinkMenu();

            int menu = readInt(in);

            if (menu == 1) return DrinkType.AMERICANO;
            if (menu == 2) return DrinkType.LATTE;
            if (menu == 3) return DrinkType.ICED_TEA;

            System.out.println("잘못 입력했습니다. 1~3번 중에서 선택해주세요.");
        }
    }

    private static Temperature selectTemperature
            (Scanner in, OrderView view, DrinkType drinkType) {

        if (!drinkType.canChooseHot()) {

            System.out.println();
            System.out.println(drinkType.getName()
                    + "는 ICE만 선택 가능합니다.");

            return Temperature.ICE;
        }

        while (true) {

            view.printTemperatureMenu();

            int menu = readInt(in);

            if (menu == 1) return Temperature.HOT;
            if (menu == 2) return Temperature.ICE;

            System.out.println("잘못 입력했습니다. 1~2번 중에서 선택해주세요.");
        }
    }

    private static Size selectSize(Scanner in, OrderView view) {

        while (true) {

            view.printSizeMenu();

            int menu = readInt(in);

            if (menu == 1) return Size.SMALL;
            if (menu == 2) return Size.REGULAR;
            if (menu == 3) return Size.LARGE;

            System.out.println("잘못 입력했습니다. 1~3번 중에서 선택해주세요.");
        }
    }

    private static Option selectOption(Scanner in, OrderView view) {

        while (true) {

            view.printOptionMenu();

            int menu = readInt(in);

            if (menu == 1) return Option.SHOT;
            if (menu == 2) return Option.SYRUP;
            if (menu == 3) return Option.NONE;

            System.out.println("잘못 입력했습니다. 1~3번 중에서 선택해주세요.");
        }
    }

    private static int readInt(Scanner in) {

        while (!in.hasNextInt()) {

            System.out.println("숫자를 입력해주세요.");

            in.next();

            System.out.print("선택 : ");
        }

        return in.nextInt();
    }
}
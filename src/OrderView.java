public class OrderView {

    public void printTitle() {
        System.out.println("===== 카페 주문 =====");
    }

    public void printDrinkMenu() {
        System.out.println();
        System.out.println("음료를 선택하세요.");
        System.out.println("1. 아메리카노 / 3000원");
        System.out.println("2. 라떼 / 4000원");
        System.out.println("3. 아이스티 / 3500원");
        System.out.print("선택 : ");
    }

    public void printTemperatureMenu() {
        System.out.println();
        System.out.println("온도를 선택하세요.");
        System.out.println("1. HOT");
        System.out.println("2. ICE");
        System.out.print("선택 : ");
    }

    public void printSizeMenu() {
        System.out.println();
        System.out.println("사이즈를 선택하세요.");
        System.out.println("1. Small / +0원");
        System.out.println("2. Regular / +500원");
        System.out.println("3. Large / +1000원");
        System.out.print("선택 : ");
    }

    public void printOptionMenu() {
        System.out.println();
        System.out.println("추가 옵션을 선택하세요.");
        System.out.println("1. 샷 추가 / +500원");
        System.out.println("2. 시럽 추가 / +300원");
        System.out.println("3. 없음");
        System.out.print("선택 : ");
    }

    public void printOrder(Order order) {
        Drink drink = order.getDrink();

        System.out.println();
        System.out.println("===== 주문 내역 =====");
        System.out.println("음료 : " + drink.getName());
        System.out.println("온도 : " + drink.getTemperature().getLabel());
        System.out.println("사이즈 : " + drink.getSize().getLabel());
        System.out.println("옵션 : " + drink.getOption().getLabel());
        System.out.println("총 가격 : " + drink.getTotalPrice() + "원");
        System.out.println("예상 제조 시간 : " + drink.getMakingTime() + "분");
    }
}

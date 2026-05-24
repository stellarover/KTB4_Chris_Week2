public class WaitingTime implements Runnable {
    private final Order order;

    public WaitingTime(Order order) {
        this.order = order;
    }

    @Override
    public void run() {
        Drink drink = order.getDrink();

        System.out.println();
        System.out.println("[예상 대기 시간] "
                + drink.getMakingTime()
                + "분 정도 소요될 예정입니다.");

        try {
            Thread.sleep(drink.getMakingTime() * 1000);

            System.out.println();
            System.out.println("[알림] "
                    + drink.getName()
                    + "가 완성되었습니다.");

        } catch (InterruptedException e) {
            System.out.println("대기 시간 안내가 중단되었습니다.");
        }
    }
}
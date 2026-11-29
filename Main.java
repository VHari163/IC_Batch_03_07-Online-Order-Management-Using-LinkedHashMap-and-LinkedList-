public class Main {
    public static void main(String[] args) {

        OrderDAO dao = new OrderDAO();

        dao.getAllOrders();

        System.out.println("========== ALL ORDERS ==========");
        dao.displayAllOrders();

        System.out.println();

        System.out.println("========== PENDING ORDERS ==========");
        dao.displayPendingOrders();

        System.out.println();

        System.out.println("========== PROCESS FIRST PENDING ORDER ==========");
        dao.processFirstPendingOrder();

        System.out.println();

        System.out.println("========== REMAINING PENDING ORDERS ==========");
        dao.displayPendingOrders();

        System.out.println();

        System.out.println("========== INSERT NEW ORDER ==========");
        Order o = new Order(106, "Suresh", "Headphones", 2500, "Pending");
        dao.insertOrder(o);

        System.out.println();

        System.out.println("========== DELETE ORDER ==========");
        dao.deleteOrder(105);

        System.out.println();

        System.out.println("========== FINAL ALL ORDERS ==========");
        dao.displayAllOrders();

        System.out.println();

        System.out.println("========== FINAL PENDING ORDERS ==========");
        dao.displayPendingOrders();

        System.out.println();

        dao.displayOrderCount();
    }
}
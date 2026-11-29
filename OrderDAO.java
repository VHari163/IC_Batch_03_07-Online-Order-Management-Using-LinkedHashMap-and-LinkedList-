import java.sql.*;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class OrderDAO {

    private LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
    private LinkedList<Order> pendingOrders = new LinkedList<>();

    public void getAllOrders() {
        String sql = "SELECT * FROM orders";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            orders.clear();
            pendingOrders.clear();

            while (rs.next()) {
                Order o = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orders.put(o.getOrderId(), o);

                if (o.getOrderStatus().equalsIgnoreCase("Pending")) {
                    pendingOrders.add(o);
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayAllOrders() {
        System.out.println("Order ID | Customer | Product | Amount | Status");

        for (Map.Entry<Integer, Order> entry : orders.entrySet()) {
            entry.getValue().displayOrder();
        }
    }

    public void displayPendingOrders() {
        System.out.println("Pending Orders:");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders");
            return;
        }

        for (Order o : pendingOrders) {
            o.displayOrder();
        }
    }

    public void insertOrder(Order o) {
        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, o.getOrderId());
            ps.setString(2, o.getCustomerName());
            ps.setString(3, o.getProductName());
            ps.setDouble(4, o.getTotalAmount());
            ps.setString(5, o.getOrderStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                orders.put(o.getOrderId(), o);

                if (o.getOrderStatus().equalsIgnoreCase("Pending")) {
                    pendingOrders.add(o);
                }

                System.out.println("Order inserted successfully");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void processFirstPendingOrder() {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders to process");
            return;
        }

        Order o = pendingOrders.getFirst();

        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Completed");
            ps.setInt(2, o.getOrderId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                o.setOrderStatus("Completed");
                pendingOrders.removeFirst();

                System.out.println("Order processed successfully:");
                o.displayOrder();
            } else {
                System.out.println("Order not found in database");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteOrder(int orderId) {
        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                orders.remove(orderId);
                pendingOrders.removeIf(o -> o.getOrderId() == orderId);

                System.out.println("Order deleted successfully");
            } else {
                System.out.println("Order not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayOrderCount() {
        System.out.println("Total Orders: " + orders.size());
    }
}
package ra.edu.ptit_cntt2_it210_session14_ex1.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it210_session14_ex1.model.entity.Order;
import ra.edu.ptit_cntt2_it210_session14_ex1.model.entity.Wallet;

@Repository
public class PaymentRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            Order order = session.find(Order.class, orderId);
            if (order != null) {
                order.setStatus("PAID");
                session.merge(order);
            }

            if (true) {
                throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
            }

            Wallet wallet = session.find(Wallet.class, walletId);
            wallet.setBalance(wallet.getBalance() - totalAmount);
            session.merge(wallet);

            session.getTransaction().commit();
            System.out.println("Thanh toán thành công");

        } catch (Exception e) {
            session.getTransaction().rollback();
            System.out.println("Lỗi hệ thống: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}

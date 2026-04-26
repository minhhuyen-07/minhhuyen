package bank_system;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

class BankSystemTest {
    private Bank bank;

    @BeforeEach
    void setUp() {
        bank = new Bank();
    }

    @Test
    void testReadCustomerAndDeposit() {
        String data = "Nguyen Van A 123456789\n10000001 CHECKING 1000.00";
        InputStream is = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

        bank.readCustomerList(is);

        assertEquals(1, bank.getCustomerList().size());
        Account acc = bank.getCustomerList().get(0).getAccountList().get(0);

        // Kiểm tra nạp tiền
        acc.deposit(500.0);
        assertEquals(1500.0, acc.getBalance());

        // Kiểm tra lịch sử giao dịch không rỗng
        assertFalse(acc.getTransactionList().isEmpty());
    }

    @Test
    void testWithdrawInsufficientFunds() {
        SavingsAccount savings = new SavingsAccount(10000002, 6000.0);
        // Thử rút quá số dư tối thiểu
        savings.withdraw(2000.0);

        // Số dư không đổi vì giao dịch thất bại
        assertEquals(6000.0, savings.getBalance());
    }
}

package bank_system;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Quản lý danh sách khách hàng và các thao tác liên quan.
 */
public class Bank {
    private static final Logger logger = LoggerFactory.getLogger(Bank.class);
    private List<Customer> customerList;

    public Bank() {
        this.customerList = new ArrayList<>();
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    /**
     * Gán danh sách khách hàng mới.
     *
     * @param customerList Danh sách khách hàng.
     */
    public void setCustomerList(List<Customer> customerList) {
        if (customerList == null) {
            this.customerList = new ArrayList<>();
        } else {
            this.customerList = customerList;
        }
    }

    /**
     * Đọc danh sách khách hàng từ InputStream.
     *
     * @param inputStream Luồng đầu vào chứa dữ liệu.
     */
    public void readCustomerList(InputStream inputStream) {
        logger.debug("Bắt đầu đọc dữ liệu khách hàng từ InputStream...");
        if (inputStream == null) {
            logger.warn("InputStream rỗng, hủy bỏ việc đọc dữ liệu.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            Customer current = null;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                current = processLine(line, current);
            }
        } catch (IOException e) {
            logger.error("Lỗi đọc luồng dữ liệu: {}", e.getMessage(), e);
        }
    }

    // Tách phương thức (Extract Method) để giảm nested-if và làm code gọn gàng, tuân thủ độ dài hàm
    private Customer processLine(String line, Customer current) {
        int lastSpaceIndex = line.lastIndexOf(' ');
        if (lastSpaceIndex <= 0) {
            return current;
        }

        String token = line.substring(lastSpaceIndex + 1).trim();
        if (token.matches("\\d{9}")) {
            String name = line.substring(0, lastSpaceIndex).trim();
            Customer newCustomer = new Customer(Long.parseLong(token), name);
            customerList.add(newCustomer);
            logger.info("Thêm khách hàng mới thành công: {}", name);
            return newCustomer;
        }

        if (current != null) {
            String[] parts = line.split("\\s+");
            if (parts.length >= 3) {
                long num = Long.parseLong(parts[0]);
                double bal = Double.parseDouble(parts[2]);
                if (Account.CHECKING_TYPE.equals(parts[1])) {
                    current.addAccount(new CheckingAccount(num, bal));
                } else if (Account.SAVINGS_TYPE.equals(parts[1])) {
                    current.addAccount(new SavingsAccount(num, bal));
                }
            }
        }
        return current;
    }

    public String getCustomersInfoByIdOrder() {
        customerList.sort(Comparator.comparingLong(Customer::getIdNumber));

        StringBuilder res = new StringBuilder();
        for (int i = 0; i < customerList.size(); i++) {
            res.append(customerList.get(i).getCustomerInfo());
            if (i < customerList.size() - 1) {
                res.append("\n");
            }
        }
        return res.toString();
    }

    public String getCustomersInfoByNameOrder() {
        List<Customer> copy = new ArrayList<>(customerList);
        copy.sort((c1, c2) -> {
            int res = c1.getFullName().compareTo(c2.getFullName());
            return res != 0 ? res : Long.compare(c1.getIdNumber(), c2.getIdNumber());
        });

        StringBuilder sb = new StringBuilder();
        for (Customer c : copy) {
            sb.append(c.getCustomerInfo()).append("\n");
        }
        return sb.toString().trim();
    }
}
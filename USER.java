package FinalTEST;

// User.java - 外卖用户类
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class USER {
    // 用户属性
    private String userId;          // 用户ID
    private String username;        // 用户名
    private String password;        // 密码
    private String phone;           // 手机号
    private String email;           // 邮箱
    private String address;         // 配送地址
    private double balance;         // 账户余额
    private Date registerTime;      // 注册时间
    private int totalOrders;        // 总订单数


    // 无参构造方法
    public USER() {
        this.registerTime = new Date();
        this.balance = 0.0;
        this.totalOrders = 0;
    }

    // 带参数的构造方法
    public USER(String username, String password, String phone, String address) {
        this();
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.userId = generateUserId();
    }

    // 生成用户ID
    private String generateUserId() {
        return "U" + System.currentTimeMillis() % 10000;
    }

    // 充值方法
    public boolean recharge(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("充值成功！当前余额：" + this.balance);
            return true;
        }
        System.out.println("充值金额必须大于0");
        return false;
    }

    // 消费方法（下单）
    public boolean consume(double amount) {
        if (amount <= 0) {
            System.out.println("消费金额必须大于0");
            return false;
        }

        if (balance >= amount) {
            balance -= amount;
            totalOrders++;

            System.out.println("消费成功！当前余额：" + balance);
            return true;
        } else {
            System.out.println("余额不足！当前余额：" + balance + "，需要：" + amount);
            return false;
        }
    }


    // 修改地址
    public void updateAddress(String newAddress) {
        this.address = newAddress;
        System.out.println("地址更新成功！新地址：" + newAddress);
    }

    // 修改密码
    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            if (newPassword.length() >= 6) {
                this.password = newPassword;
                System.out.println("密码修改成功！");
                return true;
            } else {
                System.out.println("新密码长度必须至少6位");
            }
        } else {
            System.out.println("原密码错误！");
        }
        return false;
    }

    // 显示用户信息
    public void displayUserInfo() {
        System.out.println("========== 用户信息 ==========");
        System.out.println("用户ID：" + userId);
        System.out.println("用户名：" + username);
        System.out.println("手机号：" + phone);
        System.out.println("邮箱：" + (email != null ? email : "未设置"));
        System.out.println("配送地址：" + address);
        System.out.println("账户余额：" + balance);
        System.out.println("总订单数：" + totalOrders);
        System.out.println("注册时间：" + registerTime);
        System.out.println("============================");
    }

    // Getter 和 Setter 方法
    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getBalance() {
        return balance;
    }

    public Date getRegisterTime() {
        return registerTime;
    }

    public int getTotalOrders() {
        return totalOrders;
    }


    // 验证密码
    public boolean verifyPassword(String password) {
        return this.password.equals(password);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", balance=" + balance +
                ", totalOrders=" + totalOrders +
                '}';
    }
}
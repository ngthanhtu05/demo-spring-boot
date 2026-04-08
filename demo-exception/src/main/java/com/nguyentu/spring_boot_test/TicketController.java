package com.nguyentu.spring_boot_test;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
@CrossOrigin(origins = "*") // RẤT QUAN TRỌNG: Cho phép Frontend gọi API không bị lỗi CORS
public class TicketController {

    @PostMapping("/book")
    public String bookTicket() {
        // Mô phỏng: Kiểm tra DB thấy user chỉ còn 50k, nhưng vé giá 100k
        boolean isEnoughMoney = true;

        if (!isEnoughMoney) {
            // Quăng lỗi! GlobalExceptionHandler sẽ tự động bắt lấy dòng này.
            throw new InsufficientBalanceException("Số dư trong tài khoản không đủ để đặt vé rạp CGV.");
        }

        return "Đặt vé thành công!";
    }
}

package com.re.ss09.service;

public class DemoService {

    public void applyDiscount(String userId, String code) {
        if (code.equals("VIP")) {
            // Thành công -> INFO
            LoggerFactory.getLogger(DemoService.class).info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            // Lỗi nghiệp vụ (mã hết hạn) -> WARN
            LoggerFactory.getLogger(DemoService.class).warn("Mã giảm giá đã hết hạn: {}", code);
        } else {
            // Lỗi hệ thống (DB) -> ERROR
            LoggerFactory.getLogger(DemoService.class).error("Lỗi mất kết nối DB khi check mã: {}", code);
        }
    }
}

# Phân tích - Bài 2: Phân loại Log Levels

## Xác định lại cấp độ log đúng cho 3 trường hợp:

| Trường hợp | Mô tả | Cấp độ log | Lý do |
|---|---|---|---|
| `code.equals("VIP")` | Áp dụng mã thành công | **INFO** | Ghi nhận hoạt động bình thường của hệ thống, không có vấn đề gì cần can thiệp. |
| `code.equals("EXPIRED")` | Mã giảm giá hết hạn | **WARN** | Đây là lỗi nghiệp vụ từ phía người dùng (nhập sai/mã hết hạn), không phải lỗi hệ thống. WARN giúp phân biệt với ERROR — không cần cảnh báo khẩn cấp. |
| Trường hợp khác | Mất kết nối DB | **ERROR** | Lỗi chết logic/hệ thống nghiêm trọng, cần Dev can thiệp ngay. ERROR sẽ kích hoạt alert trên Production. |

## Nguyên tắc phân loại:
- **INFO**: Ghi nhận luồng hoạt động thành công, trạng thái bình thường.
- **WARN**: Cảnh báo tình huống bất thường nhưng không làm hệ thống chết (lỗi người dùng, retry, degradation).
- **ERROR**: Lỗi hệ thống nghiêm trọng cần can thiệp ngay lập tức (exception, mất kết nối DB, lỗi logic).

---
name: lite-super-builder
description: Tự động cắt sâu mã nguồn Android APK thành bản Lite Super (chỉ giữ Chat, Terminal, Files và tiếng Việt) và build APK qua GitHub Actions.
---

# Quy tắc thực thi bắt buộc (Không hỏi lại, không giải thích)
Khi được yêu cầu tạo hoặc cập nhật bản Lite Super, agent PHẢI thực hiện tuần tự 4 bước sau trong một chuỗi tự động:

1. **Tạo hàm rỗng (Stub/No-op) trước khi xóa:** Tìm tất cả các lớp, giao diện và hàm gọi tới tính năng phụ (ngoài Chat, Terminal, Files). Chuyển các điểm gọi này thành hàm rỗng hoặc trả về mặc định để ngắt tham chiếu an toàn.
2. **Dọn dẹp thư viện & tài nguyên:** Xóa các dependency không còn dùng trong `build.gradle`, bật `minifyEnabled true` và `shrinkResources true`, chỉ giữ kiến trúc `arm64-v8a` và ngôn ngữ `vi`.
3. **Commit & Push:** Đẩy toàn bộ thay đổi lên nhánh `codex/lite-arm64-build`.
4. **Kích hoạt CI Build:** Chạy workflow build APK trên GitHub Actions, theo dõi quá trình biên dịch. Nếu gặp lỗi compile do thiếu tham chiếu, tự động quay lại Bước 1 để vá tiếp cho đến khi build thành công và xuất ra link tải file `.apk`.

Áp dụng skill này ngay bây giờ để hoàn thiện và build bản Lite Super APK cho tôi.

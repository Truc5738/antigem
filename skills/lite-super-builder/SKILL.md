---
name: lite-super-builder
description: Tự động cắt sâu mã nguồn Android APK thành bản Lite Super (giữ Chat, mini apps, menu đẹp, Termux, MCP, skills, plugins, cài đặt giao diện, lệnh gạch chéo, tiếng Việt, sao lưu/khôi phục dữ liệu) và build APK qua GitHub Actions.
---

# Quy tắc thực thi bắt buộc (Không hỏi lại, không giải thích)
Khi được yêu cầu tạo hoặc cập nhật bản Lite Super, agent PHẢI thực hiện tuần tự 4 bước sau trong một chuỗi tự động:

1. **Giữ đúng tính năng cốt lõi & Tạo hàm rỗng (Stub/No-op) phần thừa:**
   - **BẮT BUỘC GIỮ LẠI VÀ HIỂN THỊ:** Chat, Extensions (mini apps, MCP, skills, plugins), menu đẹp, Termux, cài đặt giao diện, lệnh gạch chéo (`/`), tiếng Việt, sao lưu và khôi phục dữ liệu.
   - **CẮT BỎ HOÀN TOÀN:** Tất cả các tính năng phụ còn lại ngoài danh sách trên. Tạo hàm rỗng (stub/no-op) cho các điểm gọi để ngắt tham chiếu an toàn trước khi xóa code.
2. **Dọn dẹp thư viện & tài nguyên:** Xóa các dependency không còn dùng trong `build.gradle`, bật `minifyEnabled true` và `shrinkResources true`, chỉ giữ kiến trúc `arm64-v8a` và ngôn ngữ `vi`.
3. **Commit & Push:** Đẩy toàn bộ thay đổi lên nhánh `codex/lite-arm64-build`.
4. **Kích hoạt CI Build:** Chạy workflow build APK trên GitHub Actions, theo dõi quá trình biên dịch. Nếu gặp lỗi compile do thiếu tham chiếu, tự động quay lại Bước 1 để vá tiếp cho đến khi build thành công và xuất ra link tải file `.apk`.

Áp dụng quy tắc mới này ngay bây giờ cho nhánh `codex/lite-arm64-build` và gửi link tải file APK hoàn chỉnh cho tôi.

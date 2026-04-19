
if (guestName == null) không bao giờ chạy vì Spring đã chặn từ trước.

Mặc định @CookieValue là required = true, nên nếu request không có cookie guest_name:

→ Spring ném lỗi ngay (400)
→ Method không được gọi
→ code bên trong không chạy
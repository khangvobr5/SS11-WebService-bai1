Phần 1 - Phân tích logic lỗi trong mã nguồn cũ
Dựa trên quy tắc nghiệp vụ, mã nguồn ban đầu của hệ thống đang gặp phải hai lỗi logic nghiêm trọng dẫn đến việc tính toán sai chi phí:

1. Lỗi tính phí cân nặng đối với số lẻ (Math.floor)
   Quy tắc nghiệp vụ: Mỗi kg tiếp theo (hoặc phân số của kg) tính thêm 10.000 VND. Điều này có nghĩa là bất kỳ phần dư lẻ nào (ví dụ: 0.1kg, 0.5kg) đều phải được làm tròn lên thành 1kg để tính tiền.

Lỗi trong code: Hệ thống đang dùng Math.floor(weightKg - 1).

Hệ quả: Khi đơn hàng nặng 1.5kg, hiệu số 1.5 - 1 = 0.5. Hàm Math.floor(0.5) sẽ làm tròn xuống thành 0. Kết quả là khách hàng không bị tính tiền cho 0.5kg lẻ này, khiến weightFee vẫn chỉ là 50.000 VND thay vì đúng phải là 60.000 VND.

2. Lỗi tính phí khoảng cách lũy tiến và điểm biên
   Quy tắc nghiệp vụ: Khoảng cách dưới 10km không tính thêm phí. Điều này đồng nghĩa với việc 10km đầu tiên hoàn toàn miễn phí, phí khoảng cách chỉ bắt đầu áp dụng từ km thứ 10 trở đi theo dạng lũy tiến (từng phần).

Lỗi trong code: Trong block else if (distanceKm < 50), hệ thống lấy toàn bộ khoảng cách nhân thẳng với đơn giá: distanceKm * 5000.

Hệ quả: * Hệ thống đã tính tiền luôn cả 10km đầu (vốn được miễn phí). Ví dụ với 49km, code cũ tính 49 * 5000 = 245.000 VND, trong khi đúng ra phải là (49 - 10) * 5000 = 195.000 VND.

Tệ hơn, tại điểm biên 50km, code nhảy vào block else và tính 50 * 4000 = 200.000 VND. Sự nhảy bậc sai quy trình này tạo ra một lỗ hổng logic kỳ lạ: Đi 49km (245.000 VND) lại đắt hơn đi hẳn 50km (200.000 VND).
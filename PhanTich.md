Phần 1 – Lý thuyết
So sánh @PathVariable và @RequestParam
        Tiêu chí	        @PathVariable	                    @RequestParam
    Vị trí trên URL	    Nằm trong path URL	                Nằm sau dấu ?
    Mục đích	        Định danh tài nguyên cụ thể	        Lọc, tìm kiếm, phân trang
    RESTful	            Chuẩn RESTful cho resource	        Thường dùng cho filter/search
    Ví dụ	            /movies/M001	                    /movies?genre=Sci-Fi

Khi nào dùng @PathVariable?
Dùng khi cần truy cập một tài nguyên cụ thể.

Ví dụ:
GET /api/v1/movies/M001
M001 là ID của bộ phim.

Ý nghĩa:
URL đang đại diện cho một resource cụ thể
Movie có ID là M001
Đây là thiết kế RESTful chuẩn.

Khi nào dùng @RequestParam?
Dùng cho:
lọc dữ liệu
tìm kiếm
sắp xếp
phân trang

Ví dụ:
GET /api/v1/movies?genre=Sci-Fi
genre=Sci-Fi là điều kiện lọc.

Vì sao không nên hoán đổi?
Sai nếu dùng @RequestParam cho ID

Ví dụ:
GET /movies?id=M001

vẫn chạy được nhưng không RESTful bằng:
GET /movies/M001
vì ID là định danh tài nguyên, nên nên đặt trong path.
Sai nếu dùng @PathVariable cho filter

Ví dụ:
GET /movies/Sci-Fi

Spring không biết:
đây là genre
hay movieId
URL bị mơ hồ.
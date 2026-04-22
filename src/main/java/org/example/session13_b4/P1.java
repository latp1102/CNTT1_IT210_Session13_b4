package org.example.session13_b4;

public class P1 {
    //1. So sánh HQL và Native Query
    // Tiêu chí      |	Native SQL	  |HQL (Hibernate Query Language)
    // Làm việc với  |  Bảng Database |Entity Object Java
    // Phụ thuộc DB  |  Cao 	      |Thấp
    // Đổi tên cột DB|  Dễ lỗi code	  |Không ảnh hưởng
    // ORM           |	Không	      |Có
    // Portability   |	Kém	          |Cao
    // SQL Injection |	Dễ xảy ra	  |Hạn chế khi dùng parameter

    // HQL ko truy vấn bảng
    // HQL chỉ truy vấn Entity
    // HQL giúp:
    // giảm phụ thuộc Database
    // tăng tính bảo trì hệ thống
    // an toàn trước SQL Injection
    // tận dụng ORM Hibernate
}

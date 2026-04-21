package re.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JwaSs12Hw1Application {

    public static void main(String[] args) {
        SpringApplication.run(JwaSs12Hw1Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
//spring-boot-starter-web được gọi là “Starter” vì nó là một gói dependency tổng hợp
// do Spring Boot cung cấp nhằm giúp lập trình viên nhanh chóng khởi tạo ứng dụng Web mà không cần phải cấu hình phức tạp.
//
//Thay vì phải tự khai báo từng thư viện riêng lẻ, Starter này đã tích hợp sẵn các thành phần cần thiết
// cho một ứng dụng Web, bao gồm Spring MVC để xử lý request/response, thư viện Jackson để chuyển đổi dữ liệu JSON,
// hệ thống logging như SLF4J và Logback, cũng như đặc biệt là Embedded Tomcat để chạy ứng dụng mà không cần cài đặt server bên ngoài.
//
//Nhờ đó, lập trình viên không cần phải thêm thủ công các dependency như spring-web, spring-webmvc, tomcat-embed-core,
// jackson-databind hay các thư viện logging. Tất cả đã được cấu hình sẵn và hoạt động đồng bộ với nhau.
//
//Điều này thể hiện rõ ưu điểm của Spring Boot là cơ chế Auto-configuration, giúp tự động cấu hình ứng dụng dựa trên các dependency
// có trong project. Kết hợp với Starter, Spring Boot giúp giảm đáng kể thời gian thiết lập ban đầu,
// loại bỏ cấu hình XML phức tạp và cho phép ứng dụng có thể chạy ngay chỉ với một vài dòng cấu hình cơ bản.

}

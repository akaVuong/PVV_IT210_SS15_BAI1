package org.example.java_web_session15_bai1;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Tìm kiếm sản phẩm theo danh mục và giá
    List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);
}

//Phân tích sai sót

//Method hiện tại:
//List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);

// Sai sót 1: Sai điều kiện giá
//LessThan = < maxPrice
//yêu cầu: ≤ maxPrice
//=> bị thiếu sản phẩm có giá đúng bằng maxPrice

// Sai sót 2: Thiếu điều kiện tồn kho
//yêu cầu: stockQuantity > 0
//Nhưng query không hề lọc stock
//=> trả về cả sản phẩm hết hàng
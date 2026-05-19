package org.example.session04.bt4;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private List<Product> productList = new ArrayList<>();

    public ProductController() {
        productList.add(new Product("P001", "Laptop Dell XPS", 1500.0, 10));
        productList.add(new Product("P002", "iPhone 15 Pro", 1200.0, 25));
        productList.add(new Product("P003", "Sony WH-1000XM5", 350.0, 50));
    }

    // PUT: Cập nhật toàn bộ thông tin sản phẩm
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody Product updatedProduct) {
        Optional<Product> productOptional = productList.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (productOptional.isPresent()) {
            Product existingProduct = productOptional.get();
            existingProduct.setProductName(updatedProduct.getProductName());
            existingProduct.setPrice(updatedProduct.getPrice());
            existingProduct.setStock(updatedProduct.getStock());
            return ResponseEntity.ok(existingProduct);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm với ID: " + productId);
        }
    }

    // DELETE: Xóa sản phẩm theo ID
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {
        boolean removed = productList.removeIf(p -> p.getProductId().equalsIgnoreCase(productId));

        if (removed) {
            return ResponseEntity.ok("Xác nhận: Đã xóa thành công sản phẩm có ID: " + productId);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm với ID để xóa: " + productId);
        }
    }
}

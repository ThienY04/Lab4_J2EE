package com.example.Lab4.service;

import com.example.Lab4.model.Category;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    private List<Category> listCategory = new ArrayList<>();

    // Thêm dữ liệu mẫu để khi chạy lên có danh mục để chọn
    public CategoryService() {
        listCategory.add(new Category(1, "Điện thoại"));
        listCategory.add(new Category(2, "Laptop"));
        listCategory.add(new Category(3, "Máy tính bảng"));
    }

    // Hàm getAll mà bạn đang bị báo lỗi thiếu
    public List<Category> getAll() {
        return listCategory;
    }

    // Hàm get để lấy category theo ID (dùng khi Create/Edit)
    public Category get(int id) {
        return listCategory.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
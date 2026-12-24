package com.bandage.ecommerce.config;

import com.bandage.ecommerce.entity.Category;
import com.bandage.ecommerce.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) {
            return;
        }

        List<Category> categories = List.of(
                new Category(null, "k:tisort", "Tişört", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_tişört.jpg", 4.2, "k"),
                new Category(null, "k:ayakkabi", "Ayakkabı", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_ayakkabı.jpg", 4.9, "k"),
                new Category(null, "k:ceket", "Ceket", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_ceket.jpg", 3.8, "k"),
                new Category(null, "k:elbise", "Elbise", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_elbise.jpg", 4.1, "k"),
                new Category(null, "k:etek", "Etek", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_etek.jpg", 3.9, "k"),
                new Category(null, "k:gomlek", "Gömlek", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_gömlek.jpg", 3.1, "k"),
                new Category(null, "k:kazak", "Kazak", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_kazak.jpg", 2.9, "k"),
                new Category(null, "k:pantalon", "Pantalon", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_kadın_pantalon.jpg", 3.8, "k"),
                new Category(null, "e:ayakkabı", "Ayakkabı", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_erkek_ayakkabı.jpg", 4.6, "e"),
                new Category(null, "e:ceket", "Ceket", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_erkek_ceket.jpg", 4.1, "e"),
                new Category(null, "e:gomlek", "Gömlek", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_erkek_gömlek.jpg", 3.9, "e"),
                new Category(null, "e:kazak", "Kazak", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_erkek_kazak.jpg", 3.2, "e"),
                new Category(null, "e:pantalon", "Pantalon", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_erkek_pantalon.jpg", 3.5, "e"),
                new Category(null, "e:tisort", "Tişört", "https://workintech-fe-ecommerce.onrender.com/assets/category-img/category_erkek_tişört.jpg", 4.3, "e")
        );

        categoryRepository.saveAll(categories);
    }
}
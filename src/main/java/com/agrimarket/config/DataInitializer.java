package com.agrimarket.config;

import com.agrimarket.model.*;
import com.agrimarket.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Data initializer that seeds the database with sample categories, products,
 * and an admin account on first startup.
 */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Only seed if database is empty
        if (categoryRepository.count() > 0) {
            return;
        }

        System.out.println("🌱 Seeding database with sample data...");

        // ============ Create Categories ============
        Category seeds = categoryRepository.save(Category.builder()
                .name("Seeds")
                .description("High-quality seeds for various crops including vegetables, fruits, and grains")
                .imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400")
                .build());

        Category fertilizers = categoryRepository.save(Category.builder()
                .name("Fertilizers")
                .description("Organic and chemical fertilizers for optimal plant growth")
                .imageUrl("https://images.unsplash.com/photo-1592419044706-39796d40f98c?w=400")
                .build());

        Category tools = categoryRepository.save(Category.builder()
                .name("Tools & Equipment")
                .description("Essential farming tools and modern agricultural equipment")
                .imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400")
                .build());

        Category pesticides = categoryRepository.save(Category.builder()
                .name("Pesticides")
                .description("Safe and effective pest control solutions for crops")
                .imageUrl("https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=400")
                .build());

        Category irrigation = categoryRepository.save(Category.builder()
                .name("Irrigation")
                .description("Drip irrigation systems, sprinklers, and water management solutions")
                .imageUrl("https://images.unsplash.com/photo-1625246333195-78d9c38ad449?w=400")
                .build());

        Category organic = categoryRepository.save(Category.builder()
                .name("Organic Products")
                .description("100% organic farming products for sustainable agriculture")
                .imageUrl("https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=400")
                .build());

        // ============ Create Products ============
        List<Product> products = List.of(
            // Seeds
            Product.builder().name("Premium Wheat Seeds (5 kg)").description("High-yield premium wheat seeds suitable for Rabi season. Disease-resistant variety with excellent germination rate.").price(new BigDecimal("450.00")).stockQuantity(100).unit("packet").brand("AgriGold").category(seeds).imageUrl("https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=400").rating(4.5).build(),
            Product.builder().name("Hybrid Tomato Seeds").description("F1 hybrid tomato seeds producing large, juicy tomatoes. Ideal for both greenhouse and open field cultivation.").price(new BigDecimal("120.00")).stockQuantity(200).unit("packet").brand("SeedMaster").category(seeds).imageUrl("https://images.unsplash.com/photo-1592841200221-a6898f307baa?w=400").rating(4.3).build(),
            Product.builder().name("Organic Rice Seeds (10 kg)").description("Traditional basmati rice seeds grown organically. Premium quality with aromatic grains.").price(new BigDecimal("850.00")).stockQuantity(75).unit("packet").brand("PureGrow").category(seeds).imageUrl("https://images.unsplash.com/photo-1586201375761-83865001e31c?w=400").rating(4.7).build(),
            Product.builder().name("Sunflower Seeds Pack").description("High oil content sunflower seeds for commercial farming. Drought-tolerant variety.").price(new BigDecimal("350.00")).stockQuantity(120).unit("packet").brand("SunCrop").category(seeds).imageUrl("https://images.unsplash.com/photo-1597848212624-a19eb35e2651?w=400").rating(4.2).build(),

            // Fertilizers
            Product.builder().name("NPK Fertilizer (50 kg)").description("Balanced NPK 20-20-20 formula for all-purpose crop nutrition. Suitable for a wide range of crops.").price(new BigDecimal("1200.00")).stockQuantity(50).unit("bag").brand("NutriCrop").category(fertilizers).imageUrl("https://images.unsplash.com/photo-1592419044706-39796d40f98c?w=400").rating(4.6).build(),
            Product.builder().name("Urea Fertilizer (45 kg)").description("High nitrogen content urea for promoting vegetative growth. Essential for leafy crops.").price(new BigDecimal("800.00")).stockQuantity(80).unit("bag").brand("FertMax").category(fertilizers).imageUrl("https://images.unsplash.com/photo-1592419044706-39796d40f98c?w=400").rating(4.4).build(),
            Product.builder().name("Organic Vermicompost (25 kg)").description("Premium quality vermicompost made from earthworm castings. Enriches soil with nutrients and beneficial microorganisms.").price(new BigDecimal("350.00")).stockQuantity(150).unit("bag").brand("EarthRich").category(fertilizers).imageUrl("https://images.unsplash.com/photo-1592419044706-39796d40f98c?w=400").rating(4.8).build(),

            // Tools
            Product.builder().name("Garden Spade Set").description("Heavy-duty stainless steel garden spade set with ergonomic handles. Includes 3 different sizes.").price(new BigDecimal("650.00")).stockQuantity(40).unit("set").brand("FarmTool").category(tools).imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400").rating(4.3).build(),
            Product.builder().name("Pruning Shears Professional").description("Professional-grade pruning shears with titanium-coated blades. Perfect for trimming and shaping plants.").price(new BigDecimal("480.00")).stockQuantity(60).unit("piece").brand("CutPro").category(tools).imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400").rating(4.5).build(),
            Product.builder().name("Battery Sprayer (16L)").description("Rechargeable battery-powered knapsack sprayer. 16-liter capacity with adjustable nozzle.").price(new BigDecimal("2800.00")).stockQuantity(25).unit("piece").brand("SprayMaster").category(tools).imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400").rating(4.6).build(),

            // Pesticides
            Product.builder().name("Neem Oil Pesticide (1L)").description("100% organic neem oil-based pesticide. Safe for beneficial insects while controlling common pests.").price(new BigDecimal("280.00")).stockQuantity(100).unit("litre").brand("GreenShield").category(pesticides).imageUrl("https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=400").rating(4.4).build(),
            Product.builder().name("Fungicide Spray (500ml)").description("Broad-spectrum fungicide for protecting crops from fungal diseases including blight and mildew.").price(new BigDecimal("450.00")).stockQuantity(90).unit("bottle").brand("FungiCure").category(pesticides).imageUrl("https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=400").rating(4.2).build(),

            // Irrigation
            Product.builder().name("Drip Irrigation Kit (1 Acre)").description("Complete drip irrigation system for 1 acre. Includes mainline, laterals, drippers, and fittings.").price(new BigDecimal("15000.00")).stockQuantity(15).unit("kit").brand("AquaDrip").category(irrigation).imageUrl("https://images.unsplash.com/photo-1625246333195-78d9c38ad449?w=400").rating(4.7).build(),
            Product.builder().name("Garden Sprinkler System").description("Adjustable 360-degree rotating sprinkler. Covers up to 30-foot radius.").price(new BigDecimal("550.00")).stockQuantity(45).unit("piece").brand("RainMaker").category(irrigation).imageUrl("https://images.unsplash.com/photo-1625246333195-78d9c38ad449?w=400").rating(4.3).build(),

            // Organic
            Product.builder().name("Bio Fertilizer (5 kg)").description("Microbial bio-fertilizer containing beneficial bacteria. Promotes natural nutrient uptake by plants.").price(new BigDecimal("420.00")).stockQuantity(70).unit("packet").brand("BioGrow").category(organic).imageUrl("https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=400").rating(4.5).build(),
            Product.builder().name("Organic Mulch (20 kg)").description("Natural wood bark mulch for moisture retention and weed control. Decomposes to add organic matter.").price(new BigDecimal("300.00")).stockQuantity(60).unit("bag").brand("NatureMulch").category(organic).imageUrl("https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=400").rating(4.6).build()
        );

        productRepository.saveAll(products);

        // ============ Create Admin User ============
        if (!userRepository.existsByEmail("admin@agrimarket.com")) {
            userRepository.save(User.builder()
                    .fullName("Admin User")
                    .email("admin@agrimarket.com")
                    .password(passwordEncoder.encode("admin123"))
                    .phone("9999999999")
                    .address("AgriMarket HQ, Bangalore")
                    .role(User.Role.ADMIN)
                    .build());
        }

        // ============ Create Demo Customer ============
        if (!userRepository.existsByEmail("customer@demo.com")) {
            userRepository.save(User.builder()
                    .fullName("Demo Customer")
                    .email("customer@demo.com")
                    .password(passwordEncoder.encode("customer123"))
                    .phone("8888888888")
                    .address("123 Farm Road, Village")
                    .role(User.Role.CUSTOMER)
                    .build());
        }

        System.out.println("✅ Database seeded successfully!");
        System.out.println("📧 Admin: admin@agrimarket.com / admin123");
        System.out.println("📧 Customer: customer@demo.com / customer123");
    }
}

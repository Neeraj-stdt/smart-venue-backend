package com.example.smart_venue_backend.config;

import com.example.smart_venue_backend.entities.User;
import com.example.smart_venue_backend.entities.Venue;
import com.example.smart_venue_backend.repositories.UserRepository;
import com.example.smart_venue_backend.repositories.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepo, VenueRepository venueRepo) {
        return args -> {
            // 1. Create Default Admin if not exists
            if (userRepo.findByEmail("admin@gehu.edu").isEmpty()) {
                User admin = new User();
                admin.setName("System Admin");
                admin.setEmail("admin@gehu.edu");
                admin.setPassword("admin123"); // Note: We will add hashing later!
                admin.setRole("ADMIN");
                userRepo.save(admin);
                System.out.println("✅ Default Admin Created: admin@gehu.edu");
            }

            // 2. Create Default Club if not exists
            if (userRepo.findByEmail("techclub@gehu.edu").isEmpty()) {
                User club = new User();
                club.setName("Tech Club");
                club.setEmail("techclub@gehu.edu");
                club.setPassword("club123");
                club.setRole("CLUB");
                userRepo.save(club);
                System.out.println("✅ Default Club Created: techclub@gehu.edu");
            }

            // 3. Create initial Venues
            if (venueRepo.count() == 0) {
                Venue v1 = new Venue();
                v1.setName("GEHU Main Auditorium");
                v1.setCapacity(500);
                venueRepo.save(v1);

                Venue v2 = new Venue();
                v2.setName("Seminar Hall A");
                v2.setCapacity(120);
                venueRepo.save(v2);

                System.out.println("✅ Initial Venues Seeded");
            }
        };
    }
}
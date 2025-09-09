package com.TATA._STRIVE.TAKIP;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TakipApplication {

	public static void main(String[] args) {
		SpringApplication.run(TakipApplication.class, args);
	}

	// ✅ Check if "ceopass" matches the existing DB hash
	@Bean
	public CommandLineRunner testPassword(PasswordEncoder encoder) {
		return args -> {
			String existingHash = "$2a$10$Mkgn3WGnBJCMr6vPuFh6Fusv40WR1FWdE/tdlVU6tgRmCdxAv43wW";
			boolean matches = encoder.matches("ceopass", existingHash);
			System.out.println("Password matches? " + matches);
		};
	}

	// ✅ Generate a fresh BCrypt hash for "ceopass"
	@Bean
	public CommandLineRunner generateHash(PasswordEncoder encoder) {
		return args -> {
			String hash = encoder.encode("clientpass");
			System.out.println("BCrypt hash for 'ceopass': " + hash);
		};
	}
}

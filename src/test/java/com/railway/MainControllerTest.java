package com.railway;

import com.railway.model.User;
import com.railway.repository.UserRepository;
import com.railway.service.BookingService;
import com.railway.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class MainControllerTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    // ── Test 1: Admin login (find by username succeeds, role is ADMIN) ──
    @Test
    void testAdminLogin() {
        System.out.println("\n=== Running Admin Login Test ===");

        User admin = User.builder()
                .id(1L)
                .username("admin")
                .password("encoded_admin123")
                .role(User.Role.ROLE_ADMIN)
                .enabled(true)
                .build();

        Mockito.when(userRepository.findByUsername("admin")).thenReturn(Optional.of(admin));

        User result = userService.findByUsername("admin");

        System.out.println("Result role: " + result.getRole());
        Assertions.assertEquals(User.Role.ROLE_ADMIN, result.getRole());
        Assertions.assertEquals("admin", result.getUsername());
        System.out.println("Admin login test PASSED");
    }

    // ── Test 2: Passenger login (find by username succeeds, role is PASSENGER) ──
    @Test
    void testPassengerLogin() {
        System.out.println("\n=== Running Passenger Login Test ===");

        User passenger = User.builder()
                .id(2L)
                .username("john")
                .password("encoded_pass123")
                .role(User.Role.ROLE_PASSENGER)
                .enabled(true)
                .build();

        Mockito.when(userRepository.findByUsername("john")).thenReturn(Optional.of(passenger));

        User result = userService.findByUsername("john");

        System.out.println("Result role: " + result.getRole());
        Assertions.assertEquals(User.Role.ROLE_PASSENGER, result.getRole());
        Assertions.assertEquals(2L, result.getId());
        System.out.println("Passenger login test PASSED");
    }

    // ── Test 3: Invalid login (user not found throws exception) ──
    @Test
    void testInvalidLogin() {
        System.out.println("\n=== Running Invalid Login Test ===");

        Mockito.when(userRepository.findByUsername("x")).thenReturn(Optional.empty());

        IllegalArgumentException ex = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> userService.findByUsername("x")
        );

        System.out.println("Exception message: " + ex.getMessage());
        Assertions.assertEquals("User not found", ex.getMessage());
        System.out.println("Invalid login test PASSED");
    }

    // ── Test 4: Registration fails on duplicate username ──
    @Test
    void testDuplicateUsernameRegistration() {
        System.out.println("\n=== Running Duplicate Username Test ===");

        Mockito.when(userRepository.existsByUsername("admin")).thenReturn(true);

        com.railway.dto.UserRegistrationDto dto = new com.railway.dto.UserRegistrationDto();
        dto.setUsername("admin");
        dto.setPassword("pass");
        dto.setConfirmPassword("pass");
        dto.setEmail("new@test.com");
        dto.setFullName("Test User");

        IllegalArgumentException ex = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> userService.register(dto)
        );

        System.out.println("Exception: " + ex.getMessage());
        Assertions.assertEquals("Username already taken", ex.getMessage());
        System.out.println("Duplicate username test PASSED");
    }

    // ── Test 5: Registration fails when passwords don't match ──
    @Test
    void testPasswordMismatch() {
        System.out.println("\n=== Running Password Mismatch Test ===");

        Mockito.when(userRepository.existsByUsername("newuser")).thenReturn(false);
        Mockito.when(userRepository.existsByEmail("new@test.com")).thenReturn(false);

        com.railway.dto.UserRegistrationDto dto = new com.railway.dto.UserRegistrationDto();
        dto.setUsername("newuser");
        dto.setPassword("pass1");
        dto.setConfirmPassword("pass2");
        dto.setEmail("new@test.com");
        dto.setFullName("New User");

        IllegalArgumentException ex = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> userService.register(dto)
        );

        System.out.println("Exception: " + ex.getMessage());
        Assertions.assertEquals("Passwords do not match", ex.getMessage());
        System.out.println("Password mismatch test PASSED");
    }
}

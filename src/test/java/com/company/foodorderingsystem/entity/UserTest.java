package com.company.foodorderingsystem.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
    }

    @Test
    void testSetAndGetId() {
        UUID id = UUID.randomUUID();
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    void testSetAndGetUsername() {
        user.setUsername("vaishnavi");
        assertEquals("vaishnavi", user.getUsername());
    }

    @Test
    void testSetAndGetPassword() {
        user.setPassword("password123");
        assertEquals("password123", user.getPassword());
    }

    @Test
    void testSetAndGetFirstName() {
        user.setFirstName("Vaishnavi");
        assertEquals("Vaishnavi", user.getFirstName());
    }

    @Test
    void testSetAndGetLastName() {
        user.setLastName("Pandit");
        assertEquals("Pandit", user.getLastName());
    }

    @Test
    void testSetAndGetEmail() {
        user.setEmail("vaishnavi@example.com");
        assertEquals("vaishnavi@example.com", user.getEmail());
    }

    @Test
    void testSetAndGetActive() {
        user.setActive(true);
        assertTrue(user.getActive());
        assertTrue(user.isEnabled());
        user.setActive(false);
        assertFalse(user.getActive());
        assertFalse(user.isEnabled());
    }

    @Test
    void testAuthorities() {
        user.setAuthorities(List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));
        assertFalse(user.getAuthorities().isEmpty());
        assertEquals("ROLE_ADMIN", user.getAuthorities().iterator().next().getAuthority());
    }

    @Test
    void testUserType() {
        user.setUserType("CUSTOMER");
        assertEquals("CUSTOMER", user.getUserType());
    }

    @Test
    void testTimeZone() {
        user.setTimeZoneId("Asia/Kolkata");
        assertEquals("Asia/Kolkata", user.getTimeZoneId());
        assertTrue(user.isAutoTimeZone());
    }

    @Test
    void testDisplayName() {
        user.setFirstName("Vaishnavi");
        user.setLastName("Pandit");
        user.setUsername("vaishu");
        assertEquals("Vaishnavi Pandit [vaishu]", user.getDisplayName());
    }

    @Test
    void testAccountNonExpiredAndNonLocked() {
        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.mavenproject2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author makun
 */
public class LoginTest {
    
 //  Testing  Correct  username 
    @Test
    public void testValidUsername() {
        Login login = new Login("ab_cd", "Password1!", "+27820621694");
        assertTrue(login.checkUserName());
    }

    //  Testing  Incorrect username
    @Test
    public void testInvalidUsername() {
        Login login = new Login("abcdef", "Password1!", "+27831234567");
        assertFalse(login.checkUserName());
    }

    //  Testing Correct  password
    @Test
    public void testdPasCorrectpassword() {
        Login login = new Login("ab_cd", "Password1!", "+27831234567");
        assertTrue(login.checkPasswordComplexity());
    }

    //  Testing Incorrect password
    @Test
    public void testIncorrectdPassword() {
        Login login = new Login("ab_cd", "pass", "+27831234567");
        assertFalse(login.checkPasswordComplexity());
    }

    //  Testing Correct phone number (+27)
    @Test
    public void testCorrectPhoneNumberInternational() {
        Login login = new Login("ab_cd", "Password1!", "+27831234567");
        assertTrue(login.checkPhoneNumber());
    }

    //  Testing Correct phone number (0)
    @Test
    public void testCorrePhoneNumberLocal() {
        Login login = new Login("ab_cd", "Password1!", "0831234567");
        assertTrue(login.checkPhoneNumber());
    }

    //  Testing Incorrect phone number
    @Test
    public void testIncorrectPhoneNumber() {
        Login login = new Login("ab_cd", "Password1!", "12345");
        assertFalse(login.checkPhoneNumber());
    }

    //  Testing successful login
    @Test
    public void testLoginSuccess() {
        Login login = new Login("ab_cd", "Password1!", "+27831234567");
        boolean result = login.loginUser("ab_cd","Password1!", "Makungo", "Arehone");
        assertTrue(result);
    }

    //  Testing failed login
    @Test
    public void testLoginFailure() {
        Login login = new Login("ab_cd", "Password1!", "+27831234567");
        boolean result = login.loginUser("wrong", "wrong", "Makungo", "Arehone");
        assertFalse(result);
    }
} 


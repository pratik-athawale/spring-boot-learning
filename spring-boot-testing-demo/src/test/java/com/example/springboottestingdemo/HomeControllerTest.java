package com.example.springboottestingdemo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HomeControllerTest {
    private HomeController homeController;

    @Mock
    HomeService homeService;

    @Test
    void testGreeting(){
        homeController = new HomeController();

        homeController.setHomeService(homeService);

        when(homeService.prefix(anyString(), anyString())).thenReturn("mock_name");
//        when(homeService.prefix("x", "y")).thenReturn("mock_name");

        Map<String, String> map = homeController.greeting("Pratik", "Athawale");
        assertEquals(1, map.size());
        assertTrue(map.containsKey("name"), "error : key not present in map");
//        System.out.println(map.get("name"));
        assertEquals("mock_name", map.get("name"), "failed");
    }
}

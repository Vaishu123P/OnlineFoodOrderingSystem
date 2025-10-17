package com.company.foodorderingsystem.dao;

import com.company.foodorderingsystem.entity.Order;
import io.jmix.core.DataManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class DeliveryDaoTest {

    @Mock
    private DataManager dataManager;

    @InjectMocks
    private DeliveryDao deliveryDao;

    private Order order;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        order = new Order();
    }

    @Test
    void testSaveOrder() {
        when(dataManager.save(order)).thenReturn(order);

        Order saved = deliveryDao.save(order);

        assertEquals(order, saved);
        verify(dataManager, times(1)).save(order);
    }
}

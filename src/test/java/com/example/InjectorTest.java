package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InjectorTest {
    
    @Test
    public void testInjection() {
        SomeBean bean = new SomeBean();
        
        // До инъекции поля должны быть null
        assertThrows(NullPointerException.class, bean::foo);
        
        // После инъекции не должно быть исключений
        bean = new Injector().inject(bean);
        assertDoesNotThrow(bean::foo);
    }
    
    @Test
    public void testCorrectImplementationInjected() {
        SomeBean bean = new Injector().inject(new SomeBean());
        bean.foo(); // Должно вывести "A C"
    }
    
    @Test
    public void testFieldAccessibility() {
        SomeBean bean = new SomeBean();
        bean = new Injector().inject(bean);
        
        // Проверяем, что поля инициализированы
        try {
            var field1 = SomeBean.class.getDeclaredField("field1");
            field1.setAccessible(true);
            assertNotNull(field1.get(bean));
            
            var field2 = SomeBean.class.getDeclaredField("field2");
            field2.setAccessible(true);
            assertNotNull(field2.get(bean));
        } catch (Exception e) {
            fail("Reflection error: " + e.getMessage());
        }
    }
}
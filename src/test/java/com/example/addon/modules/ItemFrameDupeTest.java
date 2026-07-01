package com.example.addon.modules;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ItemFrameDupe module structure and configuration.
 * Uses reflection to verify structure without requiring full Meteor Client initialization.
 */
class ItemFrameDupeTest {

    @Test
    void class_extendsModule() {
        Class<?> superClass = ItemFrameDupe.class.getSuperclass();
        assertEquals("Module", superClass.getSimpleName());
    }

    @Test
    void hasDistanceSetting() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("distance");
        assertNotNull(field);
        field.setAccessible(true);
        assertEquals("Setting", field.getType().getSimpleName());
    }

    @Test
    void hasDelaySetting() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("delay");
        assertNotNull(field);
        field.setAccessible(true);
    }

    @Test
    void hasRotateSetting() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("rotate");
        assertNotNull(field);
        field.setAccessible(true);
    }

    @Test
    void hasRotateItemSetting() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("rotateItem");
        assertNotNull(field);
        field.setAccessible(true);
    }

    @Test
    void hasSwapBackSetting() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("swapBack");
        assertNotNull(field);
        field.setAccessible(true);
    }

    @Test
    void hasBreakDelaySetting() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("breakDelay");
        assertNotNull(field);
        field.setAccessible(true);
    }

    @Test
    void hasTimerField() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("timer");
        assertNotNull(field);
    }

    @Test
    void hasBreakDelayTimerField() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("breakDelaytimer");
        assertNotNull(field);
    }

    @Test
    void hasPlaceThreadField() throws Exception {
        Field field = ItemFrameDupe.class.getDeclaredField("placeThread");
        assertNotNull(field);
    }

    @Test
    void hasOnActivateMethod() throws Exception {
        Method method = ItemFrameDupe.class.getDeclaredMethod("onActivate");
        assertNotNull(method);
    }

    @Test
    void hasOnDeactivateMethod() throws Exception {
        Method method = ItemFrameDupe.class.getDeclaredMethod("onDeactivate");
        assertNotNull(method);
    }

    @Test
    void hasOnTickMethod() throws Exception {
        // The method is private, so getDeclaredMethod can find it
        Method[] methods = ItemFrameDupe.class.getDeclaredMethods();
        boolean found = false;
        for (Method m : methods) {
            if (m.getName().equals("onTick")) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Should have an onTick method");
    }

    @Test
    void onTick_hasEventHandlerAnnotation() throws Exception {
        Method[] methods = ItemFrameDupe.class.getDeclaredMethods();
        for (Method m : methods) {
            if (m.getName().equals("onTick")) {
                assertNotNull(m.getAnnotation(meteordevelopment.orbit.EventHandler.class),
                    "onTick should have @EventHandler annotation");
                return;
            }
        }
        fail("onTick method not found");
    }

    @Test
    void hasDelegatedDistanceBetweenMethod() throws Exception {
        Method[] methods = ItemFrameDupe.class.getDeclaredMethods();
        boolean found = false;
        for (Method m : methods) {
            if (m.getName().equals("distanceBetween")) {
                found = true;
                assertEquals(double.class, m.getReturnType());
                break;
            }
        }
        assertTrue(found, "Should have a distanceBetween method");
    }

    @Test
    void hasDelegatedGetSphereMethod() throws Exception {
        Method[] methods = ItemFrameDupe.class.getDeclaredMethods();
        boolean found = false;
        for (Method m : methods) {
            if (m.getName().equals("getSphere")) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Should have a getSphere method");
    }
}

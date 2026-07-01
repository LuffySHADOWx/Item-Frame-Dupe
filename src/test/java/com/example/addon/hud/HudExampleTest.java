package com.example.addon.hud;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for HudExample structure.
 * Uses reflection to verify structure without requiring full Meteor Client initialization.
 */
class HudExampleTest {

    @Test
    void class_extendsHudElement() {
        Class<?> superClass = HudExample.class.getSuperclass();
        assertEquals("HudElement", superClass.getSimpleName());
    }

    @Test
    void hasInfoStaticField() throws Exception {
        Field field = HudExample.class.getDeclaredField("INFO");
        assertNotNull(field);
        assertTrue(java.lang.reflect.Modifier.isStatic(field.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(field.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isFinal(field.getModifiers()));
    }

    @Test
    void hasColorFields() throws Exception {
        Field rField = HudExample.class.getDeclaredField("r");
        Field gField = HudExample.class.getDeclaredField("g");
        Field bField = HudExample.class.getDeclaredField("b");

        assertNotNull(rField);
        assertNotNull(gField);
        assertNotNull(bField);

        assertEquals(int.class, rField.getType());
        assertEquals(int.class, gField.getType());
        assertEquals(int.class, bField.getType());
    }

    @Test
    void hasTickMethod() throws Exception {
        Method method = HudExample.class.getDeclaredMethod("tick",
            meteordevelopment.meteorclient.systems.hud.HudRenderer.class);
        assertNotNull(method);
    }

    @Test
    void hasRenderMethod() throws Exception {
        Method method = HudExample.class.getDeclaredMethod("render",
            meteordevelopment.meteorclient.systems.hud.HudRenderer.class);
        assertNotNull(method);
    }

    @Test
    void tickMethod_isPublic() throws Exception {
        Method method = HudExample.class.getDeclaredMethod("tick",
            meteordevelopment.meteorclient.systems.hud.HudRenderer.class);
        assertTrue(java.lang.reflect.Modifier.isPublic(method.getModifiers()));
    }

    @Test
    void renderMethod_isPublic() throws Exception {
        Method method = HudExample.class.getDeclaredMethod("render",
            meteordevelopment.meteorclient.systems.hud.HudRenderer.class);
        assertTrue(java.lang.reflect.Modifier.isPublic(method.getModifiers()));
    }
}

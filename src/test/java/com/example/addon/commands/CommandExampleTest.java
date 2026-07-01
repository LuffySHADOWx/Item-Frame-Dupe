package com.example.addon.commands;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for CommandExample structure.
 * Uses reflection to verify structure without requiring full Meteor Client initialization.
 */
class CommandExampleTest {

    @Test
    void class_extendsCommand() {
        Class<?> superClass = CommandExample.class.getSuperclass();
        assertEquals("Command", superClass.getSimpleName());
    }

    @Test
    void hasBuildMethod() throws Exception {
        Method method = CommandExample.class.getDeclaredMethod("build",
            com.mojang.brigadier.builder.LiteralArgumentBuilder.class);
        assertNotNull(method);
    }

    @Test
    void buildMethod_isPublic() throws Exception {
        Method method = CommandExample.class.getDeclaredMethod("build",
            com.mojang.brigadier.builder.LiteralArgumentBuilder.class);
        assertTrue(java.lang.reflect.Modifier.isPublic(method.getModifiers()));
    }

    @Test
    void buildMethod_returnsVoid() throws Exception {
        Method method = CommandExample.class.getDeclaredMethod("build",
            com.mojang.brigadier.builder.LiteralArgumentBuilder.class);
        assertEquals(void.class, method.getReturnType());
    }
}

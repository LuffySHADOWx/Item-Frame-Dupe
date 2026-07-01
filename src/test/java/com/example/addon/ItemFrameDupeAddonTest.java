package com.example.addon;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ItemFrameDupeAddon metadata methods.
 * Since the class has static initializers depending on Meteor Client,
 * we use reflection to test specific methods without triggering full initialization.
 */
class ItemFrameDupeAddonTest {

    @Test
    void getPackage_methodExists() throws Exception {
        Method method = ItemFrameDupeAddon.class.getDeclaredMethod("getPackage");
        assertNotNull(method);
        assertEquals(String.class, method.getReturnType());
    }

    @Test
    void getRepo_methodExists() throws Exception {
        Method method = ItemFrameDupeAddon.class.getDeclaredMethod("getRepo");
        assertNotNull(method);
    }

    @Test
    void onInitialize_methodExists() throws Exception {
        Method method = ItemFrameDupeAddon.class.getDeclaredMethod("onInitialize");
        assertNotNull(method);
    }

    @Test
    void onRegisterCategories_methodExists() throws Exception {
        Method method = ItemFrameDupeAddon.class.getDeclaredMethod("onRegisterCategories");
        assertNotNull(method);
    }

    @Test
    void class_extendsMeteorAddon() {
        Class<?> superClass = ItemFrameDupeAddon.class.getSuperclass();
        assertEquals("MeteorAddon", superClass.getSimpleName());
    }

    @Test
    void class_hasExpectedStaticFields() throws Exception {
        assertNotNull(ItemFrameDupeAddon.class.getDeclaredField("LOG"));
        assertNotNull(ItemFrameDupeAddon.class.getDeclaredField("CATEGORY"));
        assertNotNull(ItemFrameDupeAddon.class.getDeclaredField("HUD_GROUP"));
    }

    @Test
    void staticFields_arePublic() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(
            ItemFrameDupeAddon.class.getDeclaredField("LOG").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(
            ItemFrameDupeAddon.class.getDeclaredField("CATEGORY").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(
            ItemFrameDupeAddon.class.getDeclaredField("HUD_GROUP").getModifiers()));
    }

    @Test
    void staticFields_areFinal() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isFinal(
            ItemFrameDupeAddon.class.getDeclaredField("LOG").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isFinal(
            ItemFrameDupeAddon.class.getDeclaredField("CATEGORY").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isFinal(
            ItemFrameDupeAddon.class.getDeclaredField("HUD_GROUP").getModifiers()));
    }
}

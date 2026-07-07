package me.tr.jgot.components;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.components.type.TypeReference;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class GenericTypeTests {

    @Test
    public void test_NoArgsGenericTypeCreation() {
        TestUtils.sendHeader("NoArgsGenericTypeCreation");
        Class<?> cls = String.class;
        System.out.println(GenericType.of(cls));
    }

    @Test
    public void test_OneArgsGenericTypeCreation() {
        TestUtils.sendHeader("OneArgsGenericTypeCreation");
        Class<?> cls = List.class;
        System.out.println(GenericType.of(cls, String.class));
    }

    @Test
    public void test_PrimitiveArrayGenericTypeCreation() {
        TestUtils.sendHeader("PrimitiveArrayGenericTypeCreation");
        System.out.println(GenericType.of(int[].class));
    }

    @Test
    public void test_MultipleArgsGenericTypeCreation() {
        TestUtils.sendHeader("MultipleArgsGenericTypeCreation");
        System.out.println(
                new TypeReference<Map<String, Object>>() {
                }.getType()
        );
    }

    @Test
    public void test_RecursiveArgsGenericTypeCreation() {
        TestUtils.sendHeader("RecursiveArgsGenericTypeCreation");
        System.out.println(
                new TypeReference<Map<List<String>, Set<Object[]>>>() {
                }.getType()
        );
    }
}

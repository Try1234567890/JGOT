package me.tr.jgot.components.serializer;

import me.tr.jgot.components.TestUtils;
import me.tr.jgot.components.components.Person;
import me.tr.jgot.deserializer.impls.iterative.IDeserializer;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class SerializerTests {

    @Test
    public void simplePOJOSerialization() {
        TestUtils.sendHeader("simplePOJOSerialization");

        Person person = new Person("John", "Smith");
        Map<String, Object> ser = SerializerRunner.serializeAs(person);

        System.out.println("Original: " + person);
        System.out.println("Serialized: " + ser);

        Person des = new IDeserializer().deserialize(ser, null);
        System.out.println("Deserialized: " + des);
    }

}

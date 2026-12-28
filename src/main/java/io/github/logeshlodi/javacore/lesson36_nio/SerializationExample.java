package io.github.logeshlodi.javacore.lesson36_nio;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;
import java.io.Serializable;

/**
 * Lesson 36.2: Java serialization, an object to bytes and back.
 *
 * <p>{@code transient} fields are not saved. {@code serialVersionUID} says which version of the class wrote
 * the bytes. Never read bytes you do not trust: they can create any class on the classpath. If you must, set
 * a filter as below. For new code use JSON.
 */
public class SerializationExample {

    static class Session implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        final String user;
        final transient String password; // must not end up in a file

        Session(String user, String password) {
            this.user = user;
            this.password = password;
        }
    }

    static byte[] toBytes(Object value) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(value);
        }
        return bytes.toByteArray();
    }

    /** Accepts only Session objects (and refuses every other class). */
    static Session sessionFrom(byte[] bytes) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            in.setObjectInputFilter(ObjectInputFilter.Config.createFilter(Session.class.getName() + ";!*"));
            return (Session) in.readObject();
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Session copy = sessionFrom(toBytes(new Session("asha", "practice-only")));
        System.out.println("user " + copy.user + ", password " + copy.password);
    }
}

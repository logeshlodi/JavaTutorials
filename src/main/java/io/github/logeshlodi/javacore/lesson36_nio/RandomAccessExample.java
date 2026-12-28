package io.github.logeshlodi.javacore.lesson36_nio;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lesson 36.3: {@link RandomAccessFile}, jump straight to a record.
 *
 * <p>Every record has the same size, so record n starts at {@code n * size}. Databases use the same idea.
 */
public class RandomAccessExample {

    /** One record: an int id and a long amount. */
    static final int RECORD_SIZE = Integer.BYTES + Long.BYTES;

    static void write(Path file, long[] amounts) throws IOException {
        try (RandomAccessFile data = new RandomAccessFile(file.toFile(), "rw")) {
            for (int id = 0; id < amounts.length; id++) {
                data.writeInt(id);
                data.writeLong(amounts[id]);
            }
        }
    }

    static long amountAt(Path file, int index) throws IOException {
        try (RandomAccessFile data = new RandomAccessFile(file.toFile(), "r")) {
            data.seek((long) index * RECORD_SIZE + Integer.BYTES); // skip the id of this record
            return data.readLong();
        }
    }

    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("records", ".dat");
        try {
            write(file, new long[] {100, 250, 990});
            System.out.println("record 2 holds " + amountAt(file, 2) + ", file size " + Files.size(file) + " bytes");
        } finally {
            Files.delete(file);
        }
    }
}

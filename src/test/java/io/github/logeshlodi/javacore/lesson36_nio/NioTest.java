package io.github.logeshlodi.javacore.lesson36_nio;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.io.InvalidClassException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Lesson 36: files beyond text")
class NioTest {

    @TempDir
    Path temp;

    @Test
    void copiesFindsAndDeletesATree() throws IOException {
        Path source = Files.createDirectories(temp.resolve("source/a/b"));
        Files.writeString(source.resolve("deep.txt"), "x");
        Path copy = temp.resolve("copy");

        FileTreeExample.copyTree(temp.resolve("source"), copy);
        assertThat(FileTreeExample.find(copy, ".txt")).containsExactly("a/b/deep.txt");

        FileTreeExample.deleteTree(copy);
        assertThat(copy).doesNotExist();
        assertThat(source.resolve("deep.txt")).exists();
    }

    @Test
    void transientFieldsAreNotSaved() throws Exception {
        var copy = SerializationExample.sessionFrom(
                SerializationExample.toBytes(new SerializationExample.Session("asha", "practice-only")));
        assertThat(copy.user).isEqualTo("asha");
        assertThat(copy.password).isNull();
    }

    @Test
    void theFilterRefusesOtherClasses() throws IOException {
        byte[] other = SerializationExample.toBytes(new ArrayList<>(List.of("x")));
        assertThatThrownBy(() -> SerializationExample.sessionFrom(other)).isInstanceOf(InvalidClassException.class);
    }

    @Test
    void readsAnyRecordDirectly() throws IOException {
        Path file = temp.resolve("records.dat");
        RandomAccessExample.write(file, new long[] {100, 250, 990});
        assertThat(RandomAccessExample.amountAt(file, 0)).isEqualTo(100);
        assertThat(RandomAccessExample.amountAt(file, 2)).isEqualTo(990);
        assertThatThrownBy(() -> RandomAccessExample.amountAt(file, 3)).isInstanceOf(java.io.EOFException.class);
    }
}

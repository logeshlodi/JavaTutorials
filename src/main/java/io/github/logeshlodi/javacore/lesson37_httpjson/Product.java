package io.github.logeshlodi.javacore.lesson37_httpjson;

import java.util.List;

/** One product of the practice shop. A record is enough for JSON: Jackson uses its component names as field names. */
public record Product(int id, String name, int price, List<String> tags) {
}

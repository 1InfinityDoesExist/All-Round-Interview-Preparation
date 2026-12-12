package com.codivora.education.classfile.service;

import com.codivora.education.classfile.ClassFileInspectorApplication;
import com.codivora.education.classfile.domain.ClassFileHeader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ClassFileInspectorService {
  public Map<String, Object> inspect() throws IOException {
    byte[] bytes = readApplicationClass();
    ClassFileHeader header =
        new ClassFileHeader(
            toHex(bytes, 0, 4),
            unsignedShort(bytes, 4),
            unsignedShort(bytes, 6),
            unsignedShort(bytes, 6) - 44);
    return Map.of(
        "header",
        header,
        "validMagic",
        "CAFEBABE".equals(header.magic()),
        "classSizeBytes",
        bytes.length);
  }

  public Map<String, Object> rejectInvalidMagic() throws IOException {
    byte[] classBytes = readApplicationClass();
    byte[] invalidBytes = Arrays.copyOf(classBytes, classBytes.length);
    invalidBytes[0] = 0;
    String result;
    try {
      new IsolatedLoader().define(invalidBytes);
      result = "unexpected success";
    } catch (ClassFormatError error) {
      result = error.getClass().getSimpleName() + ": " + error.getMessage();
    }
    return Map.of("corruptedMagic", toHex(invalidBytes, 0, 4), "result", result, "loaded", false);
  }

  private byte[] readApplicationClass() throws IOException {
    String resource =
        "/" + ClassFileInspectorApplication.class.getName().replace('.', '/') + ".class";
    try (InputStream input = ClassFileInspectorApplication.class.getResourceAsStream(resource)) {
      if (input == null) {
        throw new IOException("application class resource was not found");
      }
      return input.readAllBytes();
    }
  }

  private int unsignedShort(byte[] bytes, int offset) {
    return (Byte.toUnsignedInt(bytes[offset]) << 8) | Byte.toUnsignedInt(bytes[offset + 1]);
  }

  private String toHex(byte[] bytes, int offset, int length) {
    StringBuilder value = new StringBuilder();
    for (int index = offset; index < offset + length; index++) {
      value.append("%02X".formatted(bytes[index]));
    }
    return value.toString();
  }

  private static final class IsolatedLoader extends ClassLoader {
    Class<?> define(byte[] bytes) {
      return defineClass(null, bytes, 0, bytes.length);
    }
  }
}

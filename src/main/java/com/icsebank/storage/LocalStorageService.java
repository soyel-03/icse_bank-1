package com.icsebank.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class LocalStorageService implements StorageService {

  private final Path rootDir;

  public LocalStorageService(@Value("${app.storage.base-dir:./storage}") String baseDir) {
    this.rootDir = Paths.get(baseDir).toAbsolutePath().normalize();
    try {
      Files.createDirectories(this.rootDir);
    } catch (IOException e) {
      throw new IllegalStateException("Could not initialize storage directory", e);
    }
  }

  @Override
  public Path storeBytes(String folder, String filename, byte[] data) {
    try {
      Path dir = rootDir.resolve(folder).normalize();
      if (!dir.startsWith(rootDir)) {
        throw new SecurityException("Invalid storage folder path");
      }
      Files.createDirectories(dir);
      Path target = dir.resolve(Paths.get(filename).getFileName().toString()).normalize();
      Files.write(target, data);
      return target;
    } catch (IOException e) {
      throw new IllegalStateException("Failed to store file: " + filename, e);
    }
  }

  @Override
  public byte[] readBytes(String folder, String filename) {
    try {
      Path target = rootDir.resolve(folder).resolve(Paths.get(filename).getFileName().toString()).normalize();
      if (!target.startsWith(rootDir)) {
        throw new SecurityException("Invalid storage path");
      }
      return Files.readAllBytes(target);
    } catch (IOException e) {
      throw new IllegalStateException("Failed to read file: " + filename, e);
    }
  }
}

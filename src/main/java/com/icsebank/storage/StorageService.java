package com.icsebank.storage;

import java.nio.file.Path;

public interface StorageService {
  Path storeBytes(String folder, String filename, byte[] data);
  byte[] readBytes(String folder, String filename);
}

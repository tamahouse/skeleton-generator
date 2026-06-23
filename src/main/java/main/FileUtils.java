package main;
import java.nio.file.*;
public class FileUtils{
 public static void copy(Path s,Path d) throws java.io.IOException{
  Files.createDirectories(d.getParent());
  Files.copy(s,d,StandardCopyOption.REPLACE_EXISTING);
 }
}
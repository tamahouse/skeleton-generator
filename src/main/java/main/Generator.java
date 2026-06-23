package main;
import java.nio.file.*;import java.io.IOException;
public class Generator{
 private final Path in,out;
 public Generator(Path in,Path out){this.in=in;this.out=out;}
 public void generate() throws IOException{
  Files.walk(in).forEach(p->{try{
    Path t=out.resolve(in.relativize(p));
    if(Files.isDirectory(p)){Files.createDirectories(t);return;}
    if(p.toString().endsWith(".java")) new JavaTransformer().transform(p,t);
    else FileUtils.copy(p,t);
  }catch(Exception e){throw new RuntimeException(e);}});
 }
}
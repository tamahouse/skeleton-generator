package main;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.body.MethodDeclaration;
import java.nio.file.*;
import java.io.IOException;
public class JavaTransformer{
 public void transform(Path src,Path dst) throws IOException{
  var cu=StaticJavaParser.parse(src);
  cu.findAll(MethodDeclaration.class).forEach(m->m.setBody(new BlockStmt()));
  Files.createDirectories(dst.getParent());
  Files.writeString(dst,cu.toString());
 }
}
package main;
import java.nio.file.Path;
public class Main {
  public static void main(String[] args) throws Exception {
    Path input=Path.of("D:\\AutomationProjects\\orangehrm-demo-automation");
    Path output=Path.of("D:\\AutomationProjects\\orangehrm-demo-automation-skeleton");
    new Generator(input,output).generate();
  }
}
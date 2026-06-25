package main;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Set;

public class Generator{

    private static final Set<String> IGNORE_FOLDERS = Set.of(
            ".git", ".idea", "target", "screenshots"
    );

    private static final Set<String> TRANSFORM_EXTENSIONS = Set.of(
            ".java"
    );

    private final Path in;
    private final Path out;

    public Generator(Path in, Path out) {
        this.in = in;
        this.out = out;
    }

    public void generate() throws IOException {
        Files.walkFileTree(in, new SimpleFileVisitor<>() {

            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs)
                    throws IOException {

                if (!dir.equals(in)
                        && IGNORE_FOLDERS.contains(dir.getFileName().toString())) {
                    return FileVisitResult.SKIP_SUBTREE;
                }

                Files.createDirectories(out.resolve(in.relativize(dir)));
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs)
                    throws IOException {

                Path target = out.resolve(in.relativize(file));

                if (shouldTransform(file)) {
                    new JavaTransformer().transform(file, target);
                } else {
                    FileUtils.copy(file, target);
                }

                return FileVisitResult.CONTINUE;
            }
        });
    }

    private boolean shouldTransform(Path file) {
        String name = file.getFileName().toString();
        return TRANSFORM_EXTENSIONS.stream().anyMatch(name::endsWith);
    }
}
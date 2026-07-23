package org.lflang.util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IWorkspaceRoot;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.IPath;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.xtext.util.RuntimeIOException;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;

/**
 * Utilities for file operations.
 * @ingroup Utilities
 */
public class FileUtil {

    public static String nameWithoutExtension(Path file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String nameWithoutExtension(Resource r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path toPath(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path toPath(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IPath toIPath(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toUnixString(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static java.net.URI locateFile(String path, Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyDirectoryContents(final Path srcDir, final Path dstDir, final boolean skipIfUnchanged) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyDirectory(final Path srcDir, final Path dstDir, final boolean skipIfUnchanged) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyDirectoryContents(final Path srcDir, final Path dstDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyFile(Path srcFile, Path dstFile, boolean skipIfUnchanged) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyFile(Path srcFile, Path dstFile) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path findAndCopyFile(String file, Path dstDir, FileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyFilesOrDirectories(List<String> entries, Path dstDir, FileConfig fileConfig, MessageReporter messageReporter, boolean fileEntriesOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyFromFileSystem(Path entry, Path dstDir, boolean contentsOnly) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Copy a given input stream to a destination file.
     *
     * <p>This also creates new directories for any directories on the destination path that do not
     * yet exist.
     *
     * @param source The source input stream.
     * @param destination The destination file path.
     * @param skipIfUnchanged If true, don't overwrite the destination file if its content would not
     *     be changed.
     * @throws IOException If the operation fails.
     */
    private static void copyInputStream(InputStream source, Path destination, boolean skipIfUnchanged) throws IOException {
        // Read the stream once and keep a copy of all bytes. This is required as a stream cannot be
        // read twice.
        final var bytes = source.readAllBytes();
        final var parent = destination.getParent();
        if (Files.isRegularFile(destination)) {
            if (skipIfUnchanged) {
                if (Arrays.equals(bytes, Files.readAllBytes(destination))) {
                    // Abort if the file contents are the same.
                    return;
                }
            } else {
                // Delete the file exists but the contents don't match.
                Files.delete(destination);
            }
        } else if (Files.isDirectory(destination)) {
            deleteDirectory(destination);
        } else if (!Files.exists(parent)) {
            Files.createDirectories(parent);
        }
        Files.write(destination, bytes);
    }

    public static void copyFileFromClassPath(final String entry, final Path dstDir, final boolean skipIfUnchanged) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyFromClassPath(final String entry, final Path dstDir, final boolean skipIfUnchanged, final boolean contentsOnly) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return true if the given connection points to a file.
     *
     * @param connection A connection to a JAR file.
     * @throws IOException If the connection is faulty.
     */
    private static boolean isFileInJar(JarURLConnection connection) throws IOException {
        return connection.getJarFile().stream().anyMatch(it -> it.getName().equals(connection.getEntryName()));
    }

    /**
     * Given a JAR file and a `srcFile` entry, copy it into the given destination directory.
     *
     * @param jar The JAR file from which to copy `srcFile`.
     * @param srcFile The source file to copy from the given `jar`.
     * @param dstDir The directory to top the source file into.
     * @param skipIfUnchanged If true, don't overwrite the destination file if its content would * not
     *     be changed.
     * @throws IOException If the operation fails.
     */
    private static void copyFileFromJar(JarFile jar, String srcFile, Path dstDir, boolean skipIfUnchanged) throws IOException {
        var entry = jar.getJarEntry(srcFile);
        var filename = Paths.get(entry.getName()).getFileName();
        InputStream is = jar.getInputStream(entry);
        try (is) {
            copyInputStream(is, dstDir.resolve(filename), skipIfUnchanged);
        }
    }

    /**
     * Copy the contents from an entry in a JAR to destination directory in the filesystem. The entry
     * may be a file, in which case it will be copied under the same name into the destination
     * directory. If the entry is a directory, then if `contentsOnly` is true, only the contents
     * of the directory will be copied into the destination directory (not the directory itself). A
     * directory will be copied as a whole, including its contents, if `contentsOnly` is false.
     *
     * <p>This method should only be used in standalone mode (lfc).
     *
     * <p>This also creates new directories for any directories on the destination path that do not
     * yet exist.
     *
     * @param connection a URLConnection to the source entry within the jar
     * @param dstDir The file system path that entries are copied to.
     * @param skipIfUnchanged If true, don't overwrite the file if its content would not be changed.
     * @param contentsOnly If true, and the connection points to a directory, copy its contents only
     *     (not the directory itself).
     * @return true if any files were copied
     * @throws IOException If the given source cannot be copied.
     */
    private static boolean copyFromJar(JarURLConnection connection, Path dstDir, final boolean skipIfUnchanged, final boolean contentsOnly) throws IOException {
        if (copyFileFromJar(connection, dstDir, skipIfUnchanged)) {
            return true;
        }
        return copyDirectoryFromJar(connection, dstDir, skipIfUnchanged, contentsOnly);
    }

    /**
     * Given a connection to a JAR file that points to an entry that is a directory, recursively copy
     * all entries located in that directory into the given `dstDir`.
     *
     * <p>If `contentsOnly` is true, only the contents of the directory will be copied into the
     * destination directory (not the directory itself). The directory will be copied as a whole,
     * including its contents, if `contentsOnly` is false.
     *
     * @param connection A connection to a JAR file that points to a directory entry.
     * @param dstDir The destination directory to copy the matching entries to.
     * @param skipIfUnchanged
     * @param contentsOnly
     * @return
     * @throws IOException
     */
    private static boolean copyDirectoryFromJar(JarURLConnection connection, Path dstDir, final boolean skipIfUnchanged, final boolean contentsOnly) throws IOException {
        final JarFile jar = connection.getJarFile();
        final String source = connection.getEntryName();
        boolean copiedFiles = false;
        if (!contentsOnly) {
            dstDir = dstDir.resolve(Paths.get(source).getFileName());
        }
        // Iterate all entries in the jar file.
        for (Enumeration<JarEntry> e = jar.entries(); e.hasMoreElements(); ) {
            final JarEntry entry = e.nextElement();
            final String entryName = entry.getName();
            if (entryName.startsWith(source)) {
                String filename = entry.getName().substring(source.length() + 1);
                Path currentFile = dstDir.resolve(filename);
                if (entry.isDirectory()) {
                    Files.createDirectories(currentFile);
                } else {
                    InputStream is = jar.getInputStream(entry);
                    try (is) {
                        copyInputStream(is, currentFile, skipIfUnchanged);
                        copiedFiles = true;
                    }
                }
            }
        }
        return copiedFiles;
    }

    /**
     * Given a connection to a JAR file that points to an entry that is a file, copy the file into the
     * given `dstDir`.
     *
     * @param connection A connection to a JAR file that points to a directory entry.
     * @param dstDir The destination directory to copy the file to.
     * @param skipIfUnchanged
     * @return `true` the connection entry is a file, and it was copied successfully or
     *  `false` if the connection entry is not a file and the copy operation was aborted.
     * @throws IOException If the operation failed.
     */
    private static boolean copyFileFromJar(JarURLConnection connection, Path dstDir, final boolean skipIfUnchanged) throws IOException {
        final JarFile jar = connection.getJarFile();
        final String source = connection.getEntryName();
        if (!isFileInJar(connection)) {
            return false;
        }
        copyFileFromJar(jar, source, dstDir, skipIfUnchanged);
        return true;
    }

    public static void arduinoDeleteHelper(Path srcGenPath, boolean threadingOn) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper function for getting the string representation of the relative path to take to get from
     * one file (currPath) to get to the other (fileName).
     *
     * <p>Generally, this is useful for converting includes to have relative pathing when you lack
     * access to adding additional include paths when compiling.
     *
     * @param fileName File to search for.
     * @param currPath The current path to the file whose include statements we are modifying.
     * @param fileStringToFilePath Mapping of File Names to their paths.
     */
    private static String fileNameMatchConverter(String fileName, Path currPath, Map<String, Path> fileStringToFilePath) throws NullPointerException {
        // First get the child file
        int lastPath = fileName.lastIndexOf(File.separator);
        if (lastPath != -1) {
            fileName = fileName.substring(lastPath + 1);
        }
        Path p = fileStringToFilePath.get(fileName);
        if (p == null) {
            return "#include \"" + fileName + "\"";
        }
        String relativePath = currPath.getParent().relativize(p).toString();
        return "#include \"" + relativePath + "\"";
    }

    public static boolean isCFile(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void relativeIncludeHelper(Path dir, Path includePath, MessageReporter messageReporter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void delete(Path fileOrDirectory) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDirectory(Path dir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path findInPackage(Path fileOrDirectory, FileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Resource getResourceFromClassPath(ResourceSet resourceSet, final String entry) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getRelativePath(Resource source, Resource target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IResource getIResource(Resource r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IResource getIResource(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IResource getIResource(java.net.URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSame(String text, Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeToFile(String text, Path path, boolean skipIfUnchanged) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeToFile(String text, Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeToFile(CharSequence text, Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createDirectoryIfDoesNotExist(File dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Path> globFilesEndsWith(Path currentDir, String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

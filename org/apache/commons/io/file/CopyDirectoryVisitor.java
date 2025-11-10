// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CopyDirectoryVisitor.java

package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;

// Referenced classes of package org.apache.commons.io.file:
//            CountingPathVisitor, Counters

public class CopyDirectoryVisitor extends CountingPathVisitor
{

    public transient CopyDirectoryVisitor(Counters.PathCounters pathCounter, Path sourceDirectory, Path targetDirectory, CopyOption copyOptions[])
    {
        super(pathCounter);
        this.sourceDirectory = sourceDirectory;
        this.targetDirectory = targetDirectory;
        this.copyOptions = copyOptions != null ? (CopyOption[])copyOptions.clone() : EMPTY_COPY_OPTIONS;
    }

    public FileVisitResult preVisitDirectory(Path directory, BasicFileAttributes attributes)
        throws IOException
    {
        Path newTargetDir = targetDirectory.resolve(sourceDirectory.relativize(directory));
        if(Files.notExists(newTargetDir, new LinkOption[0]))
            Files.createDirectory(newTargetDir, new FileAttribute[0]);
        return super.preVisitDirectory(directory, attributes);
    }

    public FileVisitResult visitFile(Path sourceFile, BasicFileAttributes attributes)
        throws IOException
    {
        Path targetFile = targetDirectory.resolve(sourceDirectory.relativize(sourceFile));
        Files.copy(sourceFile, targetFile, copyOptions);
        return super.visitFile(targetFile, attributes);
    }

    public volatile FileVisitResult visitFile(Object obj, BasicFileAttributes basicfileattributes)
        throws IOException
    {
        return visitFile((Path)obj, basicfileattributes);
    }

    public volatile FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicfileattributes)
        throws IOException
    {
        return preVisitDirectory((Path)obj, basicfileattributes);
    }

    private static final CopyOption EMPTY_COPY_OPTIONS[] = new CopyOption[0];
    private final CopyOption copyOptions[];
    private final Path sourceDirectory;
    private final Path targetDirectory;

}

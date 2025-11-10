// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CleaningPathVisitor.java

package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Objects;

// Referenced classes of package org.apache.commons.io.file:
//            CountingPathVisitor, Counters

public class CleaningPathVisitor extends CountingPathVisitor
{

    public static CountingPathVisitor withBigIntegerCounters()
    {
        return new CleaningPathVisitor(Counters.bigIntegerPathCounters(), new String[0]);
    }

    public static CountingPathVisitor withLongCounters()
    {
        return new CleaningPathVisitor(Counters.longPathCounters(), new String[0]);
    }

    public transient CleaningPathVisitor(Counters.PathCounters pathCounter, String skip[])
    {
        super(pathCounter);
        String temp[] = skip == null ? EMPTY_STRING_ARRAY : (String[])skip.clone();
        Arrays.sort(temp);
        this.skip = temp;
    }

    private boolean accept(Path path)
    {
        return Arrays.binarySearch(skip, Objects.toString(path.getFileName(), null)) < 0;
    }

    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attributes)
        throws IOException
    {
        super.preVisitDirectory(dir, attributes);
        return accept(dir) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }

    public FileVisitResult visitFile(Path file, BasicFileAttributes attributes)
        throws IOException
    {
        if(accept(file) && Files.exists(file, new LinkOption[0]))
            Files.deleteIfExists(file);
        updateFileCounters(file, attributes);
        return FileVisitResult.CONTINUE;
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

    private final String skip[];
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeletingPathVisitor.java

package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Objects;

// Referenced classes of package org.apache.commons.io.file:
//            CountingPathVisitor, Counters, PathUtils

public class DeletingPathVisitor extends CountingPathVisitor
{

    public static DeletingPathVisitor withBigIntegerCounters()
    {
        return new DeletingPathVisitor(Counters.bigIntegerPathCounters(), new String[0]);
    }

    public static DeletingPathVisitor withLongCounters()
    {
        return new DeletingPathVisitor(Counters.longPathCounters(), new String[0]);
    }

    public transient DeletingPathVisitor(Counters.PathCounters pathCounter, String skip[])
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

    public FileVisitResult postVisitDirectory(Path dir, IOException exc)
        throws IOException
    {
        if(PathUtils.isEmptyDirectory(dir))
            Files.deleteIfExists(dir);
        return super.postVisitDirectory(dir, exc);
    }

    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs)
        throws IOException
    {
        super.preVisitDirectory(dir, attrs);
        return accept(dir) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }

    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs)
        throws IOException
    {
        if(accept(file) && Files.exists(file, new LinkOption[0]))
            Files.deleteIfExists(file);
        updateFileCounters(file, attrs);
        return FileVisitResult.CONTINUE;
    }

    public volatile FileVisitResult postVisitDirectory(Object obj, IOException ioexception)
        throws IOException
    {
        return postVisitDirectory((Path)obj, ioexception);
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

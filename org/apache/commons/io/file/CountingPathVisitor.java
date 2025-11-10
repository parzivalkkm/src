// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CountingPathVisitor.java

package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;

// Referenced classes of package org.apache.commons.io.file:
//            SimplePathVisitor, Counters

public class CountingPathVisitor extends SimplePathVisitor
{

    public static CountingPathVisitor withBigIntegerCounters()
    {
        return new CountingPathVisitor(Counters.bigIntegerPathCounters());
    }

    public static CountingPathVisitor withLongCounters()
    {
        return new CountingPathVisitor(Counters.longPathCounters());
    }

    public CountingPathVisitor(Counters.PathCounters pathCounter)
    {
        pathCounters = (Counters.PathCounters)Objects.requireNonNull(pathCounter, "pathCounter");
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof CountingPathVisitor))
        {
            return false;
        } else
        {
            CountingPathVisitor other = (CountingPathVisitor)obj;
            return Objects.equals(pathCounters, other.pathCounters);
        }
    }

    public Counters.PathCounters getPathCounters()
    {
        return pathCounters;
    }

    public int hashCode()
    {
        return Objects.hash(new Object[] {
            pathCounters
        });
    }

    public FileVisitResult postVisitDirectory(Path dir, IOException exc)
        throws IOException
    {
        pathCounters.getDirectoryCounter().increment();
        return FileVisitResult.CONTINUE;
    }

    public String toString()
    {
        return pathCounters.toString();
    }

    protected void updateFileCounters(Path file, BasicFileAttributes attributes)
    {
        pathCounters.getFileCounter().increment();
        pathCounters.getByteCounter().add(attributes.size());
    }

    public FileVisitResult visitFile(Path file, BasicFileAttributes attributes)
        throws IOException
    {
        if(Files.exists(file, new LinkOption[0]))
            updateFileCounters(file, attributes);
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

    static final String EMPTY_STRING_ARRAY[] = new String[0];
    private final Counters.PathCounters pathCounters;

}

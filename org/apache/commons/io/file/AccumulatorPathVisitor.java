// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccumulatorPathVisitor.java

package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;

// Referenced classes of package org.apache.commons.io.file:
//            CountingPathVisitor, Counters, PathUtils

public class AccumulatorPathVisitor extends CountingPathVisitor
{

    public static AccumulatorPathVisitor withBigIntegerCounters()
    {
        return new AccumulatorPathVisitor(Counters.bigIntegerPathCounters());
    }

    public static AccumulatorPathVisitor withLongCounters()
    {
        return new AccumulatorPathVisitor(Counters.longPathCounters());
    }

    public AccumulatorPathVisitor(Counters.PathCounters pathCounter)
    {
        super(pathCounter);
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof AccumulatorPathVisitor))
        {
            return false;
        } else
        {
            AccumulatorPathVisitor other = (AccumulatorPathVisitor)obj;
            return Objects.equals(dirList, other.dirList) && Objects.equals(fileList, other.fileList);
        }
    }

    public List getDirList()
    {
        return dirList;
    }

    public List getFileList()
    {
        return fileList;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            dirList, fileList
        });
        return result;
    }

    public List relativizeDirectories(Path parent, boolean sort, Comparator comparator)
    {
        return PathUtils.relativize(getDirList(), parent, sort, comparator);
    }

    public List relativizeFiles(Path parent, boolean sort, Comparator comparator)
    {
        return PathUtils.relativize(getFileList(), parent, sort, comparator);
    }

    public FileVisitResult visitFile(Path file, BasicFileAttributes attributes)
        throws IOException
    {
        (Files.isDirectory(file, new LinkOption[0]) ? dirList : fileList).add(file.normalize());
        return super.visitFile(file, attributes);
    }

    public volatile FileVisitResult visitFile(Object obj, BasicFileAttributes basicfileattributes)
        throws IOException
    {
        return visitFile((Path)obj, basicfileattributes);
    }

    private final List dirList = new ArrayList();
    private final List fileList = new ArrayList();
}

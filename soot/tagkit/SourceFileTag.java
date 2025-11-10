// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceFileTag.java

package soot.tagkit;

import java.nio.charset.StandardCharsets;

// Referenced classes of package soot.tagkit:
//            Tag

public class SourceFileTag
    implements Tag
{

    public SourceFileTag(String sourceFile)
    {
        this(sourceFile, null);
    }

    public SourceFileTag(String sourceFile, String path)
    {
        this.sourceFile = sourceFile.intern();
        absolutePath = path;
    }

    public SourceFileTag()
    {
    }

    public String getName()
    {
        return "SourceFileTag";
    }

    public byte[] getValue()
    {
        return sourceFile.getBytes(StandardCharsets.UTF_8);
    }

    public void setSourceFile(String srcFile)
    {
        sourceFile = srcFile.intern();
    }

    public String getSourceFile()
    {
        return sourceFile;
    }

    public void setAbsolutePath(String path)
    {
        absolutePath = path;
    }

    public String getAbsolutePath()
    {
        return absolutePath;
    }

    public String toString()
    {
        return sourceFile;
    }

    public static final String NAME = "SourceFileTag";
    private String sourceFile;
    private String absolutePath;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeprecatedTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class DeprecatedTag
    implements Tag
{

    public DeprecatedTag()
    {
        forRemoval = null;
        since = null;
    }

    public DeprecatedTag(Boolean forRemoval, String since)
    {
        this.forRemoval = forRemoval;
        this.since = since;
    }

    public String toString()
    {
        return "Deprecated";
    }

    public String getName()
    {
        return "DeprecatedTag";
    }

    public String getInfo()
    {
        return "Deprecated";
    }

    public Boolean getForRemoval()
    {
        return forRemoval;
    }

    public String getSince()
    {
        return since;
    }

    public byte[] getValue()
    {
        throw new RuntimeException("DeprecatedTag has no value for bytecode");
    }

    public static final String NAME = "DeprecatedTag";
    private final Boolean forRemoval;
    private final String since;
}

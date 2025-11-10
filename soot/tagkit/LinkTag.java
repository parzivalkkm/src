// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            StringTag, Host

public class LinkTag extends StringTag
{

    public LinkTag(String string, Host link, String className, String type)
    {
        super(string, type);
        this.link = link;
        this.className = className;
    }

    public LinkTag(String string, Host link, String className)
    {
        super(string);
        this.link = link;
        this.className = className;
    }

    public String getClassName()
    {
        return className;
    }

    public Host getLink()
    {
        return link;
    }

    public String getName()
    {
        return "LinkTag";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("LinkTag has no value for bytecode");
    }

    public static final String NAME = "LinkTag";
    private final Host link;
    private final String className;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassTag.java

package soot.tagkit;

import java.io.UnsupportedEncodingException;

// Referenced classes of package soot.tagkit:
//            Tag

public class InnerClassTag
    implements Tag
{

    public InnerClassTag(String innerClass, String outerClass, String name, int accessFlags)
    {
        this.innerClass = innerClass;
        this.outerClass = outerClass;
        this.name = name;
        this.accessFlags = accessFlags;
        if(innerClass != null && innerClass.startsWith("L") && innerClass.endsWith(";"))
            throw new RuntimeException((new StringBuilder()).append("InnerClass annotation type string must be of the form a/b/ClassName not '").append(innerClass).append("'").toString());
        if(outerClass != null && outerClass.startsWith("L") && outerClass.endsWith(";"))
            throw new RuntimeException((new StringBuilder()).append("OuterType annotation type string must be of the form a/b/ClassName not '").append(innerClass).append("'").toString());
        if(name != null && name.endsWith(";"))
            throw new RuntimeException((new StringBuilder()).append("InnerClass name cannot end with ';', got '").append(name).append("'").toString());
        else
            return;
    }

    public String getName()
    {
        return "InnerClassTag";
    }

    public byte[] getValue()
    {
        try
        {
            return innerClass.getBytes("UTF8");
        }
        catch(UnsupportedEncodingException e)
        {
            return new byte[0];
        }
    }

    public String getInnerClass()
    {
        return innerClass;
    }

    public String getOuterClass()
    {
        return outerClass;
    }

    public String getShortName()
    {
        return name;
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[inner=").append(innerClass).append(", outer=").append(outerClass).append(", name=").append(name).append(",flags=").append(accessFlags).append("]").toString();
    }

    public static final String NAME = "InnerClassTag";
    private final String innerClass;
    private final String outerClass;
    private final String name;
    private final int accessFlags;
}

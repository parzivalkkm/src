// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationDefaultTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag, AnnotationElem

public class AnnotationDefaultTag
    implements Tag
{

    public AnnotationDefaultTag(AnnotationElem def)
    {
        defaultVal = def;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Annotation Default: ").append(defaultVal).toString();
    }

    public String getName()
    {
        return "AnnotationDefaultTag";
    }

    public String getInfo()
    {
        return "AnnotationDefault";
    }

    public AnnotationElem getDefaultVal()
    {
        return defaultVal;
    }

    public byte[] getValue()
    {
        throw new RuntimeException("AnnotationDefaultTag has no value for bytecode");
    }

    public static final String NAME = "AnnotationDefaultTag";
    private final AnnotationElem defaultVal;
}

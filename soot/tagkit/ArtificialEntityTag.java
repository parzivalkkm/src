// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArtificialEntityTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag, AttributeValueException

public class ArtificialEntityTag
    implements Tag
{

    public ArtificialEntityTag()
    {
    }

    public String getName()
    {
        return "ArtificialEntityTag";
    }

    public byte[] getValue()
        throws AttributeValueException
    {
        throw new RuntimeException("ArtificialEntityTag has no value for bytecode");
    }

    public static final String NAME = "ArtificialEntityTag";
}

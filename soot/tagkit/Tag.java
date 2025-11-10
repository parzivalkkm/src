// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            AttributeValueException

public interface Tag
{

    public abstract String getName();

    public abstract byte[] getValue()
        throws AttributeValueException;
}

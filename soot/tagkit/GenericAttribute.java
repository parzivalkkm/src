// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericAttribute.java

package soot.tagkit;

import java.util.*;

// Referenced classes of package soot.tagkit:
//            Attribute, Base64

public class GenericAttribute
    implements Attribute
{

    public GenericAttribute(String name, byte value[])
    {
        mName = name;
        mValue = value == null ? new byte[0] : value;
    }

    public String getName()
    {
        return mName;
    }

    public byte[] getValue()
    {
        return mValue;
    }

    public String toString()
    {
        return (new StringBuilder()).append(mName).append(' ').append(Arrays.toString(Base64.encode(mValue))).toString();
    }

    public void setValue(byte value[])
    {
        mValue = value;
    }

    public List getUnitBoxes()
    {
        return Collections.emptyList();
    }

    private final String mName;
    private byte mValue[];
}

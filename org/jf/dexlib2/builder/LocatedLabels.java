// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocatedLabels.java

package org.jf.dexlib2.builder;


// Referenced classes of package org.jf.dexlib2.builder:
//            LocatedItems

public class LocatedLabels extends LocatedItems
{

    public LocatedLabels()
    {
    }

    protected String getAddLocatedItemError()
    {
        return "Cannot add a label that is already placed.You must remove it from its current location first.";
    }
}

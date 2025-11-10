// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Label.java

package org.jf.dexlib2.builder;


// Referenced classes of package org.jf.dexlib2.builder:
//            ItemWithLocation, MethodLocation

public class Label extends ItemWithLocation
{

    Label()
    {
    }

    Label(MethodLocation location)
    {
        this.location = location;
    }

    public int getCodeAddress()
    {
        return getLocation().getCodeAddress();
    }

    public MethodLocation getLocation()
    {
        if(location == null)
            throw new IllegalStateException("Cannot get the location of a label that hasn't been placed yet.");
        else
            return location;
    }
}

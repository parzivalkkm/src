// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ItemWithLocation.java

package org.jf.dexlib2.builder;


// Referenced classes of package org.jf.dexlib2.builder:
//            MethodLocation

public abstract class ItemWithLocation
{

    public ItemWithLocation()
    {
    }

    public boolean isPlaced()
    {
        return location != null;
    }

    public void setLocation(MethodLocation methodLocation)
    {
        location = methodLocation;
    }

    MethodLocation location;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderDebugItem.java

package org.jf.dexlib2.builder;

import org.jf.dexlib2.iface.debug.DebugItem;

// Referenced classes of package org.jf.dexlib2.builder:
//            ItemWithLocation, MethodLocation

public abstract class BuilderDebugItem extends ItemWithLocation
    implements DebugItem
{

    public BuilderDebugItem()
    {
    }

    public int getCodeAddress()
    {
        if(location == null)
            throw new IllegalStateException("Cannot get the address of a BuilderDebugItem that isn't associated with a method.");
        else
            return location.getCodeAddress();
    }
}

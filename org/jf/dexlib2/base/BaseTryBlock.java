// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseTryBlock.java

package org.jf.dexlib2.base;

import java.util.List;
import org.jf.dexlib2.iface.TryBlock;

public abstract class BaseTryBlock
    implements TryBlock
{

    public BaseTryBlock()
    {
    }

    public boolean equals(Object o)
    {
        if(o instanceof TryBlock)
        {
            TryBlock other = (TryBlock)o;
            return getStartCodeAddress() == other.getStartCodeAddress() && getCodeUnitCount() == other.getCodeUnitCount() && getExceptionHandlers().equals(other.getExceptionHandlers());
        } else
        {
            return false;
        }
    }
}

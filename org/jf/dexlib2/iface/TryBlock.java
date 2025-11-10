// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryBlock.java

package org.jf.dexlib2.iface;

import java.util.List;

public interface TryBlock
{

    public abstract int getStartCodeAddress();

    public abstract int getCodeUnitCount();

    public abstract List getExceptionHandlers();

    public abstract boolean equals(Object obj);
}

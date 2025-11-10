// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodImplementation.java

package org.jf.dexlib2.iface;

import java.util.List;

public interface MethodImplementation
{

    public abstract int getRegisterCount();

    public abstract Iterable getInstructions();

    public abstract List getTryBlocks();

    public abstract Iterable getDebugItems();
}

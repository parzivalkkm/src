// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderReference.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.iface.reference.Reference;

public interface BuilderReference
    extends Reference
{

    public abstract int getIndex();

    public abstract void setIndex(int i);
}

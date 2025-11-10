// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassProvider.java

package org.jf.dexlib2.analysis;

import org.jf.dexlib2.iface.ClassDef;

public interface ClassProvider
{

    public abstract ClassDef getClassDef(String s);
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OdexInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.analysis.ClassPath;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.Method;

public interface OdexInstruction
{

    public abstract void deOdex(DexFile dexfile, Method method, ClassPath classpath);
}

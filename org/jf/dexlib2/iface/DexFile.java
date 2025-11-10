// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexFile.java

package org.jf.dexlib2.iface;

import java.util.Set;
import org.jf.dexlib2.Opcodes;

public interface DexFile
{

    public abstract Set getClasses();

    public abstract Opcodes getOpcodes();
}

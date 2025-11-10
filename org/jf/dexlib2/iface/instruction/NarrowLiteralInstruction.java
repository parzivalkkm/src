// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NarrowLiteralInstruction.java

package org.jf.dexlib2.iface.instruction;


// Referenced classes of package org.jf.dexlib2.iface.instruction:
//            WideLiteralInstruction

public interface NarrowLiteralInstruction
    extends WideLiteralInstruction
{

    public abstract int getNarrowLiteral();
}

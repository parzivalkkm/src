// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FiveRegisterInstruction.java

package org.jf.dexlib2.iface.instruction;


// Referenced classes of package org.jf.dexlib2.iface.instruction:
//            VariableRegisterInstruction

public interface FiveRegisterInstruction
    extends VariableRegisterInstruction
{

    public abstract int getRegisterC();

    public abstract int getRegisterD();

    public abstract int getRegisterE();

    public abstract int getRegisterF();

    public abstract int getRegisterG();
}

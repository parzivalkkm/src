// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeStaticInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import soot.dexpler.DexBody;

// Referenced classes of package soot.dexpler.instructions:
//            MethodInvocationInstruction

public class InvokeStaticInstruction extends MethodInvocationInstruction
{

    public InvokeStaticInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        jimplifyStatic(body);
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        return isUsedAsFloatingPoint(body, register, true);
    }
}

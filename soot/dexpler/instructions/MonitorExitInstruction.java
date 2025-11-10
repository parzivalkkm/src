// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorExitInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.OneRegisterInstruction;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class MonitorExitInstruction extends DexlibAbstractInstruction
{

    public MonitorExitInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        int reg = ((OneRegisterInstruction)instruction).getRegisterA();
        soot.Local object = body.getRegisterLocal(reg);
        soot.jimple.ExitMonitorStmt exitMonitorStmt = Jimple.v().newExitMonitorStmt(object);
        setUnit(exitMonitorStmt);
        addTags(exitMonitorStmt);
        body.add(exitMonitorStmt);
    }
}

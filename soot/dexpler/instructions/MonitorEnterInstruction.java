// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorEnterInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.OneRegisterInstruction;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class MonitorEnterInstruction extends DexlibAbstractInstruction
{

    public MonitorEnterInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        int reg = ((OneRegisterInstruction)instruction).getRegisterA();
        soot.Local object = body.getRegisterLocal(reg);
        soot.jimple.EnterMonitorStmt enterMonitorStmt = Jimple.v().newEnterMonitorStmt(object);
        setUnit(enterMonitorStmt);
        addTags(enterMonitorStmt);
        body.add(enterMonitorStmt);
    }
}

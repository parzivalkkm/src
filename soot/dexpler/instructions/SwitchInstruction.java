// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.*;
import soot.*;
import soot.dexpler.DexBody;
import soot.jimple.Jimple;
import soot.jimple.Stmt;

// Referenced classes of package soot.dexpler.instructions:
//            PseudoInstruction, DeferableInstruction, DexlibAbstractInstruction

public abstract class SwitchInstruction extends PseudoInstruction
    implements DeferableInstruction
{

    public SwitchInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    protected abstract Stmt switchStatement(DexBody dexbody, Instruction instruction, Local local);

    public void jimplify(DexBody body)
    {
        markerUnit = Jimple.v().newNopStmt();
        unit = markerUnit;
        body.add(markerUnit);
        body.addDeferredJimplification(this);
    }

    public void deferredJimplify(DexBody body)
    {
        int keyRegister = ((OneRegisterInstruction)instruction).getRegisterA();
        int offset = ((OffsetInstruction)instruction).getCodeOffset();
        Local key = body.getRegisterLocal(keyRegister);
        int targetAddress = codeAddress + offset;
        Instruction targetData = body.instructionAtAddress(targetAddress).instruction;
        Stmt stmt = switchStatement(body, targetData, key);
        body.getBody().getUnits().insertAfter(stmt, markerUnit);
    }

    protected Unit markerUnit;
}

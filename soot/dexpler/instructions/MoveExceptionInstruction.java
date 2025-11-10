// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MoveExceptionInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.OneRegisterInstruction;
import soot.*;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.IdentityStmt;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction, RetypeableInstruction

public class MoveExceptionInstruction extends DexlibAbstractInstruction
    implements RetypeableInstruction
{

    public MoveExceptionInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        int dest = ((OneRegisterInstruction)instruction).getRegisterA();
        Local l = body.getRegisterLocal(dest);
        stmtToRetype = Jimple.v().newIdentityStmt(l, Jimple.v().newCaughtExceptionRef());
        setUnit(stmtToRetype);
        addTags(stmtToRetype);
        body.add(stmtToRetype);
    }

    public void setRealType(DexBody body, Type t)
    {
        realType = t;
        body.addRetype(this);
    }

    public void retype(Body body)
    {
        if(realType == null)
            throw new RuntimeException((new StringBuilder()).append("Real type of this instruction has not been set or was already retyped: ").append(this).toString());
        if(body.getUnits().contains(stmtToRetype))
        {
            Local l = (Local)(Local)stmtToRetype.getLeftOp();
            l.setType(realType);
            realType = null;
        }
    }

    boolean overridesRegister(int register)
    {
        OneRegisterInstruction i = (OneRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }

    protected Type realType;
    protected IdentityStmt stmtToRetype;
}

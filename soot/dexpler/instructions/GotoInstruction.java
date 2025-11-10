// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GotoInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import soot.Body;
import soot.UnitPatchingChain;
import soot.dexpler.DexBody;
import soot.jimple.GotoStmt;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            JumpInstruction, DeferableInstruction, DexlibAbstractInstruction

public class GotoInstruction extends JumpInstruction
    implements DeferableInstruction
{

    public GotoInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(getTargetInstruction(body).getUnit() != null)
        {
            body.add(gotoStatement());
            return;
        } else
        {
            body.addDeferredJimplification(this);
            markerUnit = Jimple.v().newNopStmt();
            addTags(markerUnit);
            unit = markerUnit;
            body.add(markerUnit);
            return;
        }
    }

    public void deferredJimplify(DexBody body)
    {
        body.getBody().getUnits().insertAfter(gotoStatement(), markerUnit);
    }

    private GotoStmt gotoStatement()
    {
        GotoStmt go = Jimple.v().newGotoStmt(targetInstruction.getUnit());
        setUnit(go);
        addTags(go);
        return go;
    }
}

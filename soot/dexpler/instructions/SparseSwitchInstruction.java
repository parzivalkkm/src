// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseSwitchInstruction.java

package soot.dexpler.instructions;

import java.util.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.SwitchElement;
import org.jf.dexlib2.iface.instruction.formats.SparseSwitchPayload;
import soot.Local;
import soot.Unit;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            SwitchInstruction, DexlibAbstractInstruction

public class SparseSwitchInstruction extends SwitchInstruction
{

    public SparseSwitchInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    protected Stmt switchStatement(DexBody body, Instruction targetData, Local key)
    {
        SparseSwitchPayload i = (SparseSwitchPayload)targetData;
        List seList = i.getSwitchElements();
        int defaultTargetAddress = codeAddress + instruction.getCodeUnits();
        Unit defaultTarget = body.instructionAtAddress(defaultTargetAddress).getUnit();
        List lookupValues = new ArrayList();
        List targets = new ArrayList();
        int offset;
        for(Iterator iterator = seList.iterator(); iterator.hasNext(); targets.add(body.instructionAtAddress(codeAddress + offset).getUnit()))
        {
            SwitchElement se = (SwitchElement)iterator.next();
            lookupValues.add(IntConstant.v(se.getKey()));
            offset = se.getOffset();
        }

        soot.jimple.LookupSwitchStmt switchStmt = Jimple.v().newLookupSwitchStmt(key, lookupValues, targets, defaultTarget);
        setUnit(switchStmt);
        addTags(switchStmt);
        return switchStmt;
    }

    public void computeDataOffsets(DexBody dexbody)
    {
    }
}

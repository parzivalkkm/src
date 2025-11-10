// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SputInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import soot.Type;
import soot.dexpler.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            FieldInstruction

public class SputInstruction extends FieldInstruction
{

    public SputInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        int source = ((OneRegisterInstruction)instruction).getRegisterA();
        FieldReference f = (FieldReference)((ReferenceInstruction)instruction).getReference();
        soot.jimple.StaticFieldRef instanceField = Jimple.v().newStaticFieldRef(getStaticSootFieldRef(f));
        soot.Local sourceValue = body.getRegisterLocal(source);
        soot.jimple.AssignStmt assign = getAssignStmt(body, sourceValue, instanceField);
        setUnit(assign);
        addTags(assign);
        body.add(assign);
    }

    protected Type getTargetType(DexBody body)
    {
        FieldReference f = (FieldReference)((ReferenceInstruction)instruction).getReference();
        return DexType.toSoot(f.getType());
    }
}

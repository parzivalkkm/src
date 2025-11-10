// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import soot.*;
import soot.dexpler.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public abstract class FieldInstruction extends DexlibAbstractInstruction
{

    public FieldInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    protected SootFieldRef getStaticSootFieldRef(FieldReference fref)
    {
        return getSootFieldRef(fref, true);
    }

    protected SootFieldRef getSootFieldRef(FieldReference fref)
    {
        return getSootFieldRef(fref, false);
    }

    private SootFieldRef getSootFieldRef(FieldReference fref, boolean isStatic)
    {
        String className = Util.dottedClassName(fref.getDefiningClass());
        soot.SootClass sc = SootResolver.v().makeClassRef(className);
        return Scene.v().makeFieldRef(sc, fref.getName(), DexType.toSoot(fref.getType()), isStatic);
    }

    protected AssignStmt getAssignStmt(DexBody body, Local sourceValue, ConcreteRef instanceField)
    {
        AssignStmt assign = Jimple.v().newAssignStmt(instanceField, sourceValue);
        return assign;
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        return sourceRegister() == register && Util.isFloatLike(getTargetType(body));
    }

    private int sourceRegister()
    {
        if(instruction instanceof Instruction23x)
            return ((Instruction23x)instruction).getRegisterA();
        if(instruction instanceof Instruction22c)
            return ((Instruction22c)instruction).getRegisterA();
        if(instruction instanceof Instruction21c)
            return ((Instruction21c)instruction).getRegisterA();
        else
            throw new RuntimeException("Instruction is not a instance, array or static op");
    }

    protected Type getTargetType(DexBody body)
    {
        return UnknownType.v();
    }

    public Set introducedTypes()
    {
        Set types = new HashSet();
        if(!(instruction instanceof ReferenceInstruction))
        {
            return types;
        } else
        {
            ReferenceInstruction i = (ReferenceInstruction)instruction;
            FieldReference field = (FieldReference)i.getReference();
            types.add(DexType.toSoot(field.getType()));
            types.add(DexType.toSoot(field.getDefiningClass()));
            return types;
        }
    }
}

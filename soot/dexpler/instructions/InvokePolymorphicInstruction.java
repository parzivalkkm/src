// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokePolymorphicInstruction.java

package soot.dexpler.instructions;

import java.util.*;
import org.jf.dexlib2.iface.instruction.DualReferenceInstruction;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import soot.*;
import soot.dexpler.DexBody;
import soot.jimple.IntConstant;
import soot.jimple.Jimple;
import soot.jimple.internal.*;
import soot.util.Chain;

// Referenced classes of package soot.dexpler.instructions:
//            MethodInvocationInstruction

public class InvokePolymorphicInstruction extends MethodInvocationInstruction
{

    public InvokePolymorphicInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
    }

    public void jimplify(DexBody body)
    {
        SootMethodRef ref = getVirtualSootMethodRef();
        if(ref.declaringClass().isInterface())
            ref = getInterfaceSootMethodRef();
        List temp = buildParameters(body, ((MethodProtoReference)((DualReferenceInstruction)instruction).getReference2()).getParameterTypes(), false);
        List parms = temp.subList(1, temp.size());
        Local invoker = (Local)temp.get(0);
        if(parms.size() > 0 && (parms.size() != 1 || !(parms.get(0) instanceof ArrayType)))
        {
            Body b = body.getBody();
            PatchingChain units = b.getUnits();
            RefType rf = Scene.v().getObjectType();
            Local newArrL = new JimpleLocal((new StringBuilder()).append("$u").append(b.getLocalCount() + 1).toString(), ArrayType.v(rf, 1));
            b.getLocals().add(newArrL);
            JAssignStmt newArr = new JAssignStmt(newArrL, new JNewArrayExpr(rf, IntConstant.v(parms.size())));
            units.add(newArr);
            int i = 0;
            for(Iterator iterator = parms.iterator(); iterator.hasNext();)
            {
                Local l = (Local)iterator.next();
                units.add(new JAssignStmt(new JArrayRef(newArrL, IntConstant.v(i)), l));
                i++;
            }

            parms = Arrays.asList(new Local[] {
                newArrL
            });
        }
        if(ref.declaringClass().isInterface())
            invocation = Jimple.v().newInterfaceInvokeExpr(invoker, ref, parms);
        else
            invocation = Jimple.v().newVirtualInvokeExpr(invoker, ref, parms);
        body.setDanglingInstruction(this);
    }
}

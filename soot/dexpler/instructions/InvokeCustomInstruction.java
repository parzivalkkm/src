// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeCustomInstruction.java

package soot.dexpler.instructions;

import java.util.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.*;
import soot.*;
import soot.dexpler.DexBody;
import soot.dexpler.DexType;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            MethodInvocationInstruction

public class InvokeCustomInstruction extends MethodInvocationInstruction
{

    public InvokeCustomInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
    }

    public void jimplify(DexBody body)
    {
        CallSiteReference callSiteReference = (CallSiteReference)((ReferenceInstruction)instruction).getReference();
        Reference bootstrapRef = callSiteReference.getMethodHandle().getMemberReference();
        if(bootstrapRef instanceof MethodReference)
        {
            SootMethodRef bootstrapMethodRef = getBootStrapSootMethodRef();
            soot.jimple.MethodHandle.Kind bootStrapKind = dexToSootMethodHandleKind(callSiteReference.getMethodHandle().getMethodHandleType());
            List bootstrapValues = constantEncodedValuesToValues(callSiteReference.getExtraArguments());
            SootMethodRef methodRef = getCustomSootMethodRef();
            List methodArgs = buildParameters(body, callSiteReference.getMethodProto().getParameterTypes(), true);
            invocation = Jimple.v().newDynamicInvokeExpr(bootstrapMethodRef, bootstrapValues, methodRef, bootStrapKind.getValue(), methodArgs);
            body.setDanglingInstruction(this);
        } else
        if(bootstrapRef instanceof FieldReference)
            throw new RuntimeException("Error: Unexpected FieldReference type for boot strap method.");
        else
            throw new RuntimeException((new StringBuilder()).append("Error: Unhandled MethodHandleReference of type '").append(callSiteReference.getMethodHandle().getMethodHandleType()).append("'").toString());
    }

    private List constantEncodedValuesToValues(List in)
    {
        List out = new ArrayList();
        for(Iterator iterator = in.iterator(); iterator.hasNext();)
        {
            EncodedValue ev = (EncodedValue)iterator.next();
            if(ev instanceof BooleanEncodedValue)
                out.add(IntConstant.v(((BooleanEncodedValue)ev).getValue() ? 1 : 0));
            else
            if(ev instanceof ByteEncodedValue)
                out.add(IntConstant.v(((ByteEncodedValue)ev).getValue()));
            else
            if(ev instanceof CharEncodedValue)
                out.add(IntConstant.v(((CharEncodedValue)ev).getValue()));
            else
            if(ev instanceof DoubleEncodedValue)
                out.add(DoubleConstant.v(((DoubleEncodedValue)ev).getValue()));
            else
            if(ev instanceof FloatEncodedValue)
                out.add(FloatConstant.v(((FloatEncodedValue)ev).getValue()));
            else
            if(ev instanceof IntEncodedValue)
                out.add(IntConstant.v(((IntEncodedValue)ev).getValue()));
            else
            if(ev instanceof LongEncodedValue)
                out.add(LongConstant.v(((LongEncodedValue)ev).getValue()));
            else
            if(ev instanceof ShortEncodedValue)
                out.add(IntConstant.v(((ShortEncodedValue)ev).getValue()));
            else
            if(ev instanceof StringEncodedValue)
                out.add(StringConstant.v(((StringEncodedValue)ev).getValue()));
            else
            if(ev instanceof NullEncodedValue)
                out.add(NullConstant.v());
            else
            if(ev instanceof MethodTypeEncodedValue)
            {
                MethodProtoReference protRef = ((MethodTypeEncodedValue)ev).getValue();
                out.add(MethodType.v(convertParameterTypes(protRef.getParameterTypes()), DexType.toSoot(protRef.getReturnType())));
            } else
            if(ev instanceof TypeEncodedValue)
                out.add(ClassConstant.v(((TypeEncodedValue)ev).getValue()));
            else
            if(ev instanceof MethodHandleEncodedValue)
            {
                MethodHandleReference mh = ((MethodHandleEncodedValue)ev).getValue();
                Reference ref = mh.getMemberReference();
                soot.jimple.MethodHandle.Kind kind = dexToSootMethodHandleKind(mh.getMethodHandleType());
                MethodHandle handle;
                if(ref instanceof MethodReference)
                    handle = MethodHandle.v(getSootMethodRef((MethodReference)ref, kind), kind.getValue());
                else
                if(ref instanceof FieldReference)
                    handle = MethodHandle.v(getSootFieldRef((FieldReference)ref, kind), kind.getValue());
                else
                    throw new RuntimeException((new StringBuilder()).append("Error: Unhandled method reference type ").append(ref.getClass().toString()).append(".").toString());
                out.add(handle);
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Error: Unhandled constant type '").append(ev.getClass().toString()).append("' when parsing bootstrap arguments in the call site reference.").toString());
            }
        }

        return out;
    }

    private soot.jimple.MethodHandle.Kind dexToSootMethodHandleKind(int kind)
    {
        switch(kind)
        {
        case 3: // '\003'
            return soot.jimple.MethodHandle.Kind.REF_GET_FIELD;

        case 1: // '\001'
            return soot.jimple.MethodHandle.Kind.REF_GET_FIELD_STATIC;

        case 2: // '\002'
            return soot.jimple.MethodHandle.Kind.REF_PUT_FIELD;

        case 0: // '\0'
            return soot.jimple.MethodHandle.Kind.REF_PUT_FIELD_STATIC;

        case 5: // '\005'
            return soot.jimple.MethodHandle.Kind.REF_INVOKE_VIRTUAL;

        case 4: // '\004'
            return soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC;

        case 7: // '\007'
            return soot.jimple.MethodHandle.Kind.REF_INVOKE_SPECIAL;

        case 6: // '\006'
            return soot.jimple.MethodHandle.Kind.REF_INVOKE_CONSTRUCTOR;

        case 8: // '\b'
            return soot.jimple.MethodHandle.Kind.REF_INVOKE_INTERFACE;
        }
        throw new RuntimeException((new StringBuilder()).append("Error: Unknown kind '").append(kind).append("' for method handle").toString());
    }

    protected SootMethodRef getCustomSootMethodRef()
    {
        CallSiteReference callSiteReference = (CallSiteReference)((ReferenceInstruction)instruction).getReference();
        SootClass dummyclass = Scene.v().getSootClass("soot.dummy.InvokeDynamic");
        String methodName = callSiteReference.getMethodName();
        MethodProtoReference methodRef = callSiteReference.getMethodProto();
        return getSootMethodRef(dummyclass, methodName, methodRef.getReturnType(), methodRef.getParameterTypes(), soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC);
    }

    protected SootMethodRef getBootStrapSootMethodRef()
    {
        MethodHandleReference mh = ((CallSiteReference)((ReferenceInstruction)instruction).getReference()).getMethodHandle();
        return getSootMethodRef((MethodReference)mh.getMemberReference(), dexToSootMethodHandleKind(mh.getMethodHandleType()));
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDynamicInvokeInst.java

package soot.baf.internal;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.baf.DynamicInvokeInst;
import soot.baf.InstSwitch;
import soot.jimple.Jimple;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInvokeInst

public class BDynamicInvokeInst extends AbstractInvokeInst
    implements DynamicInvokeInst
{

    public BDynamicInvokeInst(SootMethodRef bsmMethodRef, List bsmArgs, SootMethodRef methodRef, int tag)
    {
        super.methodRef = methodRef;
        bsmRef = bsmMethodRef;
        this.bsmArgs = bsmArgs;
        this.tag = tag;
    }

    public Object clone()
    {
        return new BDynamicInvokeInst(bsmRef, bsmArgs, methodRef, tag);
    }

    public int getInCount()
    {
        return methodRef.getParameterTypes().size();
    }

    public int getOutCount()
    {
        return (methodRef.getReturnType() instanceof VoidType) ? 0 : 1;
    }

    public SootMethodRef getBootstrapMethodRef()
    {
        return bsmRef;
    }

    public List getBootstrapArgs()
    {
        return bsmArgs;
    }

    public String getName()
    {
        return "dynamicinvoke";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseDynamicInvokeInst(this);
    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("dynamicinvoke \"");
        buffer.append(methodRef.getName());
        buffer.append("\" <");
        buffer.append(SootMethod.getSubSignature("", methodRef.getParameterTypes(), methodRef.getReturnType()));
        buffer.append('>');
        buffer.append(bsmRef.getSignature());
        buffer.append('(');
        Iterator it = bsmArgs.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Value v = (Value)it.next();
            buffer.append(v.toString());
            if(it.hasNext())
                buffer.append(", ");
        } while(true);
        buffer.append(')');
        return buffer.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("dynamicinvoke \"");
        up.literal(methodRef.getName());
        up.literal("\" <");
        up.literal(SootMethod.getSubSignature("", methodRef.getParameterTypes(), methodRef.getReturnType()));
        up.literal("> ");
        up.methodRef(bsmRef);
        up.literal("(");
        Iterator it = bsmArgs.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Value v = (Value)it.next();
            v.toString(up);
            if(it.hasNext())
                up.literal(", ");
        } while(true);
        up.literal(")");
    }

    public int getHandleTag()
    {
        return tag;
    }

    protected final SootMethodRef bsmRef;
    private final List bsmArgs;
    protected int tag;
}

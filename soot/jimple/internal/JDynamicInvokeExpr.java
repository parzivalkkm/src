// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JDynamicInvokeExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractInvokeExpr

public class JDynamicInvokeExpr extends AbstractInvokeExpr
    implements DynamicInvokeExpr, ConvertToBaf
{

    public JDynamicInvokeExpr(SootMethodRef bootstrapMethodRef, List bootstrapArgs, SootMethodRef methodRef, int tag, List methodArgs)
    {
        super(methodRef, new ValueBox[methodArgs.size()]);
        if(!methodRef.getSignature().startsWith("<soot.dummy.InvokeDynamic: "))
            throw new IllegalArgumentException("Receiver type of JDynamicInvokeExpr must be soot.dummy.InvokeDynamic!");
        bsmRef = bootstrapMethodRef;
        bsmArgBoxes = new ValueBox[bootstrapArgs.size()];
        this.tag = tag;
        Jimple jimp = Jimple.v();
        for(ListIterator it = bootstrapArgs.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            if(!(v instanceof Constant))
                throw new IllegalArgumentException((new StringBuilder()).append("Bootstrap arg must be a Constant: ").append(v).toString());
            bsmArgBoxes[it.previousIndex()] = jimp.newImmediateBox(v);
        }

        for(ListIterator it = methodArgs.listIterator(); it.hasNext();)
        {
            Value v = (Value)it.next();
            argBoxes[it.previousIndex()] = jimp.newImmediateBox(v);
        }

    }

    public JDynamicInvokeExpr(SootMethodRef bootstrapMethodRef, List bootstrapArgs, SootMethodRef methodRef, List methodArgs)
    {
        this(bootstrapMethodRef, bootstrapArgs, methodRef, soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC.getValue(), methodArgs);
    }

    public Object clone()
    {
        List clonedBsmArgs = new ArrayList(bsmArgBoxes.length);
        ValueBox avaluebox[] = bsmArgBoxes;
        int j = avaluebox.length;
        for(int k = 0; k < j; k++)
        {
            ValueBox box = avaluebox[k];
            clonedBsmArgs.add(box.getValue());
        }

        int count = getArgCount();
        List clonedArgs = new ArrayList(count);
        for(int i = 0; i < count; i++)
            clonedArgs.add(Jimple.cloneIfNecessary(getArg(i)));

        return new JDynamicInvokeExpr(bsmRef, clonedBsmArgs, methodRef, tag, clonedArgs);
    }

    public int getBootstrapArgCount()
    {
        return bsmArgBoxes.length;
    }

    public Value getBootstrapArg(int index)
    {
        return bsmArgBoxes[index].getValue();
    }

    public List getBootstrapArgs()
    {
        List l = new ArrayList();
        ValueBox avaluebox[] = bsmArgBoxes;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox element = avaluebox[j];
            l.add(element.getValue());
        }

        return l;
    }

    public SootMethodRef getBootstrapMethodRef()
    {
        return bsmRef;
    }

    public SootMethod getBootstrapMethod()
    {
        return bsmRef.resolve();
    }

    public int getHandleTag()
    {
        return tag;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseDynamicInvokeExpr(this);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof JDynamicInvokeExpr)
        {
            JDynamicInvokeExpr ie = (JDynamicInvokeExpr)o;
            if((argBoxes != null ? argBoxes.length : 0) != (ie.argBoxes != null ? ie.argBoxes.length : 0) || (bsmArgBoxes.length != ie.bsmArgBoxes.length || !getMethod().equals(ie.getMethod()) || !methodRef.equals(ie.methodRef) || !bsmRef.equals(ie.bsmRef)))
                return false;
            int i = 0;
            ValueBox avaluebox[] = bsmArgBoxes;
            int j = avaluebox.length;
            for(int l = 0; l < j; l++)
            {
                ValueBox element = avaluebox[l];
                if(!element.getValue().equivTo(ie.getBootstrapArg(i)))
                    return false;
                i++;
            }

            if(argBoxes != null)
            {
                i = 0;
                ValueBox avaluebox1[] = argBoxes;
                int k = avaluebox1.length;
                for(int i1 = 0; i1 < k; i1++)
                {
                    ValueBox element = avaluebox1[i1];
                    if(!element.getValue().equivTo(ie.getArg(i)))
                        return false;
                    i++;
                }

            }
            return true;
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return getBootstrapMethod().equivHashCode() * getMethod().equivHashCode() * 17;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("dynamicinvoke \"");
        buf.append(methodRef.name());
        buf.append("\" <");
        buf.append(SootMethod.getSubSignature("", methodRef.parameterTypes(), methodRef.returnType()));
        buf.append(">(");
        int i;
        if(argBoxes != null)
        {
            i = 0;
            for(int e = argBoxes.length; i < e; i++)
            {
                if(i != 0)
                    buf.append(", ");
                buf.append(argBoxes[i].getValue().toString());
            }

        }
        buf.append(") ");
        buf.append(bsmRef.getSignature());
        buf.append('(');
        i = 0;
        for(int e = bsmArgBoxes.length; i < e; i++)
        {
            if(i != 0)
                buf.append(", ");
            buf.append(bsmArgBoxes[i].getValue().toString());
        }

        buf.append(')');
        return buf.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal((new StringBuilder()).append("dynamicinvoke \"").append(methodRef.name()).append("\" <").append(SootMethod.getSubSignature("", methodRef.parameterTypes(), methodRef.returnType())).append(">(").toString());
        int i;
        if(argBoxes != null)
        {
            i = 0;
            for(int e = argBoxes.length; i < e; i++)
            {
                if(i != 0)
                    up.literal(", ");
                argBoxes[i].toString(up);
            }

        }
        up.literal(") ");
        up.methodRef(bsmRef);
        up.literal("(");
        i = 0;
        for(int e = bsmArgBoxes.length; i < e; i++)
        {
            if(i != 0)
                up.literal(", ");
            bsmArgBoxes[i].toString(up);
        }

        up.literal(")");
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        if(argBoxes != null)
        {
            ValueBox avaluebox[] = argBoxes;
            int i = avaluebox.length;
            for(int j = 0; j < i; j++)
            {
                ValueBox element = avaluebox[j];
                ((ConvertToBaf)(ConvertToBaf)element.getValue()).convertToBaf(context, out);
            }

        }
        List bsmArgs = new ArrayList();
        ValueBox avaluebox1[] = bsmArgBoxes;
        int k = avaluebox1.length;
        for(int l = 0; l < k; l++)
        {
            ValueBox argBox = avaluebox1[l];
            bsmArgs.add(argBox.getValue());
        }

        Unit u = Baf.v().newDynamicInvokeInst(bsmRef, bsmArgs, methodRef, tag);
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    protected final SootMethodRef bsmRef;
    protected final ValueBox bsmArgBoxes[];
    protected final int tag;
}

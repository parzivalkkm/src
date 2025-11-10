// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Operand.java

package soot.asm;

import java.util.*;
import org.objectweb.asm.tree.AbstractInsnNode;
import soot.*;

final class Operand
{

    Operand(AbstractInsnNode insn, Value value)
    {
        this.insn = insn;
        this.value = value;
    }

    void removeBox(ValueBox vb)
    {
        if(vb == null)
            return;
        if(boxes == vb)
            boxes = null;
        else
        if(boxes instanceof List)
        {
            List list = (List)boxes;
            list.remove(vb);
        }
    }

    void addBox(ValueBox vb)
    {
        if(boxes instanceof List)
        {
            List list = (List)boxes;
            list.add(vb);
        } else
        if(boxes instanceof ValueBox)
        {
            ValueBox ovb = (ValueBox)boxes;
            List list = new ArrayList();
            list.add(ovb);
            list.add(vb);
            boxes = list;
        } else
        {
            boxes = vb;
        }
    }

    void updateBoxes()
    {
        Value val = stackOrValue();
        if(boxes instanceof List)
        {
            ValueBox vb;
            for(Iterator iterator = ((List)boxes).iterator(); iterator.hasNext(); vb.setValue(val))
                vb = (ValueBox)iterator.next();

        } else
        if(boxes instanceof ValueBox)
            ((ValueBox)boxes).setValue(val);
    }

    Object value()
    {
        return value;
    }

    Value stackOrValue()
    {
        Local s = stack;
        return ((Value) (s != null ? s : value));
    }

    boolean equivTo(Operand other)
    {
        if(other.value == null && value == null)
            return true;
        else
            return stackOrValue().equivTo(other.stackOrValue());
    }

    public boolean equals(Object other)
    {
        return (other instanceof Operand) && equivTo((Operand)other);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        boolean hasStack = false;
        if(stack != null)
        {
            sb.append(stack.toString());
            hasStack = true;
        }
        if(value != null && hasStack)
        {
            sb.append(" - ");
            sb.append(value.toString());
        }
        return sb.toString();
    }

    final AbstractInsnNode insn;
    final Value value;
    Local stack;
    private Object boxes;
}

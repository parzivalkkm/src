// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceValue.java

package org.objectweb.asm.tree.analysis;

import java.util.Set;
import org.objectweb.asm.tree.AbstractInsnNode;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            Value, SmallSet

public class SourceValue
    implements Value
{

    public SourceValue(int size)
    {
        this(size, ((Set) (new SmallSet())));
    }

    public SourceValue(int size, AbstractInsnNode insnNode)
    {
        this.size = size;
        insns = new SmallSet(insnNode);
    }

    public SourceValue(int size, Set insnSet)
    {
        this.size = size;
        insns = insnSet;
    }

    public int getSize()
    {
        return size;
    }

    public boolean equals(Object value)
    {
        if(!(value instanceof SourceValue))
        {
            return false;
        } else
        {
            SourceValue sourceValue = (SourceValue)value;
            return size == sourceValue.size && insns.equals(sourceValue.insns);
        }
    }

    public int hashCode()
    {
        return insns.hashCode();
    }

    public final int size;
    public final Set insns;
}

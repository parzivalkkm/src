// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDupInst.java

package soot.baf.internal;

import java.util.Iterator;
import java.util.List;
import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.DupInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public abstract class BDupInst extends AbstractInst
    implements DupInst
{

    public BDupInst()
    {
    }

    public int getInCount()
    {
        return getUnderTypes().size() + getOpTypes().size();
    }

    public int getInMachineCount()
    {
        int count = 0;
        for(Iterator iterator = getUnderTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            count += AbstractJasminClass.sizeOfType(t);
        }

        for(Iterator iterator1 = getOpTypes().iterator(); iterator1.hasNext();)
        {
            Type t = (Type)iterator1.next();
            count += AbstractJasminClass.sizeOfType(t);
        }

        return count;
    }

    public int getOutCount()
    {
        return getUnderTypes().size() + 2 * getOpTypes().size();
    }

    public int getOutMachineCount()
    {
        int count = 0;
        for(Iterator iterator = getUnderTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            count += AbstractJasminClass.sizeOfType(t);
        }

        for(Iterator iterator1 = getOpTypes().iterator(); iterator1.hasNext();)
        {
            Type t = (Type)iterator1.next();
            count += 2 * AbstractJasminClass.sizeOfType(t);
        }

        return count;
    }

    public void apply(Switch sw)
    {
        throw new RuntimeException();
    }
}

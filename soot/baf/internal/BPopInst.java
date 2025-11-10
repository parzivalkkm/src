// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BPopInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.PopInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BPopInst extends AbstractInst
    implements PopInst
{

    public BPopInst(Type aType)
    {
        mType = aType;
    }

    public Object clone()
    {
        return new BPopInst(mType);
    }

    public int getWordCount()
    {
        return getInMachineCount();
    }

    public void setWordCount(int count)
    {
        throw new RuntimeException("not implemented");
    }

    public final String getName()
    {
        return "pop";
    }

    final String getParameters()
    {
        return "";
    }

    public int getInCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return 0;
    }

    public int getOutCount()
    {
        return 0;
    }

    public int getInMachineCount()
    {
        return AbstractJasminClass.sizeOfType(mType);
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).casePopInst(this);
    }

    public Type getType()
    {
        return mType;
    }

    protected Type mType;
}

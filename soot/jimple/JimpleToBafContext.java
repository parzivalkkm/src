// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleToBafContext.java

package soot.jimple;

import java.util.HashMap;
import java.util.Map;
import soot.Local;
import soot.Unit;
import soot.baf.BafBody;

public class JimpleToBafContext
{

    public JimpleToBafContext(int localCount)
    {
        jimpleLocalToBafLocal = new HashMap(localCount * 2 + 1, 0.7F);
    }

    public void setCurrentUnit(Unit u)
    {
        mCurrentUnit = u;
    }

    public Unit getCurrentUnit()
    {
        return mCurrentUnit;
    }

    public Local getBafLocalOfJimpleLocal(Local jimpleLocal)
    {
        return (Local)jimpleLocalToBafLocal.get(jimpleLocal);
    }

    public void setBafLocalOfJimpleLocal(Local jimpleLocal, Local bafLocal)
    {
        jimpleLocalToBafLocal.put(jimpleLocal, bafLocal);
    }

    public BafBody getBafBody()
    {
        return bafBody;
    }

    public void setBafBody(BafBody bafBody)
    {
        this.bafBody = bafBody;
    }

    private final Map jimpleLocalToBafLocal;
    private BafBody bafBody;
    private Unit mCurrentUnit;
}

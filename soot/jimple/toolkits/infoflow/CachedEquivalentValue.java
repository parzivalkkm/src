// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CachedEquivalentValue.java

package soot.jimple.toolkits.infoflow;

import java.util.WeakHashMap;
import soot.EquivalentValue;
import soot.Value;

public class CachedEquivalentValue extends EquivalentValue
{

    public CachedEquivalentValue(Value e)
    {
        super(e);
        code = 0x7fffffff;
        isEquivalent = new WeakHashMap();
    }

    public int hashCode()
    {
        if(code == 0x7fffffff)
            code = super.hashCode();
        return code;
    }

    public boolean equals(Object o)
    {
        if(getClass() != o.getClass())
            return false;
        EquivalentValue ev = (EquivalentValue)o;
        Value v = ev.getValue();
        Boolean b = (Boolean)isEquivalent.get(v);
        if(b == null)
        {
            b = Boolean.valueOf(super.equals(o));
            isEquivalent.put(v, b);
        }
        return b.booleanValue();
    }

    protected int code;
    protected WeakHashMap isEquivalent;
}

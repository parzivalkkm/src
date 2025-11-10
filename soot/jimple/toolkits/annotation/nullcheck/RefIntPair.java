// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RefIntPair.java

package soot.jimple.toolkits.annotation.nullcheck;

import soot.EquivalentValue;

// Referenced classes of package soot.jimple.toolkits.annotation.nullcheck:
//            BranchedRefVarsAnalysis

/**
 * @deprecated Class RefIntPair is deprecated
 */

public class RefIntPair
{

    RefIntPair(EquivalentValue r, int v, BranchedRefVarsAnalysis brva)
    {
        _ref = r;
        _val = v;
    }

    public EquivalentValue ref()
    {
        return _ref;
    }

    public int val()
    {
        return _val;
    }

    public String toString()
    {
        String prefix = (new StringBuilder()).append("(").append(_ref).append(", ").toString();
        switch(_val)
        {
        case 1: // '\001'
            return (new StringBuilder()).append(prefix).append("null)").toString();

        case 2: // '\002'
            return (new StringBuilder()).append(prefix).append("non-null)").toString();

        case 99: // 'c'
            return (new StringBuilder()).append(prefix).append("top)").toString();

        case 0: // '\0'
            return (new StringBuilder()).append(prefix).append("bottom)").toString();
        }
        return (new StringBuilder()).append(prefix).append(_val).append(")").toString();
    }

    private final EquivalentValue _ref;
    private final int _val;
}

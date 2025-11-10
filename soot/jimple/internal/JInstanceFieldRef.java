// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JInstanceFieldRef.java

package soot.jimple.internal;

import soot.SootFieldRef;
import soot.Value;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.internal:
//            AbstractInstanceFieldRef

public class JInstanceFieldRef extends AbstractInstanceFieldRef
{

    public JInstanceFieldRef(Value base, SootFieldRef fieldRef)
    {
        super(Jimple.v().newLocalBox(base), fieldRef);
    }

    public Object clone()
    {
        return new JInstanceFieldRef(Jimple.cloneIfNecessary(getBase()), fieldRef);
    }
}

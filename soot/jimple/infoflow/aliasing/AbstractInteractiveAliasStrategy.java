// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInteractiveAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import java.util.Set;
import soot.SootMethod;
import soot.Value;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            AbstractAliasStrategy

public abstract class AbstractInteractiveAliasStrategy extends AbstractAliasStrategy
{

    public AbstractInteractiveAliasStrategy(InfoflowManager manager)
    {
        super(manager);
    }

    public void computeAliasTaints(Abstraction abstraction, Stmt stmt, Value value, Set set, SootMethod sootmethod, Abstraction abstraction1)
    {
    }
}

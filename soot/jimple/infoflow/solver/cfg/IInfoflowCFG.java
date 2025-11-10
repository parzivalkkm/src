// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInfoflowCFG.java

package soot.jimple.infoflow.solver.cfg;

import java.util.Collection;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;

public interface IInfoflowCFG
    extends BiDiInterproceduralCFG
{
    public static class UnitContainer
    {

        public int hashCode()
        {
            return 31 * (unit != null ? unit.hashCode() : 0) + 31 * (method != null ? method.hashCode() : 0);
        }

        public boolean equals(Object other)
        {
            if(other == null || !(other instanceof UnitContainer))
                return false;
            UnitContainer container = (UnitContainer)other;
            if(unit == null)
            {
                if(container.unit != null)
                    return false;
            } else
            if(!unit.equals(container.unit))
                return false;
            if(method == null)
            {
                if(container.method != null)
                    return false;
            } else
            if(!method.equals(container.method))
                return false;
            if(!$assertionsDisabled && hashCode() != container.hashCode())
                throw new AssertionError();
            else
                return true;
        }

        public Unit getUnit()
        {
            return unit;
        }

        public SootMethod getMethod()
        {
            return method;
        }

        public String toString()
        {
            if(method != null)
                return (new StringBuilder()).append("(Method) ").append(method.toString()).toString();
            else
                return (new StringBuilder()).append("(Unit) ").append(unit.toString()).toString();
        }

        private final Unit unit;
        private final SootMethod method;
        static final boolean $assertionsDisabled = !soot/jimple/infoflow/solver/cfg/IInfoflowCFG.desiredAssertionStatus();


        public UnitContainer(Unit u)
        {
            unit = u;
            method = null;
        }

        public UnitContainer(SootMethod sm)
        {
            unit = null;
            method = sm;
        }
    }


    public abstract UnitContainer getPostdominatorOf(Unit unit);

    public abstract boolean isStaticFieldRead(SootMethod sootmethod, SootField sootfield);

    public abstract boolean isStaticFieldUsed(SootMethod sootmethod, SootField sootfield);

    public abstract boolean hasSideEffects(SootMethod sootmethod);

    public abstract void notifyMethodChanged(SootMethod sootmethod);

    public abstract boolean methodReadsValue(SootMethod sootmethod, Value value);

    public abstract boolean methodWritesValue(SootMethod sootmethod, Value value);

    public abstract boolean isExceptionalEdgeBetween(Unit unit, Unit unit1);

    public abstract Collection getOrdinaryCalleesOfCallAt(Unit unit);

    public abstract boolean isExecutorExecute(InvokeExpr invokeexpr, SootMethod sootmethod);

    public abstract boolean isReflectiveCallSite(Unit unit);

    public abstract boolean isReflectiveCallSite(InvokeExpr invokeexpr);

    public abstract void purge();
}

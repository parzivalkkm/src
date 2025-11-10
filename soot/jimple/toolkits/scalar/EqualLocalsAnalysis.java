// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EqualLocalsAnalysis.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

public class EqualLocalsAnalysis extends ForwardFlowAnalysis
{

    public EqualLocalsAnalysis(UnitGraph g)
    {
        super(g);
        l = null;
        s = null;
    }

    public List getCopiesOfAt(Local l, Stmt s)
    {
        this.l = l;
        this.s = s;
        doAnalysis();
        FlowSet fs = (FlowSet)getFlowBefore(s);
        ArrayList aliasList = new ArrayList(fs.size());
        Object o;
        for(Iterator iterator = fs.iterator(); iterator.hasNext(); aliasList.add(o))
            o = iterator.next();

        if(!aliasList.contains(new EquivalentValue(l)))
        {
            aliasList.clear();
            aliasList.trimToSize();
        }
        return aliasList;
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        in.copy(out);
        List newDefs = new ArrayList();
        ValueBox next;
        for(Iterator iterator = unit.getDefBoxes().iterator(); iterator.hasNext(); newDefs.add(new EquivalentValue(next.getValue())))
            next = (ValueBox)iterator.next();

        if(newDefs.contains(new EquivalentValue(l)))
        {
            List existingDefStmts = new ArrayList();
            DefinitionStmt du = out.iterator();
            do
            {
                if(!du.hasNext())
                    break;
                Object o = du.next();
                if(o instanceof Stmt)
                    existingDefStmts.add((Stmt)o);
            } while(true);
            out.clear();
            EquivalentValue next;
            for(du = newDefs.iterator(); du.hasNext(); out.add(next))
                next = (EquivalentValue)du.next();

            if(unit instanceof DefinitionStmt)
            {
                du = (DefinitionStmt)unit;
                if(!du.containsInvokeExpr() && !(unit instanceof IdentityStmt))
                    out.add(new EquivalentValue(du.getRightOp()));
            }
            du = existingDefStmts.iterator();
            do
            {
                if(!du.hasNext())
                    break;
                Stmt def = (Stmt)du.next();
                List sNewDefs = new ArrayList();
                ValueBox next;
                for(Iterator iterator3 = def.getDefBoxes().iterator(); iterator3.hasNext(); sNewDefs.add(next.getValue()))
                    next = (ValueBox)iterator3.next();

                if(def instanceof DefinitionStmt)
                    if(out.contains(new EquivalentValue(((DefinitionStmt)def).getRightOp())))
                    {
                        Iterator iterator4 = sNewDefs.iterator();
                        while(iterator4.hasNext()) 
                        {
                            Value v = (Value)iterator4.next();
                            out.add(new EquivalentValue(v));
                        }
                    } else
                    {
                        Iterator iterator5 = sNewDefs.iterator();
                        while(iterator5.hasNext()) 
                        {
                            Value v = (Value)iterator5.next();
                            out.remove(new EquivalentValue(v));
                        }
                    }
            } while(true);
        } else
        if(unit instanceof DefinitionStmt)
            if(out.contains(new EquivalentValue(l)))
            {
                if(out.contains(new EquivalentValue(((DefinitionStmt)unit).getRightOp())))
                {
                    EquivalentValue ev;
                    for(Iterator iterator1 = newDefs.iterator(); iterator1.hasNext(); out.add(ev))
                        ev = (EquivalentValue)iterator1.next();

                } else
                {
                    EquivalentValue ev;
                    for(Iterator iterator2 = newDefs.iterator(); iterator2.hasNext(); out.remove(ev))
                        ev = (EquivalentValue)iterator2.next();

                }
            } else
            {
                out.add(unit);
            }
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.intersection(in2, out);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected FlowSet entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected FlowSet newInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected Local l;
    protected Stmt s;
}

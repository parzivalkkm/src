// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleConstructorFolder.java

package soot.jimple.toolkits.base;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;
import soot.util.*;

public class JimpleConstructorFolder extends BodyTransformer
{
    private class Analysis extends ForwardFlowAnalysis
    {

        protected Fact newInitialFlow()
        {
            return new Fact();
        }

        public void flowThrough(Fact in, Unit u, Fact out)
        {
            Stmt s = (Stmt)u;
            copy(in, out);
            out.setAlloc(null);
            if(JimpleConstructorFolder.isNew(s))
                out.add(JimpleConstructorFolder.lhsLocal(s), s);
            else
            if(JimpleConstructorFolder.isCopy(s))
            {
                Stmt newStmt = out.get(JimpleConstructorFolder.rhsLocal(s));
                if(newStmt != null)
                    out.add(JimpleConstructorFolder.lhsLocal(s), newStmt);
            } else
            if(JimpleConstructorFolder.isConstructor(s))
            {
                Stmt newStmt = out.get(JimpleConstructorFolder.base(s));
                if(newStmt != null)
                {
                    out.removeAll(newStmt);
                    out.setAlloc(newStmt);
                }
            }
        }

        public void copy(Fact source, Fact dest)
        {
            dest.copyFrom(source);
        }

        public void merge(Fact in1, Fact in2, Fact out)
        {
            out.mergeFrom(in1, in2);
        }

        public volatile void flowThrough(Object obj, Object obj1, Object obj2)
        {
            flowThrough((Fact)obj, (Unit)obj1, (Fact)obj2);
        }

        public volatile void copy(Object obj, Object obj1)
        {
            copy((Fact)obj, (Fact)obj1);
        }

        public volatile void merge(Object obj, Object obj1, Object obj2)
        {
            merge((Fact)obj, (Fact)obj1, (Fact)obj2);
        }

        protected volatile Object newInitialFlow()
        {
            return newInitialFlow();
        }

        final JimpleConstructorFolder this$0;

        public Analysis(DirectedGraph graph)
        {
            this$0 = JimpleConstructorFolder.this;
            super(graph);
            doAnalysis();
        }
    }

    private static class Fact
    {

        public void add(Local l, Stmt s)
        {
            varToStmt.put(l, s);
            stmtToVar.put(s, l);
        }

        public Stmt get(Local l)
        {
            return (Stmt)varToStmt.get(l);
        }

        public Set get(Stmt s)
        {
            return stmtToVar.get(s);
        }

        public void removeAll(Stmt s)
        {
            Local var;
            for(Iterator iterator = stmtToVar.get(s).iterator(); iterator.hasNext(); varToStmt.remove(var))
                var = (Local)iterator.next();

            stmtToVar.remove(s);
        }

        public Stmt alloc()
        {
            return alloc;
        }

        public void setAlloc(Stmt newAlloc)
        {
            alloc = newAlloc;
        }

        public void copyFrom(Fact in)
        {
            varToStmt = new HashMap(in.varToStmt);
            stmtToVar = new HashMultiMap(in.stmtToVar);
            alloc = in.alloc;
        }

        public void mergeFrom(Fact in1, Fact in2)
        {
            varToStmt = new HashMap();
            Local l;
            Stmt newStmt;
            for(Iterator iterator = in1.varToStmt.entrySet().iterator(); iterator.hasNext(); add(l, newStmt))
            {
                java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
                l = (Local)e.getKey();
                newStmt = (Stmt)e.getValue();
                if(in2.varToStmt.containsKey(l) && !newStmt.equals(in2.varToStmt.get(l)))
                    throw new RuntimeException("Merge of different uninitialized values; are you sure this bytecode is verifiable?");
            }

            java.util.Map.Entry e;
            for(Iterator iterator1 = in2.varToStmt.entrySet().iterator(); iterator1.hasNext(); add((Local)e.getKey(), (Stmt)e.getValue()))
                e = (java.util.Map.Entry)iterator1.next();

            Stmt alloc1 = in1.alloc;
            alloc = alloc1 == null || !alloc1.equals(in2.alloc) ? null : alloc1;
        }

        public boolean equals(Object other)
        {
            if(!(other instanceof Fact))
                return false;
            Fact o = (Fact)other;
            if(alloc == null && o.alloc != null || alloc != null && o.alloc == null)
                return false;
            else
                return (alloc == null || alloc.equals(o.alloc)) && stmtToVar.equals(o.stmtToVar);
        }

        public int hashCode()
        {
            int hash = 7;
            hash = 89 * hash + Objects.hashCode(stmtToVar);
            hash = 89 * hash + Objects.hashCode(alloc);
            return hash;
        }

        private Map varToStmt;
        private MultiMap stmtToVar;
        private Stmt alloc;

        private Fact()
        {
            varToStmt = new HashMap();
            stmtToVar = new HashMultiMap();
            alloc = null;
        }

    }


    public JimpleConstructorFolder()
    {
    }

    static Value rhs(Stmt s)
    {
        return ((AssignStmt)s).getRightOp();
    }

    static Value lhs(Stmt s)
    {
        return ((AssignStmt)s).getLeftOp();
    }

    static Local rhsLocal(Stmt s)
    {
        return (Local)rhs(s);
    }

    static Local lhsLocal(Stmt s)
    {
        return (Local)lhs(s);
    }

    static boolean isNew(Stmt s)
    {
        return (s instanceof AssignStmt) && (rhs(s) instanceof NewExpr);
    }

    static boolean isConstructor(Stmt s)
    {
        if(s instanceof InvokeStmt)
        {
            soot.jimple.InvokeExpr expr = ((InvokeStmt)s).getInvokeExpr();
            if(expr instanceof SpecialInvokeExpr)
            {
                SpecialInvokeExpr sie = (SpecialInvokeExpr)expr;
                return "<init>".equals(sie.getMethodRef().getName());
            }
        }
        return false;
    }

    static Local base(Stmt s)
    {
        InvokeStmt is = (InvokeStmt)s;
        InstanceInvokeExpr expr = (InstanceInvokeExpr)is.getInvokeExpr();
        return (Local)expr.getBase();
    }

    static void setBase(Stmt s, Local l)
    {
        InvokeStmt is = (InvokeStmt)s;
        InstanceInvokeExpr expr = (InstanceInvokeExpr)is.getInvokeExpr();
        expr.getBaseBox().setValue(l);
    }

    static boolean isCopy(Stmt s)
    {
        return (s instanceof AssignStmt) && (rhs(s) instanceof Local) && (lhs(s) instanceof Local);
    }

    public void internalTransform(Body b, String phaseName, Map options)
    {
        Analysis analysis;
        Chain units;
label0:
        {
            JimpleBody body = (JimpleBody)b;
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Folding Jimple constructors...").toString());
            analysis = new Analysis(new BriefUnitGraph(body));
            units = body.getUnits();
            Iterator iterator = units.iterator();
            Stmt s;
label1:
            do
            {
                if(iterator.hasNext())
                {
                    Unit u = (Unit)iterator.next();
                    s = (Stmt)u;
                    if(isCopy(s) || isConstructor(s))
                        continue;
                    Fact before = (Fact)analysis.getFlowBefore(s);
                    Iterator iterator1 = s.getUseBoxes().iterator();
                    Value value;
                    do
                    {
                        if(!iterator1.hasNext())
                            continue label1;
                        ValueBox usebox = (ValueBox)iterator1.next();
                        value = usebox.getValue();
                    } while(!(value instanceof Local) || before.get((Local)value) == null);
                    break;
                }
                break label0;
            } while(true);
            throw new RuntimeException((new StringBuilder()).append("Use of an unitialized value before constructor call; are you sure this bytecode is verifiable?\n ").append(s).toString());
        }
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Stmt s = (Stmt)it.next();
            if(isNew(s))
                units.remove(s);
        } while(true);
        Jimple jimp = Jimple.v();
label2:
        do
        {
            Stmt s;
            Fact before;
label3:
            do
            {
                for(Iterator it = units.snapshotIterator(); it.hasNext();)
                {
                    s = (Stmt)it.next();
                    if(!isCopy(s))
                        continue label3;
                    before = (Fact)analysis.getFlowBefore(s);
                    if(before.get(rhsLocal(s)) != null)
                        units.remove(s);
                }

                break label2;
            } while(((Fact)analysis.getFlowAfter(s)).alloc() == null);
            before = (Fact)analysis.getFlowBefore(s);
            Local baseS = base(s);
            Stmt newStmt = before.get(baseS);
            setBase(s, lhsLocal(newStmt));
            units.insertBefore(newStmt, s);
            Iterator iterator2 = before.get(newStmt).iterator();
            while(iterator2.hasNext()) 
            {
                Local l = (Local)iterator2.next();
                if(!baseS.equals(l))
                    units.insertAfter(jimp.newAssignStmt(l, baseS), s);
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/base/JimpleConstructorFolder);
    private static final boolean DEBUG_DUMP_BODIES = false;

}

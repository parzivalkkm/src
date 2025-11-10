// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EqualUsesAnalysis.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            EqualLocalsAnalysis

/**
 * @deprecated Class EqualUsesAnalysis is deprecated
 */

public class EqualUsesAnalysis extends ForwardFlowAnalysis
{

    public EqualUsesAnalysis(UnitGraph g)
    {
        super(g);
        stmtToLocal = null;
        useStmts = null;
        useLocals = null;
        boundaryStmts = null;
        redefStmts = null;
        firstUseToAliasSet = null;
        el = new EqualLocalsAnalysis(g);
    }

    public boolean areEqualUses(Stmt firstStmt, Local firstLocal, Stmt secondStmt, Local secondLocal)
    {
        return areEqualUses(firstStmt, firstLocal, secondStmt, secondLocal, ((List) (new ArrayList())));
    }

    public boolean areEqualUses(Stmt firstStmt, Local firstLocal, Stmt secondStmt, Local secondLocal, List boundaryStmts)
    {
        Map stmtToLocal = new HashMap();
        stmtToLocal.put(firstStmt, firstLocal);
        stmtToLocal.put(secondStmt, secondLocal);
        return areEqualUses(stmtToLocal, boundaryStmts);
    }

    public boolean areEqualUses(Map stmtToLocal)
    {
        return areEqualUses(stmtToLocal, ((List) (new ArrayList())));
    }

    public boolean areEqualUses(Map stmtToLocal, List boundaryStmts)
    {
        this.stmtToLocal = stmtToLocal;
        useStmts = stmtToLocal.keySet();
        useLocals = stmtToLocal.values();
        this.boundaryStmts = boundaryStmts;
        redefStmts = new ArrayList();
        firstUseToAliasSet = new HashMap();
        doAnalysis();
        for(Iterator iterator = useStmts.iterator(); iterator.hasNext();)
        {
            Stmt u = (Stmt)iterator.next();
            FlowSet fs = (FlowSet)getFlowBefore(u);
            for(Iterator iterator1 = redefStmts.iterator(); iterator1.hasNext();)
            {
                Stmt next = (Stmt)iterator1.next();
                if(fs.contains(next))
                    return false;
            }

            List aliases = null;
            Iterator iterator2 = fs.iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                Object o = iterator2.next();
                if(o instanceof List)
                    aliases = (List)o;
            } while(true);
            if(aliases != null && !aliases.contains(new EquivalentValue((Value)stmtToLocal.get(u))))
                return false;
        }

        return true;
    }

    public Map getFirstUseToAliasSet()
    {
        return firstUseToAliasSet;
    }

    protected void merge(FlowSet inSet1, FlowSet inSet2, FlowSet outSet)
    {
        inSet1.union(inSet2, outSet);
        List aliases1 = null;
        List aliases2 = null;
        Iterator iterator = outSet.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object o = iterator.next();
            if(o instanceof List)
                if(aliases1 == null)
                    aliases1 = (List)o;
                else
                    aliases2 = (List)o;
        } while(true);
        if(aliases1 != null && aliases2 != null)
        {
            outSet.remove(aliases2);
            Iterator aliasIt = aliases1.iterator();
            do
            {
                if(!aliasIt.hasNext())
                    break;
                Object o = aliasIt.next();
                if(!aliases2.contains(o))
                    aliasIt.remove();
            } while(true);
        }
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        Stmt stmt = (Stmt)unit;
        in.copy(out);
        List newDefs = new ArrayList();
        ValueBox vb;
        for(Iterator iterator = stmt.getDefBoxes().iterator(); iterator.hasNext(); newDefs.add(vb.getValue()))
            vb = (ValueBox)iterator.next();

        for(Iterator iterator1 = useLocals.iterator(); iterator1.hasNext();)
        {
            Local useLocal = (Local)iterator1.next();
            if(newDefs.contains(useLocal))
            {
                Iterator iterator5 = out.iterator();
                while(iterator5.hasNext()) 
                {
                    Object o = iterator5.next();
                    if(o instanceof Stmt)
                    {
                        Stmt s = (Stmt)o;
                        if(stmtToLocal.get(s) == useLocal)
                            redefStmts.add(stmt);
                    }
                }
            }
        }

        if(redefStmts.contains(stmt))
            out.add(stmt);
        if(boundaryStmts.contains(stmt))
            out.clear();
        if(useStmts.contains(stmt))
        {
            if(out.size() == 0)
            {
                Local l = (Local)stmtToLocal.get(stmt);
                List aliasList = el.getCopiesOfAt(l, stmt);
                if(aliasList.isEmpty())
                    aliasList.add(l);
                firstUseToAliasSet.put(stmt, new ArrayList(aliasList));
                out.add(aliasList);
            }
            out.add(stmt);
        }
        if(stmt instanceof DefinitionStmt)
        {
            List aliases = null;
            Iterator iterator2 = out.iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                Object o = iterator2.next();
                if(o instanceof List)
                    aliases = (List)o;
            } while(true);
            if(aliases != null)
                if(aliases.contains(new EquivalentValue(((DefinitionStmt)stmt).getRightOp())))
                {
                    Value v;
                    for(Iterator iterator3 = newDefs.iterator(); iterator3.hasNext(); aliases.add(new EquivalentValue(v)))
                        v = (Value)iterator3.next();

                } else
                {
                    Value v;
                    for(Iterator iterator4 = newDefs.iterator(); iterator4.hasNext(); aliases.remove(new EquivalentValue(v)))
                        v = (Value)iterator4.next();

                }
        }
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

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/EqualUsesAnalysis);
    protected final EqualLocalsAnalysis el;
    protected Map stmtToLocal;
    protected Set useStmts;
    protected Collection useLocals;
    protected List boundaryStmts;
    protected List redefStmts;
    protected Map firstUseToAliasSet;

}

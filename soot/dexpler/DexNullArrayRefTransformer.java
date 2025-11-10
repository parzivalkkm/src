// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexNullArrayRefTransformer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.LocalCreation;
import soot.jimple.toolkits.scalar.UnreachableCodeEliminator;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;

// Referenced classes of package soot.dexpler:
//            DalvikThrowAnalysis

public class DexNullArrayRefTransformer extends BodyTransformer
{

    public DexNullArrayRefTransformer()
    {
    }

    public static DexNullArrayRefTransformer v()
    {
        return new DexNullArrayRefTransformer();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        ExceptionalUnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, DalvikThrowAnalysis.v());
        LocalDefs defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(g);
        LocalCreation lc = Scene.v().createLocalCreation(body.getLocals(), "ex");
        boolean changed = false;
        Iterator unitIt = body.getUnits().snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Stmt s = (Stmt)unitIt.next();
            if(s.containsArrayRef())
            {
                Value base = s.getArrayRef().getBase();
                if(isAlwaysNullBefore(s, (Local)base, defs))
                {
                    createThrowStmt(body, s, lc);
                    changed = true;
                }
            } else
            if(s instanceof AssignStmt)
            {
                AssignStmt ass = (AssignStmt)s;
                Value rightOp = ass.getRightOp();
                if(rightOp instanceof LengthExpr)
                {
                    LengthExpr l = (LengthExpr)ass.getRightOp();
                    Value base = l.getOp();
                    if(base instanceof IntConstant)
                    {
                        IntConstant ic = (IntConstant)base;
                        if(ic.value == 0)
                        {
                            createThrowStmt(body, s, lc);
                            changed = true;
                        }
                    } else
                    if(base == NullConstant.v() || isAlwaysNullBefore(s, (Local)base, defs))
                    {
                        createThrowStmt(body, s, lc);
                        changed = true;
                    }
                }
            }
        } while(true);
        if(changed)
            UnreachableCodeEliminator.v().transform(body);
    }

    private boolean isAlwaysNullBefore(Stmt s, Local base, LocalDefs defs)
    {
        List baseDefs = defs.getDefsOfAt(base, s);
        if(baseDefs.isEmpty())
            return true;
        for(Iterator iterator = baseDefs.iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(!(u instanceof DefinitionStmt))
                return false;
            DefinitionStmt defStmt = (DefinitionStmt)u;
            if(defStmt.getRightOp() != NullConstant.v())
                return false;
        }

        return true;
    }

    private void createThrowStmt(Body body, Unit oldStmt, LocalCreation lc)
    {
        RefType tp = RefType.v("java.lang.NullPointerException");
        Local lcEx = lc.newLocal(tp);
        soot.SootMethodRef constructorRef = Scene.v().makeConstructorRef(tp.getSootClass(), Collections.singletonList(RefType.v("java.lang.String")));
        Stmt newExStmt = Jimple.v().newAssignStmt(lcEx, Jimple.v().newNewExpr(tp));
        body.getUnits().insertBefore(newExStmt, oldStmt);
        Stmt invConsStmt = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(lcEx, constructorRef, Collections.singletonList(StringConstant.v("Invalid array reference replaced by Soot"))));
        body.getUnits().insertBefore(invConsStmt, oldStmt);
        body.getUnits().swapWith(oldStmt, Jimple.v().newThrowStmt(lcEx));
    }
}

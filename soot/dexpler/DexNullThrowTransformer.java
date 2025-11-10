// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexNullThrowTransformer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.LocalCreation;

public class DexNullThrowTransformer extends BodyTransformer
{

    public DexNullThrowTransformer()
    {
    }

    public static DexNullThrowTransformer v()
    {
        return new DexNullThrowTransformer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        LocalCreation lc = Scene.v().createLocalCreation(b.getLocals(), "ex");
        Iterator unitIt = b.getUnits().snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof ThrowStmt)
            {
                ThrowStmt throwStmt = (ThrowStmt)u;
                if(throwStmt.getOp() == NullConstant.v() || throwStmt.getOp().equals(IntConstant.v(0)) || throwStmt.getOp().equals(LongConstant.v(0L)))
                    createThrowStmt(b, throwStmt, lc);
            }
        } while(true);
    }

    private void createThrowStmt(Body body, Unit oldStmt, LocalCreation lc)
    {
        RefType tp = RefType.v("java.lang.NullPointerException");
        soot.Local lcEx = lc.newLocal(tp);
        soot.SootMethodRef constructorRef = Scene.v().makeConstructorRef(tp.getSootClass(), Collections.singletonList(RefType.v("java.lang.String")));
        soot.jimple.Stmt newExStmt = Jimple.v().newAssignStmt(lcEx, Jimple.v().newNewExpr(tp));
        body.getUnits().insertBefore(newExStmt, oldStmt);
        soot.jimple.Stmt invConsStmt = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(lcEx, constructorRef, Collections.singletonList(StringConstant.v("Null throw statement replaced by Soot"))));
        body.getUnits().insertBefore(invConsStmt, oldStmt);
        body.getUnits().swapWith(oldStmt, Jimple.v().newThrowStmt(lcEx));
    }
}

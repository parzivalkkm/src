// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Validate.java

package soot.dexpler.typing;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.*;
import soot.toolkits.scalar.*;
import soot.util.Chain;

public class Validate
{

    public Validate()
    {
    }

    public static void validateArrays(Body b)
    {
        Set definitions = new HashSet();
        Set unitWithArrayRef = new HashSet();
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(u instanceof DefinitionStmt)
            {
                DefinitionStmt s = (DefinitionStmt)u;
                definitions.add(s);
            }
            List uses = u.getUseBoxes();
            Iterator iterator2 = uses.iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox vb = (ValueBox)iterator2.next();
                Value v = vb.getValue();
                if(v instanceof ArrayRef)
                    unitWithArrayRef.add(u);
            }
        }

        LocalDefs localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(b, true);
        Set toReplace = new HashSet();
        Iterator iterator1 = unitWithArrayRef.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            boolean ok = false;
            List uses = u.getUseBoxes();
            Iterator iterator4 = uses.iterator();
label0:
            do
            {
                Value v;
                do
                {
                    if(!iterator4.hasNext())
                        break label0;
                    ValueBox vb = (ValueBox)iterator4.next();
                    v = vb.getValue();
                } while(!(v instanceof ArrayRef));
                ArrayRef ar = (ArrayRef)v;
                Local base = (Local)ar.getBase();
                List defs = localDefs.getDefsOfAt(base, u);
                Set alreadyHandled = new HashSet();
                boolean isMore;
label1:
                do
                {
                    isMore = false;
                    Iterator iterator6 = defs.iterator();
                    Unit d;
                    Value r;
                    do
                    {
                        do
                        {
                            if(!iterator6.hasNext())
                                continue label1;
                            d = (Unit)iterator6.next();
                        } while(alreadyHandled.contains(d) || !(d instanceof AssignStmt));
                        AssignStmt ass = (AssignStmt)d;
                        r = ass.getRightOp();
                        if(r instanceof Local)
                        {
                            defs.addAll(localDefs.getDefsOfAt((Local)r, d));
                            alreadyHandled.add(d);
                            isMore = true;
                            continue label1;
                        }
                    } while(!(r instanceof ArrayRef));
                    ArrayRef arrayRef = (ArrayRef)r;
                    Local l = (Local)arrayRef.getBase();
                    defs.addAll(localDefs.getDefsOfAt(l, d));
                    alreadyHandled.add(d);
                    isMore = true;
                } while(isMore);
                Iterator iterator5 = defs.iterator();
                do
                {
                    if(!iterator5.hasNext())
                        break;
                    Unit def = (Unit)iterator5.next();
                    Value r = null;
                    if(def instanceof IdentityStmt)
                    {
                        IdentityStmt idstmt = (IdentityStmt)def;
                        r = idstmt.getRightOp();
                    } else
                    if(def instanceof AssignStmt)
                    {
                        AssignStmt assStmt = (AssignStmt)def;
                        r = assStmt.getRightOp();
                    } else
                    {
                        throw new RuntimeException((new StringBuilder()).append("error: definition statement not an IdentityStmt nor an AssignStmt! ").append(def).toString());
                    }
                    Type t = null;
                    if(r instanceof InvokeExpr)
                    {
                        InvokeExpr ie = (InvokeExpr)r;
                        t = ie.getType();
                        if(t instanceof ArrayType)
                            ok = true;
                    } else
                    if(r instanceof FieldRef)
                    {
                        FieldRef ref = (FieldRef)r;
                        t = ref.getType();
                        if(t instanceof ArrayType)
                            ok = true;
                    } else
                    if(r instanceof IdentityRef)
                    {
                        IdentityRef ir = (IdentityRef)r;
                        t = ir.getType();
                        if(t instanceof ArrayType)
                            ok = true;
                    } else
                    if(r instanceof CastExpr)
                    {
                        CastExpr c = (CastExpr)r;
                        t = c.getType();
                        if(t instanceof ArrayType)
                            ok = true;
                    } else
                    if(!(r instanceof ArrayRef))
                        if(r instanceof NewArrayExpr)
                            ok = true;
                        else
                        if(!(r instanceof Local) && !(r instanceof Constant))
                            throw new RuntimeException((new StringBuilder()).append("error: unknown right hand side of definition stmt ").append(def).toString());
                } while(!ok);
            } while(!ok);
            if(!ok)
                toReplace.add(u);
        } while(true);
        int i = 0;
        Unit initLocalUnit;
        Unit initMethod;
        for(Iterator iterator3 = toReplace.iterator(); iterator3.hasNext(); b.getUnits().insertBefore(initLocalUnit, initMethod))
        {
            Unit u = (Unit)iterator3.next();
            System.out.println((new StringBuilder()).append("warning: incorrect array def, replacing unit ").append(u).toString());
            RefType throwableType = RefType.v("java.lang.Throwable");
            Local ttt = Jimple.v().newLocal((new StringBuilder()).append("ttt_").append(++i).toString(), throwableType);
            b.getLocals().add(ttt);
            Value r = Jimple.v().newNewExpr(throwableType);
            initLocalUnit = Jimple.v().newAssignStmt(ttt, r);
            List pTypes = new ArrayList();
            pTypes.add("java.lang.String");
            boolean isStatic = false;
            SootMethodRef mRef = makeMethodRef("java.lang.Throwable", "<init>", "", pTypes, isStatic);
            List parameters = new ArrayList();
            parameters.add(StringConstant.v("Soot updated this instruction"));
            InvokeExpr ie = Jimple.v().newSpecialInvokeExpr(ttt, mRef, parameters);
            initMethod = Jimple.v().newInvokeStmt(ie);
            Unit newUnit = Jimple.v().newThrowStmt(ttt);
            b.getUnits().swapWith(u, newUnit);
            b.getUnits().insertBefore(initMethod, newUnit);
        }

        DeadAssignmentEliminator.v().transform(b);
        UnusedLocalEliminator.v().transform(b);
        NopEliminator.v().transform(b);
        UnreachableCodeEliminator.v().transform(b);
    }

    public static SootMethodRef makeMethodRef(String cName, String mName, String rType, List pTypes, boolean isStatic)
    {
        SootClass sc = SootResolver.v().makeClassRef(cName);
        Type returnType = null;
        if(rType == "")
            returnType = VoidType.v();
        else
            returnType = RefType.v(rType);
        List parameterTypes = new ArrayList();
        String p;
        for(Iterator iterator = pTypes.iterator(); iterator.hasNext(); parameterTypes.add(RefType.v(p)))
            p = (String)iterator.next();

        return Scene.v().makeMethodRef(sc, mName, parameterTypes, returnType, isStatic);
    }
}

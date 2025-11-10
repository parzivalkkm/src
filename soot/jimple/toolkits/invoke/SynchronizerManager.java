// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizerManager.java

package soot.jimple.toolkits.invoke;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.shimple.Shimple;
import soot.shimple.ShimpleBody;
import soot.util.Chain;

public class SynchronizerManager
{

    public SynchronizerManager(soot.Singletons.Global g)
    {
        classToClassField = new HashMap();
    }

    public static SynchronizerManager v()
    {
        return G.v().soot_jimple_toolkits_invoke_SynchronizerManager();
    }

    public Local addStmtsToFetchClassBefore(JimpleBody b, Stmt target)
    {
        return addStmtsToFetchClassBefore(((Body) (b)), target, false);
    }

    public Local addStmtsToFetchClassBefore(ShimpleBody b, Stmt target)
    {
        return addStmtsToFetchClassBefore(((Body) (b)), target, true);
    }

    Local addStmtsToFetchClassBefore(Body b, Stmt target)
    {
        if(!$assertionsDisabled && !(b instanceof JimpleBody) && !(b instanceof ShimpleBody))
            throw new AssertionError();
        else
            return addStmtsToFetchClassBefore(b, target, b instanceof ShimpleBody);
    }

    private Local addStmtsToFetchClassBefore(Body b, Stmt target, boolean createNewAsShimple)
    {
        SootClass sc = b.getMethod().getDeclaringClass();
        SootField classCacher = (SootField)classToClassField.get(sc);
        if(classCacher == null)
        {
            String n;
            for(n = (new StringBuilder()).append("class$").append(sc.getName().replace('.', '$')).toString(); sc.declaresFieldByName(n); n = (new StringBuilder()).append('_').append(n).toString());
            classCacher = Scene.v().makeSootField(n, RefType.v("java.lang.Class"), 8);
            sc.addField(classCacher);
            classToClassField.put(sc, classCacher);
        }
        Chain locals = b.getLocals();
        String lName = "$uniqueClass";
        do
        {
            boolean oops = false;
            Iterator iterator = locals.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Local jbLocal = (Local)iterator.next();
                if(lName.equals(jbLocal.getName()))
                    oops = true;
            } while(true);
            if(oops)
            {
                lName = (new StringBuilder()).append('_').append(lName).toString();
            } else
            {
                Jimple jimp = Jimple.v();
                Local l = jimp.newLocal(lName, RefType.v("java.lang.Class"));
                locals.add(l);
                Chain units = b.getUnits();
                units.insertBefore(jimp.newAssignStmt(l, jimp.newStaticFieldRef(classCacher.makeRef())), target);
                units.insertBefore(jimp.newIfStmt(jimp.newNeExpr(l, NullConstant.v()), target), target);
                units.insertBefore(jimp.newAssignStmt(l, jimp.newStaticInvokeExpr(getClassFetcherFor(sc, createNewAsShimple).makeRef(), Collections.singletonList(StringConstant.v(sc.getName())))), target);
                units.insertBefore(jimp.newAssignStmt(jimp.newStaticFieldRef(classCacher.makeRef()), l), target);
                return l;
            }
        } while(true);
    }

    public SootMethod getClassFetcherFor(SootClass c)
    {
        return getClassFetcherFor(c, false);
    }

    public SootMethod getClassFetcherFor(SootClass c, boolean createNewAsShimple)
    {
        String prefix = (new StringBuilder()).append('<').append(c.getName().replace('.', '$')).append(": java.lang.Class ").toString();
        String methodName = "class$";
        do
        {
            SootMethod m = c.getMethodByNameUnsafe(methodName);
            if(m == null)
                return createClassFetcherFor(c, methodName, createNewAsShimple);
            if((new StringBuilder()).append(prefix).append(methodName).append("(java.lang.String)>").toString().equals(m.getSignature()))
            {
                Iterator unitsIt = m.retrieveActiveBody().getUnits().iterator();
                if(unitsIt.hasNext())
                {
                    Stmt s = (Stmt)unitsIt.next();
                    if(s instanceof IdentityStmt)
                    {
                        IdentityStmt is = (IdentityStmt)s;
                        Value ro = is.getRightOp();
                        if((ro instanceof ParameterRef) && ((ParameterRef)ro).getIndex() == 0 && unitsIt.hasNext())
                        {
                            s = (Stmt)unitsIt.next();
                            if(s instanceof AssignStmt)
                            {
                                AssignStmt as = (AssignStmt)s;
                                if((new StringBuilder()).append(".staticinvoke <java.lang.Class: java.lang.Class forName(java.lang.String)>(").append(is.getLeftOp()).append(")").toString().equals(as.getRightOp().toString()) && unitsIt.hasNext())
                                {
                                    s = (Stmt)unitsIt.next();
                                    if((s instanceof ReturnStmt) && ((ReturnStmt)s).getOp().equivTo(as.getLeftOp()))
                                        return m;
                                }
                            }
                        }
                    }
                }
            }
            methodName = (new StringBuilder()).append('_').append(methodName).toString();
        } while(true);
    }

    public SootMethod createClassFetcherFor(SootClass c, String methodName)
    {
        return createClassFetcherFor(c, methodName, false);
    }

    public SootMethod createClassFetcherFor(SootClass c, String methodName, boolean createNewAsShimple)
    {
        RefType refTyString = RefType.v("java.lang.String");
        RefType refTypeClass = RefType.v("java.lang.Class");
        Scene scene = Scene.v();
        SootMethod method = scene.makeSootMethod(methodName, Collections.singletonList(refTyString), refTypeClass, 8);
        c.addMethod(method);
        Jimple jimp = Jimple.v();
        Body body = jimp.newBody(method);
        RefType refTypeClassNotFoundException = RefType.v("java.lang.ClassNotFoundException");
        RefType refTypeNoClassDefFoundError = RefType.v("java.lang.NoClassDefFoundError");
        Chain locals = body.getLocals();
        Local l_r0;
        locals.add(l_r0 = jimp.newLocal("r0", refTyString));
        Local l_r1;
        locals.add(l_r1 = jimp.newLocal("r1", refTypeClassNotFoundException));
        Local l_r2;
        locals.add(l_r2 = jimp.newLocal("$r2", refTypeClass));
        Local l_r3;
        locals.add(l_r3 = jimp.newLocal("$r3", refTypeClassNotFoundException));
        Local l_r4;
        locals.add(l_r4 = jimp.newLocal("$r4", refTypeNoClassDefFoundError));
        Local l_r5;
        locals.add(l_r5 = jimp.newLocal("$r5", refTyString));
        Chain units = body.getUnits();
        units.add(jimp.newIdentityStmt(l_r0, jimp.newParameterRef(refTyString, 0)));
        AssignStmt asi = jimp.newAssignStmt(l_r2, jimp.newStaticInvokeExpr(scene.getMethod("<java.lang.Class: java.lang.Class forName(java.lang.String)>").makeRef(), Collections.singletonList(l_r0)));
        units.add(asi);
        units.add(jimp.newReturnStmt(l_r2));
        Stmt handlerStart = jimp.newIdentityStmt(l_r3, jimp.newCaughtExceptionRef());
        units.add(handlerStart);
        units.add(jimp.newAssignStmt(l_r1, l_r3));
        units.add(jimp.newAssignStmt(l_r4, jimp.newNewExpr(refTypeNoClassDefFoundError)));
        units.add(jimp.newAssignStmt(l_r5, jimp.newVirtualInvokeExpr(l_r1, scene.getMethod("<java.lang.Throwable: java.lang.String getMessage()>").makeRef(), Collections.emptyList())));
        units.add(jimp.newInvokeStmt(jimp.newSpecialInvokeExpr(l_r4, scene.getMethod("<java.lang.NoClassDefFoundError: void <init>(java.lang.String)>").makeRef(), Collections.singletonList(l_r5))));
        units.add(jimp.newThrowStmt(l_r4));
        body.getTraps().add(jimp.newTrap(refTypeClassNotFoundException.getSootClass(), asi, handlerStart, handlerStart));
        if(createNewAsShimple)
            body = Shimple.v().newBody(body);
        method.setActiveBody(body);
        return method;
    }

    public void synchronizeStmtOn(Stmt stmt, JimpleBody b, Local lock)
    {
        synchronizeStmtOn(stmt, ((Body) (b)), lock);
    }

    public void synchronizeStmtOn(Stmt stmt, ShimpleBody b, Local lock)
    {
        synchronizeStmtOn(stmt, ((Body) (b)), lock);
    }

    void synchronizeStmtOn(Stmt stmt, Body b, Local lock)
    {
        if(!$assertionsDisabled && !(b instanceof JimpleBody) && !(b instanceof ShimpleBody))
        {
            throw new AssertionError();
        } else
        {
            Jimple jimp = Jimple.v();
            Chain units = b.getUnits();
            units.insertBefore(jimp.newEnterMonitorStmt(lock), stmt);
            Stmt exitMon = jimp.newExitMonitorStmt(lock);
            units.insertAfter(exitMon, stmt);
            Stmt newGoto = jimp.newGotoStmt((Unit)units.getSuccOf(exitMon));
            units.insertAfter(newGoto, exitMon);
            Local eRef = jimp.newLocal("__exception", Scene.v().getBaseExceptionType());
            b.getLocals().add(eRef);
            List l = new ArrayList();
            Stmt handlerStmt = jimp.newIdentityStmt(eRef, jimp.newCaughtExceptionRef());
            l.add(handlerStmt);
            l.add((Unit)exitMon.clone());
            l.add(jimp.newThrowStmt(eRef));
            units.insertAfter(l, newGoto);
            b.getTraps().addFirst(jimp.newTrap(Scene.v().getSootClass(Scene.v().getBaseExceptionType().toString()), stmt, (Unit)units.getSuccOf(stmt), handlerStmt));
            return;
        }
    }

    public HashMap classToClassField;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/invoke/SynchronizerManager.desiredAssertionStatus();

}

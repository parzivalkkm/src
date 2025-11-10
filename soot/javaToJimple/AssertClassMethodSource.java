// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssertClassMethodSource.java

package soot.javaToJimple;

import java.util.ArrayList;
import soot.*;
import soot.jimple.Jimple;
import soot.jimple.Stmt;
import soot.tagkit.ThrowCreatedByCompilerTag;
import soot.util.Chain;

public class AssertClassMethodSource
    implements MethodSource
{

    public AssertClassMethodSource()
    {
    }

    public Body getBody(SootMethod sootMethod, String phaseName)
    {
        Body classBody = Jimple.v().newBody(sootMethod);
        soot.jimple.ParameterRef paramRef = Jimple.v().newParameterRef(RefType.v("java.lang.String"), 0);
        soot.Local paramLocal = Jimple.v().newLocal("$r0", RefType.v("java.lang.String"));
        classBody.getLocals().add(paramLocal);
        Stmt stmt = Jimple.v().newIdentityStmt(paramLocal, paramRef);
        classBody.getUnits().add(stmt);
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(RefType.v("java.lang.String"));
        soot.SootMethodRef methodToInvoke = Scene.v().makeMethodRef(Scene.v().getSootClass("java.lang.Class"), "forName", paramTypes, RefType.v("java.lang.Class"), true);
        soot.Local invokeLocal = Jimple.v().newLocal("$r1", RefType.v("java.lang.Class"));
        classBody.getLocals().add(invokeLocal);
        ArrayList params = new ArrayList();
        params.add(paramLocal);
        soot.jimple.Expr invokeExpr = Jimple.v().newStaticInvokeExpr(methodToInvoke, params);
        Stmt assign = Jimple.v().newAssignStmt(invokeLocal, invokeExpr);
        classBody.getUnits().add(assign);
        Stmt retStmt = Jimple.v().newReturnStmt(invokeLocal);
        classBody.getUnits().add(retStmt);
        soot.Local catchRefLocal = Jimple.v().newLocal("$r2", RefType.v("java.lang.ClassNotFoundException"));
        classBody.getLocals().add(catchRefLocal);
        soot.jimple.CaughtExceptionRef caughtRef = Jimple.v().newCaughtExceptionRef();
        Stmt caughtIdentity = Jimple.v().newIdentityStmt(catchRefLocal, caughtRef);
        classBody.getUnits().add(caughtIdentity);
        soot.Local noClassDefLocal = Jimple.v().newLocal("$r3", RefType.v("java.lang.NoClassDefFoundError"));
        classBody.getLocals().add(noClassDefLocal);
        soot.jimple.Expr newExpr = Jimple.v().newNewExpr(RefType.v("java.lang.NoClassDefFoundError"));
        Stmt noClassDefAssign = Jimple.v().newAssignStmt(noClassDefLocal, newExpr);
        classBody.getUnits().add(noClassDefAssign);
        paramTypes = new ArrayList();
        soot.SootMethodRef initMethToInvoke = Scene.v().makeMethodRef(Scene.v().getSootClass("java.lang.NoClassDefFoundError"), "<init>", paramTypes, VoidType.v(), false);
        params = new ArrayList();
        soot.jimple.Expr initInvoke = Jimple.v().newSpecialInvokeExpr(noClassDefLocal, initMethToInvoke, params);
        Stmt initStmt = Jimple.v().newInvokeStmt(initInvoke);
        classBody.getUnits().add(initStmt);
        soot.Local throwLocal = Jimple.v().newLocal("$r4", RefType.v("java.lang.Throwable"));
        classBody.getLocals().add(throwLocal);
        paramTypes = new ArrayList();
        paramTypes.add(RefType.v("java.lang.Throwable"));
        params = new ArrayList();
        params.add(catchRefLocal);
        soot.SootMethodRef messageMethToInvoke = Scene.v().makeMethodRef(Scene.v().getSootClass("java.lang.Throwable"), "initCause", paramTypes, RefType.v("java.lang.Throwable"), false);
        soot.jimple.Expr messageInvoke = Jimple.v().newVirtualInvokeExpr(noClassDefLocal, messageMethToInvoke, params);
        Stmt messageAssign = Jimple.v().newAssignStmt(throwLocal, messageInvoke);
        classBody.getUnits().add(messageAssign);
        Stmt throwStmt = Jimple.v().newThrowStmt(throwLocal);
        throwStmt.addTag(new ThrowCreatedByCompilerTag());
        classBody.getUnits().add(throwStmt);
        soot.Trap trap = Jimple.v().newTrap(Scene.v().getSootClass("java.lang.ClassNotFoundException"), assign, retStmt, caughtIdentity);
        classBody.getTraps().add(trap);
        return classBody;
    }
}

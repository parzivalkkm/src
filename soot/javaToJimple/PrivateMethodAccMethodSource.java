// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrivateMethodAccMethodSource.java

package soot.javaToJimple;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import polyglot.types.Flags;
import polyglot.types.MethodInstance;
import polyglot.types.Type;
import soot.Body;
import soot.Local;
import soot.LocalGenerator;
import soot.MethodSource;
import soot.RefType;
import soot.Scene;
import soot.SootMethod;
import soot.SootMethodRef;
import soot.UnitPatchingChain;
import soot.VoidType;
import soot.jimple.InvokeExpr;
import soot.jimple.Jimple;
import soot.jimple.ParameterRef;
import soot.jimple.Stmt;

// Referenced classes of package soot.javaToJimple:
//            Util

public class PrivateMethodAccMethodSource
    implements MethodSource
{

    public PrivateMethodAccMethodSource(MethodInstance methInst)
    {
        methodInst = methInst;
    }

    public void setMethodInst(MethodInstance mi)
    {
        methodInst = mi;
    }

    private boolean isCallParamType(soot.Type sootType)
    {
        for(Iterator it = methodInst.formalTypes().iterator(); it.hasNext();)
        {
            soot.Type compareType = Util.getSootType((Type)it.next());
            if(compareType.equals(sootType))
                return true;
        }

        return false;
    }

    public Body getBody(SootMethod sootMethod, String phaseName)
    {
        Body body = Jimple.v().newBody(sootMethod);
        LocalGenerator lg = Scene.v().createLocalGenerator(body);
        Local base = null;
        ArrayList methParams = new ArrayList();
        ArrayList methParamsTypes = new ArrayList();
        Iterator paramIt = sootMethod.getParameterTypes().iterator();
        for(int paramCounter = 0; paramIt.hasNext(); paramCounter++)
        {
            soot.Type sootType = (soot.Type)paramIt.next();
            Local paramLocal = lg.generateLocal(sootType);
            ParameterRef paramRef = Jimple.v().newParameterRef(sootType, paramCounter);
            Stmt stmt = Jimple.v().newIdentityStmt(paramLocal, paramRef);
            body.getUnits().add(stmt);
            if(!isCallParamType(sootType))
            {
                base = paramLocal;
            } else
            {
                methParams.add(paramLocal);
                methParamsTypes.add(paramLocal.getType());
            }
        }

        soot.Type type = Util.getSootType(methodInst.returnType());
        Local returnLocal = null;
        if(!(type instanceof VoidType))
            returnLocal = lg.generateLocal(type);
        SootMethodRef meth = Scene.v().makeMethodRef(((RefType)Util.getSootType(methodInst.container())).getSootClass(), methodInst.name(), methParamsTypes, Util.getSootType(methodInst.returnType()), methodInst.flags().isStatic());
        InvokeExpr invoke = null;
        if(methodInst.flags().isStatic())
            invoke = Jimple.v().newStaticInvokeExpr(meth, methParams);
        else
            invoke = Jimple.v().newSpecialInvokeExpr(base, meth, methParams);
        Stmt stmt = null;
        if(!(type instanceof VoidType))
            stmt = Jimple.v().newAssignStmt(returnLocal, invoke);
        else
            stmt = Jimple.v().newInvokeStmt(invoke);
        body.getUnits().add(stmt);
        Stmt retStmt = null;
        if(!(type instanceof VoidType))
            retStmt = Jimple.v().newReturnStmt(returnLocal);
        else
            retStmt = Jimple.v().newReturnVoidStmt();
        body.getUnits().add(retStmt);
        return body;
    }

    private MethodInstance methodInst;
}

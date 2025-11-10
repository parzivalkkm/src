// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrivateFieldSetMethodSource.java

package soot.javaToJimple;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.*;

public class PrivateFieldSetMethodSource
    implements MethodSource
{

    public PrivateFieldSetMethodSource(Type fieldType, String fieldName, boolean isStatic)
    {
        this.fieldType = fieldType;
        this.fieldName = fieldName;
        this.isStatic = isStatic;
    }

    public Body getBody(SootMethod sootMethod, String phaseName)
    {
        Body body = Jimple.v().newBody(sootMethod);
        LocalGenerator lg = Scene.v().createLocalGenerator(body);
        Local fieldBase = null;
        Local assignLocal = null;
        int paramCounter = 0;
        for(Iterator paramIt = sootMethod.getParameterTypes().iterator(); paramIt.hasNext();)
        {
            Type sootType = (Type)paramIt.next();
            Local paramLocal = lg.generateLocal(sootType);
            ParameterRef paramRef = Jimple.v().newParameterRef(sootType, paramCounter);
            Stmt stmt = Jimple.v().newIdentityStmt(paramLocal, paramRef);
            body.getUnits().add(stmt);
            if(paramCounter == 0)
                fieldBase = paramLocal;
            assignLocal = paramLocal;
            paramCounter++;
        }

        SootFieldRef field = Scene.v().makeFieldRef(sootMethod.getDeclaringClass(), fieldName, fieldType, isStatic);
        FieldRef fieldRef = null;
        if(isStatic)
            fieldRef = Jimple.v().newStaticFieldRef(field);
        else
            fieldRef = Jimple.v().newInstanceFieldRef(fieldBase, field);
        soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(fieldRef, assignLocal);
        body.getUnits().add(assign);
        Stmt retStmt = Jimple.v().newReturnStmt(assignLocal);
        body.getUnits().add(retStmt);
        return body;
    }

    private final Type fieldType;
    private final String fieldName;
    private final boolean isStatic;
}

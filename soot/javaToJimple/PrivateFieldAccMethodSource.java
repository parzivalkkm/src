// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrivateFieldAccMethodSource.java

package soot.javaToJimple;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.FieldRef;
import soot.jimple.Jimple;

public class PrivateFieldAccMethodSource
    implements MethodSource
{

    public PrivateFieldAccMethodSource(Type fieldType, String fieldName, boolean isStatic, SootClass classToInvoke)
    {
        this.fieldType = fieldType;
        this.fieldName = fieldName;
        this.isStatic = isStatic;
        this.classToInvoke = classToInvoke;
    }

    public Body getBody(SootMethod sootMethod, String phaseName)
    {
        Body body = Jimple.v().newBody(sootMethod);
        LocalGenerator lg = Scene.v().createLocalGenerator(body);
        Local fieldBase = null;
        for(Iterator paramIt = sootMethod.getParameterTypes().iterator(); paramIt.hasNext();)
        {
            Type sootType = (Type)paramIt.next();
            Local paramLocal = lg.generateLocal(sootType);
            soot.jimple.ParameterRef paramRef = Jimple.v().newParameterRef(sootType, 0);
            soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(paramLocal, paramRef);
            body.getUnits().add(stmt);
            fieldBase = paramLocal;
        }

        Local fieldLocal = lg.generateLocal(fieldType);
        SootFieldRef field = Scene.v().makeFieldRef(classToInvoke, fieldName, fieldType, isStatic);
        FieldRef fieldRef = null;
        if(isStatic)
            fieldRef = Jimple.v().newStaticFieldRef(field);
        else
            fieldRef = Jimple.v().newInstanceFieldRef(fieldBase, field);
        soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(fieldLocal, fieldRef);
        body.getUnits().add(assign);
        soot.jimple.Stmt retStmt = Jimple.v().newReturnStmt(fieldLocal);
        body.getUnits().add(retStmt);
        return body;
    }

    private final Type fieldType;
    private final String fieldName;
    private final boolean isStatic;
    private final SootClass classToInvoke;
}

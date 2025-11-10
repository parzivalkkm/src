// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnonInitBodyBuilder.java

package soot.javaToJimple;

import java.util.*;
import polyglot.types.ClassType;
import soot.*;
import soot.jimple.*;
import soot.tagkit.EnclosingTag;
import soot.tagkit.QualifyingTag;
import soot.util.Chain;

// Referenced classes of package soot.javaToJimple:
//            JimpleBodyBuilder, AnonClassInitMethodSource, Util

public class AnonInitBodyBuilder extends JimpleBodyBuilder
{

    public AnonInitBodyBuilder()
    {
    }

    public JimpleBody createBody(SootMethod sootMethod)
    {
        body = Jimple.v().newBody(sootMethod);
        lg = Scene.v().createLocalGenerator(body);
        AnonClassInitMethodSource acims = (AnonClassInitMethodSource)body.getMethod().getSource();
        ArrayList fields = acims.getFinalsList();
        boolean inStaticMethod = acims.inStaticMethod();
        boolean isSubType = acims.isSubType();
        Type superOuterType = acims.superOuterType();
        Type thisOuterType = acims.thisOuterType();
        ArrayList fieldInits = acims.getFieldInits();
        Type outerClassType = acims.outerClassType();
        ClassType polyglotType = acims.polyglotType();
        ClassType anonType = acims.anonType();
        boolean hasOuterRef = ((AnonClassInitMethodSource)body.getMethod().getSource()).hasOuterRef();
        boolean hasQualifier = ((AnonClassInitMethodSource)body.getMethod().getSource()).hasQualifier();
        RefType type = sootMethod.getDeclaringClass().getType();
        specialThisLocal = Jimple.v().newLocal("this", type);
        body.getLocals().add(specialThisLocal);
        ThisRef thisRef = Jimple.v().newThisRef(type);
        Stmt thisStmt = Jimple.v().newIdentityStmt(specialThisLocal, thisRef);
        body.getUnits().add(thisStmt);
        ArrayList invokeList = new ArrayList();
        ArrayList invokeTypeList = new ArrayList();
        int numParams = sootMethod.getParameterCount();
        int numFinals = 0;
        if(fields != null)
            numFinals = fields.size();
        int startFinals = numParams - numFinals;
        ArrayList paramsForFinals = new ArrayList();
        Local outerLocal = null;
        Local qualifierLocal = null;
        Iterator fIt = sootMethod.getParameterTypes().iterator();
        for(int counter = 0; fIt.hasNext(); counter++)
        {
            Type fType = (Type)fIt.next();
            Local local = Jimple.v().newLocal((new StringBuilder()).append("r").append(counter).toString(), fType);
            body.getLocals().add(local);
            ParameterRef paramRef = Jimple.v().newParameterRef(fType, counter);
            Stmt stmt = Jimple.v().newIdentityStmt(local, paramRef);
            int realArgs = 0;
            if(hasOuterRef && counter == 0)
            {
                outerLocal = local;
                realArgs = 1;
                stmt.addTag(new EnclosingTag());
            }
            if(hasOuterRef && hasQualifier && counter == 1)
            {
                qualifierLocal = local;
                realArgs = 2;
                invokeList.add(qualifierLocal);
                stmt.addTag(new QualifyingTag());
            } else
            if(!hasOuterRef && hasQualifier && counter == 0)
            {
                qualifierLocal = local;
                realArgs = 1;
                invokeList.add(qualifierLocal);
                stmt.addTag(new QualifyingTag());
            }
            if(counter >= realArgs && counter < startFinals)
            {
                invokeTypeList.add(fType);
                invokeList.add(local);
            } else
            if(counter >= startFinals)
                paramsForFinals.add(local);
            body.getUnits().add(stmt);
        }

        SootClass superClass = sootMethod.getDeclaringClass().getSuperclass();
        if(needsOuterClassRef(polyglotType))
            invokeTypeList.add(0, superOuterType);
        SootMethodRef callMethod = Scene.v().makeMethodRef(sootMethod.getDeclaringClass().getSuperclass(), "<init>", invokeTypeList, VoidType.v(), false);
        if(!hasQualifier && needsOuterClassRef(polyglotType))
            if(isSubType)
                invokeList.add(0, outerLocal);
            else
                invokeList.add(0, Util.getThisGivenOuter(superOuterType, new HashMap(), body, Scene.v().createLocalGenerator(body), outerLocal));
        InvokeExpr invoke = Jimple.v().newSpecialInvokeExpr(specialThisLocal, callMethod, invokeList);
        Stmt invokeStmt = Jimple.v().newInvokeStmt(invoke);
        body.getUnits().add(invokeStmt);
        if(!inStaticMethod && needsOuterClassRef(anonType))
        {
            soot.SootFieldRef field = Scene.v().makeFieldRef(sootMethod.getDeclaringClass(), "this$0", outerClassType, false);
            soot.jimple.InstanceFieldRef ref = Jimple.v().newInstanceFieldRef(specialThisLocal, field);
            soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(ref, outerLocal);
            body.getUnits().add(assign);
        }
        if(fields != null)
        {
            Iterator finalsIt = paramsForFinals.iterator();
            soot.jimple.AssignStmt pAssign;
            for(Iterator fieldsIt = fields.iterator(); finalsIt.hasNext() && fieldsIt.hasNext(); body.getUnits().add(pAssign))
            {
                Local pLocal = (Local)finalsIt.next();
                SootField pField = (SootField)fieldsIt.next();
                soot.jimple.FieldRef pRef = Jimple.v().newInstanceFieldRef(specialThisLocal, pField.makeRef());
                pAssign = Jimple.v().newAssignStmt(pRef, pLocal);
            }

        }
        if(fieldInits != null)
            handleFieldInits(fieldInits);
        ArrayList staticBlocks = ((AnonClassInitMethodSource)body.getMethod().getSource()).getInitializerBlocks();
        if(staticBlocks != null)
            handleStaticBlocks(staticBlocks);
        soot.jimple.ReturnVoidStmt retStmt = Jimple.v().newReturnVoidStmt();
        body.getUnits().add(retStmt);
        return body;
    }
}

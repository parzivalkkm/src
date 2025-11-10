// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolyglotMethodSource.java

package soot.javaToJimple;

import java.util.*;
import polyglot.ast.Block;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

// Referenced classes of package soot.javaToJimple:
//            InnerClassInfo, AbstractJimpleBodyBuilder, InitialResolver

public class PolyglotMethodSource
    implements MethodSource
{

    public PolyglotMethodSource()
    {
        hasAssert = false;
        block = null;
        formals = null;
    }

    public PolyglotMethodSource(Block block, List formals)
    {
        hasAssert = false;
        this.block = block;
        this.formals = formals;
    }

    public Body getBody(SootMethod sm, String phaseName)
    {
        soot.jimple.JimpleBody jb = ajbb.createJimpleBody(block, formals, sm);
        PackManager.v().getPack("jj").apply(jb);
        return jb;
    }

    public void setJBB(AbstractJimpleBodyBuilder ajbb)
    {
        this.ajbb = ajbb;
    }

    public void setFieldInits(ArrayList fieldInits)
    {
        this.fieldInits = fieldInits;
    }

    public void setStaticFieldInits(ArrayList staticFieldInits)
    {
        this.staticFieldInits = staticFieldInits;
    }

    public ArrayList getFieldInits()
    {
        return fieldInits;
    }

    public ArrayList getStaticFieldInits()
    {
        return staticFieldInits;
    }

    public void setStaticInitializerBlocks(ArrayList staticInits)
    {
        staticInitializerBlocks = staticInits;
    }

    public void setInitializerBlocks(ArrayList inits)
    {
        initializerBlocks = inits;
    }

    public ArrayList getStaticInitializerBlocks()
    {
        return staticInitializerBlocks;
    }

    public ArrayList getInitializerBlocks()
    {
        return initializerBlocks;
    }

    public void setOuterClassThisInit(Local l)
    {
        outerClassThisInit = l;
    }

    public Local getOuterClassThisInit()
    {
        return outerClassThisInit;
    }

    public boolean hasAssert()
    {
        return hasAssert;
    }

    public void hasAssert(boolean val)
    {
        hasAssert = val;
    }

    public void addAssertInits(Body body)
    {
        SootClass assertStatusClass = body.getMethod().getDeclaringClass();
        for(HashMap innerMap = InitialResolver.v().getInnerClassInfoMap(); innerMap != null && innerMap.containsKey(assertStatusClass); assertStatusClass = ((InnerClassInfo)innerMap.get(assertStatusClass)).getOuterClass());
        String paramName = assertStatusClass.getName();
        String fieldName = (new StringBuilder()).append("class$").append(assertStatusClass.getName().replaceAll(".", "$")).toString();
        if(assertStatusClass.isInterface())
            assertStatusClass = (SootClass)InitialResolver.v().specialAnonMap().get(assertStatusClass);
        soot.SootFieldRef field = Scene.v().makeFieldRef(assertStatusClass, fieldName, RefType.v("java.lang.Class"), true);
        Local fieldLocal = Jimple.v().newLocal("$r0", RefType.v("java.lang.Class"));
        body.getLocals().add(fieldLocal);
        soot.jimple.FieldRef fieldRef = Jimple.v().newStaticFieldRef(field);
        soot.jimple.AssignStmt fieldAssignStmt = Jimple.v().newAssignStmt(fieldLocal, fieldRef);
        body.getUnits().add(fieldAssignStmt);
        soot.jimple.ConditionExpr cond = Jimple.v().newNeExpr(fieldLocal, NullConstant.v());
        soot.jimple.NopStmt nop1 = Jimple.v().newNopStmt();
        soot.jimple.IfStmt ifStmt = Jimple.v().newIfStmt(cond, nop1);
        body.getUnits().add(ifStmt);
        Local invokeLocal = Jimple.v().newLocal("$r1", RefType.v("java.lang.Class"));
        body.getLocals().add(invokeLocal);
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(RefType.v("java.lang.String"));
        soot.SootMethodRef methodToInvoke = Scene.v().makeMethodRef(assertStatusClass, "class$", paramTypes, RefType.v("java.lang.Class"), true);
        ArrayList params = new ArrayList();
        params.add(StringConstant.v(paramName));
        soot.jimple.StaticInvokeExpr invoke = Jimple.v().newStaticInvokeExpr(methodToInvoke, params);
        soot.jimple.AssignStmt invokeAssign = Jimple.v().newAssignStmt(invokeLocal, invoke);
        body.getUnits().add(invokeAssign);
        soot.jimple.AssignStmt fieldRefAssign = Jimple.v().newAssignStmt(fieldRef, invokeLocal);
        body.getUnits().add(fieldRefAssign);
        soot.jimple.NopStmt nop2 = Jimple.v().newNopStmt();
        soot.jimple.GotoStmt goto1 = Jimple.v().newGotoStmt(nop2);
        body.getUnits().add(goto1);
        body.getUnits().add(nop1);
        soot.jimple.AssignStmt fieldRefAssign2 = Jimple.v().newAssignStmt(invokeLocal, fieldRef);
        body.getUnits().add(fieldRefAssign2);
        body.getUnits().add(nop2);
        Local boolLocal1 = Jimple.v().newLocal("$z0", BooleanType.v());
        body.getLocals().add(boolLocal1);
        Local boolLocal2 = Jimple.v().newLocal("$z1", BooleanType.v());
        body.getLocals().add(boolLocal2);
        soot.SootMethodRef vMethodToInvoke = Scene.v().makeMethodRef(Scene.v().getSootClass("java.lang.Class"), "desiredAssertionStatus", new ArrayList(), BooleanType.v(), false);
        soot.jimple.VirtualInvokeExpr vInvoke = Jimple.v().newVirtualInvokeExpr(invokeLocal, vMethodToInvoke, new ArrayList());
        soot.jimple.AssignStmt testAssign = Jimple.v().newAssignStmt(boolLocal1, vInvoke);
        body.getUnits().add(testAssign);
        soot.jimple.ConditionExpr cond2 = Jimple.v().newNeExpr(boolLocal1, IntConstant.v(0));
        soot.jimple.NopStmt nop3 = Jimple.v().newNopStmt();
        soot.jimple.IfStmt ifStmt2 = Jimple.v().newIfStmt(cond2, nop3);
        body.getUnits().add(ifStmt2);
        soot.jimple.AssignStmt altAssign = Jimple.v().newAssignStmt(boolLocal2, IntConstant.v(1));
        body.getUnits().add(altAssign);
        soot.jimple.NopStmt nop4 = Jimple.v().newNopStmt();
        soot.jimple.GotoStmt goto2 = Jimple.v().newGotoStmt(nop4);
        body.getUnits().add(goto2);
        body.getUnits().add(nop3);
        soot.jimple.AssignStmt conAssign = Jimple.v().newAssignStmt(boolLocal2, IntConstant.v(0));
        body.getUnits().add(conAssign);
        body.getUnits().add(nop4);
        soot.SootFieldRef fieldD = Scene.v().makeFieldRef(body.getMethod().getDeclaringClass(), "$assertionsDisabled", BooleanType.v(), true);
        soot.jimple.FieldRef fieldRefD = Jimple.v().newStaticFieldRef(fieldD);
        soot.jimple.AssignStmt fAssign = Jimple.v().newAssignStmt(fieldRefD, boolLocal2);
        body.getUnits().add(fAssign);
    }

    public void setFinalsList(ArrayList list)
    {
        finalsList = list;
    }

    public ArrayList getFinalsList()
    {
        return finalsList;
    }

    public void setNewToOuterMap(HashMap map)
    {
        newToOuterMap = map;
    }

    public HashMap getNewToOuterMap()
    {
        return newToOuterMap;
    }

    private Block block;
    private List formals;
    private ArrayList fieldInits;
    private ArrayList staticFieldInits;
    private ArrayList initializerBlocks;
    private ArrayList staticInitializerBlocks;
    private Local outerClassThisInit;
    private boolean hasAssert;
    private ArrayList finalsList;
    private HashMap newToOuterMap;
    private AbstractJimpleBodyBuilder ajbb;
}

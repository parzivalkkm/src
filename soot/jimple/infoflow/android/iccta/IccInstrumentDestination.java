// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IccInstrumentDestination.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            IccLink

public class IccInstrumentDestination
{

    private IccInstrumentDestination()
    {
        iccLink = null;
    }

    public static IccInstrumentDestination v()
    {
        if(s == null)
            s = new IccInstrumentDestination();
        return s;
    }

    public SootClass instrumentDestinationForContentProvider(String destination)
    {
        return Scene.v().getSootClass(destination);
    }

    public SootMethod generateInitMethod(SootClass compSootClass, SootField intentSootField)
    {
        SootMethod newConstructor;
        Body b;
        Unit thisU;
        Local intentParameterLocal;
        Unit intentParameterU;
        Unit superU;
label0:
        {
            String name = "<init>";
            List parameters = new ArrayList();
            parameters.add(INTENT_TYPE);
            Type returnType = VoidType.v();
            int modifiers = 1;
            newConstructor = new SootMethod(name, parameters, returnType, modifiers);
            compSootClass.addMethod(newConstructor);
            b = Jimple.v().newBody(newConstructor);
            newConstructor.setActiveBody(b);
            LocalGenerator lg = Scene.v().createLocalGenerator(b);
            Local thisLocal = lg.generateLocal(compSootClass.getType());
            thisU = Jimple.v().newIdentityStmt(thisLocal, Jimple.v().newThisRef(compSootClass.getType()));
            intentParameterLocal = lg.generateLocal(INTENT_TYPE);
            intentParameterU = Jimple.v().newIdentityStmt(intentParameterLocal, Jimple.v().newParameterRef(INTENT_TYPE, 0));
            boolean noDefaultConstructMethod = false;
            superU = null;
            try
            {
                superU = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(thisLocal, compSootClass.getMethod(name, new ArrayList(), VoidType.v()).makeRef()));
            }
            catch(Exception ex)
            {
                noDefaultConstructMethod = true;
            }
            if(!noDefaultConstructMethod)
                break label0;
            List sootMethods = compSootClass.getMethods();
            Iterator iterator = sootMethods.iterator();
            SootMethod sm;
            List args;
            do
            {
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    sm = (SootMethod)iterator.next();
                } while(!sm.getName().equals("<init>"));
                if(sm.getParameterCount() != 1 || !sm.getParameterType(0).equals(INTENT_TYPE))
                    break;
                args = new ArrayList();
                args.add(intentParameterLocal);
                superU = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(thisLocal, sm.makeRef(), args));
            } while(true);
            args = new ArrayList();
            for(int i = 0; i < sm.getParameterCount(); i++)
                args.add(NullConstant.v());

            superU = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(thisLocal, sm.makeRef(), args));
        }
        Unit storeIntentU = Jimple.v().newAssignStmt(Jimple.v().newStaticFieldRef(intentSootField.makeRef()), intentParameterLocal);
        b.getUnits().add(thisU);
        b.getUnits().add(intentParameterU);
        b.getUnits().add(superU);
        b.getUnits().add(storeIntentU);
        b.getUnits().add(Jimple.v().newReturnVoidStmt());
        return newConstructor;
    }

    public SootField getMessageForIPCField()
    {
        SootClass sc = iccLink.fromSM.getDeclaringClass();
        if(!sc.declaresField("message_for_ipc_static", RefType.v("android.os.Messenge")))
            fieldSendingMessage(iccLink.fromSM);
        return sc.getFieldByName("message_for_ipc_static");
    }

    public Type extractBinderType(SootClass sootClass)
    {
        SootMethod onBindMethod = null;
        try
        {
            onBindMethod = sootClass.getMethodByName("onBind");
        }
        catch(RuntimeException runtimeexception) { }
        if(null == onBindMethod)
            return null;
        Body body = onBindMethod.retrieveActiveBody();
        PatchingChain units = body.getUnits();
        for(Iterator iter = units.snapshotIterator(); iter.hasNext();)
        {
            Stmt stmt = (Stmt)iter.next();
            if(stmt instanceof ReturnStmt)
            {
                ReturnStmt rtStmt = (ReturnStmt)stmt;
                Value rtValue = rtStmt.getOp();
                if(rtValue.toString().equals("null"))
                    return onBindMethod.getReturnType();
                else
                    return rtValue.getType();
            }
        }

        return onBindMethod.getReturnType();
    }

    public void fieldSendingMessage(SootMethod fromSM)
    {
        SootClass fromC = fromSM.getDeclaringClass();
        if(fromC.declaresField("message_for_ipc_static", RefType.v("android.os.Message")))
            return;
        int m = 9;
        SootField sf = Scene.v().makeSootField("message_for_ipc_static", RefType.v("android.os.Message"), m);
        fromC.addField(sf);
        for(Iterator iterator = fromC.getMethods().iterator(); iterator.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator.next();
            if(sm.isConcrete())
            {
                Body body = sm.retrieveActiveBody();
                PatchingChain units = body.getUnits();
                Iterator iter = units.snapshotIterator();
                while(iter.hasNext()) 
                {
                    Stmt stmt = (Stmt)iter.next();
                    if(stmt.containsInvokeExpr())
                    {
                        SootMethod toBeCheckedMethod = stmt.getInvokeExpr().getMethod();
                        if(toBeCheckedMethod.getName().equals("send") && equalsOrSubclassOf(toBeCheckedMethod.getDeclaringClass(), Scene.v().getSootClass("android.os.Messenger")))
                        {
                            Value arg0 = stmt.getInvokeExpr().getArg(0);
                            Unit assignUnit = Jimple.v().newAssignStmt(Jimple.v().newStaticFieldRef(sf.makeRef()), arg0);
                            assignUnit.addTag(SimulatedCodeElementTag.TAG);
                            units.insertBefore(assignUnit, stmt);
                        }
                    }
                }
            }
        }

    }

    public boolean equalsOrSubclassOf(SootClass testClass, SootClass parentClass)
    {
        if(testClass.getName().equals(parentClass.getName()))
            return true;
        if(testClass.hasSuperclass())
        {
            testClass = testClass.getSuperclass();
            return equalsOrSubclassOf(testClass, parentClass);
        } else
        {
            return false;
        }
    }

    private static IccInstrumentDestination s = null;
    private static RefType INTENT_TYPE = RefType.v("android.content.Intent");
    private IccLink iccLink;

}

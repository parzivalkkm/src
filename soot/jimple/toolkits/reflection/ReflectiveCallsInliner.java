// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectiveCallsInliner.java

package soot.jimple.toolkits.reflection;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.*;
import soot.options.CGOptions;
import soot.options.Options;
import soot.rtlib.tamiflex.*;
import soot.toolkits.scalar.UnusedLocalEliminator;
import soot.util.Chain;
import soot.util.HashChain;

// Referenced classes of package soot.jimple.toolkits.reflection:
//            ReflectionTraceInfo

public class ReflectiveCallsInliner extends SceneTransformer
{

    public ReflectiveCallsInliner()
    {
        initialized = false;
    }

    protected void internalTransform(String phaseName, Map options)
    {
        if(!initialized)
        {
            CGOptions cgOptions = new CGOptions(PhaseOptions.v().getPhaseOptions("cg"));
            RTI = new ReflectionTraceInfo(cgOptions.reflection_log());
            Scene scene = Scene.v();
            scene.getSootClass(soot/rtlib/tamiflex/SootSig.getName()).setApplicationClass();
            scene.getSootClass(soot/rtlib/tamiflex/UnexpectedReflectiveCall.getName()).setApplicationClass();
            scene.getSootClass(soot/rtlib/tamiflex/IUnexpectedReflectiveCallHandler.getName()).setApplicationClass();
            scene.getSootClass(soot/rtlib/tamiflex/DefaultHandler.getName()).setApplicationClass();
            scene.getSootClass(soot/rtlib/tamiflex/OpaquePredicate.getName()).setApplicationClass();
            scene.getSootClass(soot/rtlib/tamiflex/ReflectiveCalls.getName()).setApplicationClass();
            SootClass reflectiveCallsClass = new SootClass("soot.rtlib.tamiflex.ReflectiveCallsWrapper", 1);
            scene.addClass(reflectiveCallsClass);
            reflectiveCallsClass.setApplicationClass();
            this.reflectiveCallsClass = reflectiveCallsClass;
            UNINTERPRETED_METHOD = scene.makeMethodRef(scene.getSootClass("soot.rtlib.tamiflex.OpaquePredicate"), "getFalse", Collections.emptyList(), BooleanType.v(), true);
            initializeReflectiveCallsTable();
            callSiteId = 0;
            callNum = 0;
            initialized = true;
        }
        boolean validate = Options.v().validate();
        Body b;
        for(Iterator iterator = RTI.methodsContainingReflectiveCalls().iterator(); iterator.hasNext(); cleanup(b))
        {
            SootMethod m = (SootMethod)iterator.next();
            b = m.retrieveActiveBody();
            Set classForNameClassNames = RTI.classForNameClassNames(m);
            if(!classForNameClassNames.isEmpty())
            {
                inlineRelectiveCalls(m, classForNameClassNames, ReflectionTraceInfo.Kind.ClassForName);
                if(validate)
                    b.validate();
            }
            Set classNewInstanceClassNames = RTI.classNewInstanceClassNames(m);
            if(!classNewInstanceClassNames.isEmpty())
            {
                inlineRelectiveCalls(m, classNewInstanceClassNames, ReflectionTraceInfo.Kind.ClassNewInstance);
                if(validate)
                    b.validate();
            }
            Set constructorNewInstanceSignatures = RTI.constructorNewInstanceSignatures(m);
            if(!constructorNewInstanceSignatures.isEmpty())
            {
                inlineRelectiveCalls(m, constructorNewInstanceSignatures, ReflectionTraceInfo.Kind.ConstructorNewInstance);
                if(validate)
                    b.validate();
            }
            Set methodInvokeSignatures = RTI.methodInvokeSignatures(m);
            if(!methodInvokeSignatures.isEmpty())
            {
                inlineRelectiveCalls(m, methodInvokeSignatures, ReflectionTraceInfo.Kind.MethodInvoke);
                if(validate)
                    b.validate();
            }
            Set fieldSetSignatures = RTI.fieldSetSignatures(m);
            if(!fieldSetSignatures.isEmpty())
            {
                inlineRelectiveCalls(m, fieldSetSignatures, ReflectionTraceInfo.Kind.FieldSet);
                if(validate)
                    b.validate();
            }
            Set fieldGetSignatures = RTI.fieldGetSignatures(m);
            if(fieldGetSignatures.isEmpty())
                continue;
            inlineRelectiveCalls(m, fieldGetSignatures, ReflectionTraceInfo.Kind.FieldGet);
            if(validate)
                b.validate();
        }

    }

    private void cleanup(Body b)
    {
        CopyPropagator.v().transform(b);
        DeadAssignmentEliminator.v().transform(b);
        UnusedLocalEliminator.v().transform(b);
        NopEliminator.v().transform(b);
    }

    private void initializeReflectiveCallsTable()
    {
        Jimple jimp = Jimple.v();
        Scene scene = Scene.v();
        SootClass reflCallsClass = scene.getSootClass("soot.rtlib.tamiflex.ReflectiveCalls");
        Body body = reflCallsClass.getMethodByName("<clinit>").retrieveActiveBody();
        LocalGenerator localGen = scene.createLocalGenerator(body);
        Chain newUnits = new HashChain();
        SootClass sootClassSet = scene.getSootClass("java.util.Set");
        RefType refTypeSet = sootClassSet.getType();
        SootMethodRef addMethodRef = sootClassSet.getMethodByName("add").makeRef();
        int callSiteId = 0;
        PatchingChain units = RTI.methodsContainingReflectiveCalls().iterator();
        do
        {
            if(!units.hasNext())
                break;
            SootMethod m = (SootMethod)units.next();
            if(!RTI.classForNameClassNames(m).isEmpty())
            {
                SootFieldRef fieldRef = scene.makeFieldRef(reflCallsClass, "classForName", refTypeSet, true);
                Local setLocal = localGen.generateLocal(refTypeSet);
                newUnits.add(jimp.newAssignStmt(setLocal, jimp.newStaticFieldRef(fieldRef)));
                soot.jimple.InterfaceInvokeExpr invokeExpr;
                for(Iterator iterator = RTI.classForNameClassNames(m).iterator(); iterator.hasNext(); newUnits.add(jimp.newInvokeStmt(invokeExpr)))
                {
                    String className = (String)iterator.next();
                    invokeExpr = jimp.newInterfaceInvokeExpr(setLocal, addMethodRef, StringConstant.v((new StringBuilder()).append(callSiteId).append(className).toString()));
                }

                callSiteId++;
            }
            if(!RTI.classNewInstanceClassNames(m).isEmpty())
            {
                SootFieldRef fieldRef = scene.makeFieldRef(reflCallsClass, "classNewInstance", refTypeSet, true);
                Local setLocal = localGen.generateLocal(refTypeSet);
                newUnits.add(jimp.newAssignStmt(setLocal, jimp.newStaticFieldRef(fieldRef)));
                soot.jimple.InterfaceInvokeExpr invokeExpr;
                for(Iterator iterator1 = RTI.classNewInstanceClassNames(m).iterator(); iterator1.hasNext(); newUnits.add(jimp.newInvokeStmt(invokeExpr)))
                {
                    String className = (String)iterator1.next();
                    invokeExpr = jimp.newInterfaceInvokeExpr(setLocal, addMethodRef, StringConstant.v((new StringBuilder()).append(callSiteId).append(className).toString()));
                }

                callSiteId++;
            }
            if(!RTI.constructorNewInstanceSignatures(m).isEmpty())
            {
                SootFieldRef fieldRef = scene.makeFieldRef(reflCallsClass, "constructorNewInstance", refTypeSet, true);
                Local setLocal = localGen.generateLocal(refTypeSet);
                newUnits.add(jimp.newAssignStmt(setLocal, jimp.newStaticFieldRef(fieldRef)));
                soot.jimple.InterfaceInvokeExpr invokeExpr;
                for(Iterator iterator2 = RTI.constructorNewInstanceSignatures(m).iterator(); iterator2.hasNext(); newUnits.add(jimp.newInvokeStmt(invokeExpr)))
                {
                    String constrSig = (String)iterator2.next();
                    invokeExpr = jimp.newInterfaceInvokeExpr(setLocal, addMethodRef, StringConstant.v((new StringBuilder()).append(callSiteId).append(constrSig).toString()));
                }

                callSiteId++;
            }
            if(!RTI.methodInvokeSignatures(m).isEmpty())
            {
                SootFieldRef fieldRef = scene.makeFieldRef(reflCallsClass, "methodInvoke", refTypeSet, true);
                Local setLocal = localGen.generateLocal(refTypeSet);
                newUnits.add(jimp.newAssignStmt(setLocal, jimp.newStaticFieldRef(fieldRef)));
                soot.jimple.InterfaceInvokeExpr invokeExpr;
                for(Iterator iterator3 = RTI.methodInvokeSignatures(m).iterator(); iterator3.hasNext(); newUnits.add(jimp.newInvokeStmt(invokeExpr)))
                {
                    String methodSig = (String)iterator3.next();
                    invokeExpr = jimp.newInterfaceInvokeExpr(setLocal, addMethodRef, StringConstant.v((new StringBuilder()).append(callSiteId).append(methodSig).toString()));
                }

                callSiteId++;
            }
        } while(true);
        units = body.getUnits();
        units.insertAfter(newUnits, units.getPredOf(units.getLast()));
        if(Options.v().validate())
            body.validate();
    }

    private void addCaching()
    {
        Scene scene = Scene.v();
        BooleanType bt = BooleanType.v();
        scene.getSootClass("java.lang.reflect.Method").addField(scene.makeSootField("SOOT$Reflection$alreadyChecked", bt));
        scene.getSootClass("java.lang.reflect.Constructor").addField(scene.makeSootField("SOOT$Reflection$alreadyChecked", bt));
        scene.getSootClass("java.lang.Class").addField(scene.makeSootField("SOOT$Reflection$alreadyChecked", bt));
        ReflectionTraceInfo.Kind akind[] = ReflectionTraceInfo.Kind.values();
        int i = akind.length;
        for(int j = 0; j < i; j++)
        {
            ReflectionTraceInfo.Kind k = akind[j];
            addCaching(k);
        }

    }

    private void addCaching(ReflectionTraceInfo.Kind kind)
    {
        Scene scene = Scene.v();
        static class _cls1
        {

            static final int $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[];

            static 
            {
                $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind = new int[ReflectionTraceInfo.Kind.values().length];
                try
                {
                    $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[ReflectionTraceInfo.Kind.ClassNewInstance.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[ReflectionTraceInfo.Kind.ConstructorNewInstance.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[ReflectionTraceInfo.Kind.MethodInvoke.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[ReflectionTraceInfo.Kind.ClassForName.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[ReflectionTraceInfo.Kind.FieldSet.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$jimple$toolkits$reflection$ReflectionTraceInfo$Kind[ReflectionTraceInfo.Kind.FieldGet.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        SootClass c;
        String methodName;
        switch(_cls1..SwitchMap.soot.jimple.toolkits.reflection.ReflectionTraceInfo.Kind[kind.ordinal()])
        {
        case 1: // '\001'
            c = scene.getSootClass("java.lang.Class");
            methodName = "knownClassNewInstance";
            break;

        case 2: // '\002'
            c = scene.getSootClass("java.lang.reflect.Constructor");
            methodName = "knownConstructorNewInstance";
            break;

        case 3: // '\003'
            c = scene.getSootClass("java.lang.reflect.Method");
            methodName = "knownMethodInvoke";
            break;

        case 4: // '\004'
            return;

        default:
            throw new IllegalStateException((new StringBuilder()).append("unknown kind: ").append(kind).toString());
        }
        SootMethod m = scene.getSootClass("soot.rtlib.tamiflex.ReflectiveCalls").getMethodByName(methodName);
        JimpleBody body = (JimpleBody)m.retrieveActiveBody();
        Chain units = body.getUnits();
        Unit firstStmt = (Unit)units.getPredOf(body.getFirstNonIdentityStmt());
        Chain newUnits = new HashChain();
        BooleanType bt = BooleanType.v();
        Jimple jimp = Jimple.v();
        InstanceFieldRef fieldRef = jimp.newInstanceFieldRef(body.getParameterLocal(m.getParameterCount() - 1), scene.makeFieldRef(c, "SOOT$Reflection$alreadyChecked", bt, false));
        LocalGenerator localGen = scene.createLocalGenerator(body);
        Local alreadyCheckedLocal = localGen.generateLocal(bt);
        newUnits.add(jimp.newAssignStmt(alreadyCheckedLocal, fieldRef));
        Stmt jumpTarget = jimp.newNopStmt();
        newUnits.add(jimp.newIfStmt(jimp.newEqExpr(alreadyCheckedLocal, IntConstant.v(0)), jumpTarget));
        newUnits.add(jimp.newReturnVoidStmt());
        newUnits.add(jumpTarget);
        newUnits.add(jimp.newAssignStmt(jimp.newInstanceFieldRef(body.getParameterLocal(m.getParameterCount() - 1), scene.makeFieldRef(c, "SOOT$Reflection$alreadyChecked", bt, false)), IntConstant.v(1)));
        units.insertAfter(newUnits, firstStmt);
        if(Options.v().validate())
            body.validate();
    }

    private void inlineRelectiveCalls(SootMethod m, Set targets, ReflectionTraceInfo.Kind callKind)
    {
        Body b = m.retrieveActiveBody();
        Chain units = b.getUnits();
        Scene scene = Scene.v();
        LocalGenerator localGen = scene.createLocalGenerator(b);
        Jimple jimp = Jimple.v();
        Iterator iter = units.snapshotIterator();
        do
        {
            if(!iter.hasNext())
                break;
            Stmt s = (Stmt)iter.next();
            Chain newUnits = new HashChain();
            if(s.containsInvokeExpr())
            {
                InvokeExpr ie = s.getInvokeExpr();
                boolean found = false;
                Type fieldSetGetType = null;
                if(callKind == ReflectionTraceInfo.Kind.ClassForName && ("<java.lang.Class: java.lang.Class forName(java.lang.String)>".equals(ie.getMethodRef().getSignature()) || "<java.lang.Class: java.lang.Class forName(java.lang.String,boolean,java.lang.ClassLoader)>".equals(ie.getMethodRef().getSignature())))
                {
                    found = true;
                    Value classNameValue = ie.getArg(0);
                    newUnits.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(scene.getMethod("<soot.rtlib.tamiflex.ReflectiveCalls: void knownClassForName(int,java.lang.String)>").makeRef(), new Value[] {
                        IntConstant.v(callSiteId), classNameValue
                    })));
                } else
                if(callKind == ReflectionTraceInfo.Kind.ClassNewInstance && "<java.lang.Class: java.lang.Object newInstance()>".equals(ie.getMethodRef().getSignature()))
                {
                    found = true;
                    Local classLocal = (Local)((InstanceInvokeExpr)ie).getBase();
                    newUnits.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(scene.getMethod("<soot.rtlib.tamiflex.ReflectiveCalls: void knownClassNewInstance(int,java.lang.Class)>").makeRef(), new Value[] {
                        IntConstant.v(callSiteId), classLocal
                    })));
                } else
                if(callKind == ReflectionTraceInfo.Kind.ConstructorNewInstance && "<java.lang.reflect.Constructor: java.lang.Object newInstance(java.lang.Object[])>".equals(ie.getMethodRef().getSignature()))
                {
                    found = true;
                    Local constrLocal = (Local)((InstanceInvokeExpr)ie).getBase();
                    newUnits.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(scene.getMethod("<soot.rtlib.tamiflex.ReflectiveCalls: void knownConstructorNewInstance(int,java.lang.reflect.Constructor)>").makeRef(), new Value[] {
                        IntConstant.v(callSiteId), constrLocal
                    })));
                } else
                if(callKind == ReflectionTraceInfo.Kind.MethodInvoke && "<java.lang.reflect.Method: java.lang.Object invoke(java.lang.Object,java.lang.Object[])>".equals(ie.getMethodRef().getSignature()))
                {
                    found = true;
                    Local methodLocal = (Local)((InstanceInvokeExpr)ie).getBase();
                    Value recv = ie.getArg(0);
                    newUnits.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(scene.getMethod("<soot.rtlib.tamiflex.ReflectiveCalls: void knownMethodInvoke(int,java.lang.Object,java.lang.reflect.Method)>").makeRef(), new Value[] {
                        IntConstant.v(callSiteId), recv, methodLocal
                    })));
                } else
                if(callKind == ReflectionTraceInfo.Kind.FieldSet)
                {
                    SootMethod sootMethod = ie.getMethodRef().resolve();
                    if("java.lang.reflect.Field".equals(sootMethod.getDeclaringClass().getName()) && fieldSets.contains(sootMethod.getName()))
                    {
                        found = true;
                        fieldSetGetType = sootMethod.getParameterType(1);
                        Value recv = ie.getArg(0);
                        Value field = ((InstanceInvokeExpr)ie).getBase();
                        newUnits.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(scene.getMethod("<soot.rtlib.tamiflex.ReflectiveCalls: void knownFieldSet(int,java.lang.Object,java.lang.reflect.Field)>").makeRef(), new Value[] {
                            IntConstant.v(callSiteId), recv, field
                        })));
                    }
                } else
                if(callKind == ReflectionTraceInfo.Kind.FieldGet)
                {
                    SootMethod sootMethod = ie.getMethodRef().resolve();
                    if("java.lang.reflect.Field".equals(sootMethod.getDeclaringClass().getName()) && fieldGets.contains(sootMethod.getName()))
                    {
                        found = true;
                        fieldSetGetType = sootMethod.getReturnType();
                        Value recv = ie.getArg(0);
                        Value field = ((InstanceInvokeExpr)ie).getBase();
                        newUnits.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(scene.getMethod("<soot.rtlib.tamiflex.ReflectiveCalls: void knownFieldSet(int,java.lang.Object,java.lang.reflect.Field)>").makeRef(), new Value[] {
                            IntConstant.v(callSiteId), recv, field
                        })));
                    }
                }
                if(found)
                {
                    NopStmt endLabel = jimp.newNopStmt();
                    NopStmt jumpTarget;
                    for(Iterator iterator = targets.iterator(); iterator.hasNext(); newUnits.add(jumpTarget))
                    {
                        String target = (String)iterator.next();
                        jumpTarget = jimp.newNopStmt();
                        Local predLocal = localGen.generateLocal(BooleanType.v());
                        newUnits.add(jimp.newAssignStmt(predLocal, jimp.newStaticInvokeExpr(UNINTERPRETED_METHOD)));
                        newUnits.add(jimp.newIfStmt(jimp.newEqExpr(IntConstant.v(0), predLocal), jumpTarget));
                        SootMethod newMethod = createNewMethod(callKind, target, fieldSetGetType);
                        List args = new LinkedList();
                        switch(_cls1..SwitchMap.soot.jimple.toolkits.reflection.ReflectionTraceInfo.Kind[callKind.ordinal()])
                        {
                        case 2: // '\002'
                            args.add(ie.getArgs().get(0));
                            break;

                        case 3: // '\003'
                            args.add(ie.getArgs().get(0));
                            args.add(ie.getArgs().get(1));
                            break;

                        case 5: // '\005'
                            args.add(ie.getArgs().get(0));
                            args.add(ie.getArgs().get(1));
                            break;

                        case 6: // '\006'
                            args.add(ie.getArgs().get(0));
                            break;

                        default:
                            throw new IllegalStateException();

                        case 1: // '\001'
                        case 4: // '\004'
                            break;
                        }
                        Local retLocal = localGen.generateLocal(newMethod.getReturnType());
                        newUnits.add(jimp.newAssignStmt(retLocal, jimp.newStaticInvokeExpr(newMethod.makeRef(), args)));
                        if(s instanceof AssignStmt)
                        {
                            AssignStmt assignStmt = (AssignStmt)s;
                            newUnits.add(jimp.newAssignStmt(assignStmt.getLeftOp(), retLocal));
                        }
                        soot.jimple.GotoStmt gotoStmt = jimp.newGotoStmt(endLabel);
                        newUnits.add(gotoStmt);
                    }

                    Unit end = (Unit)newUnits.getLast();
                    units.insertAfter(newUnits, s);
                    units.remove(s);
                    units.insertAfter(s, end);
                    units.insertAfter(endLabel, s);
                }
            }
        } while(true);
        callSiteId++;
    }

    private SootMethod createNewMethod(ReflectionTraceInfo.Kind callKind, String target, Type fieldSetGetType)
    {
        List parameterTypes = new LinkedList();
        Type returnType = null;
        switch(_cls1..SwitchMap.soot.jimple.toolkits.reflection.ReflectionTraceInfo.Kind[callKind.ordinal()])
        {
        case 4: // '\004'
            returnType = RefType.v("java.lang.Class");
            break;

        case 1: // '\001'
            returnType = Scene.v().getObjectType();
            break;

        case 2: // '\002'
            returnType = Scene.v().getObjectType();
            parameterTypes.add(ArrayType.v(returnType, 1));
            break;

        case 3: // '\003'
            returnType = Scene.v().getObjectType();
            parameterTypes.add(returnType);
            parameterTypes.add(ArrayType.v(returnType, 1));
            break;

        case 5: // '\005'
            returnType = VoidType.v();
            parameterTypes.add(Scene.v().getObjectType());
            parameterTypes.add(fieldSetGetType);
            break;

        case 6: // '\006'
            returnType = fieldSetGetType;
            parameterTypes.add(Scene.v().getObjectType());
            break;

        default:
            throw new IllegalStateException();
        }
        Jimple jimp = Jimple.v();
        Scene scene = Scene.v();
        SootMethod newMethod = scene.makeSootMethod((new StringBuilder()).append("reflectiveCall").append(callNum++).toString(), parameterTypes, returnType, 9);
        Body newBody = jimp.newBody(newMethod);
        newMethod.setActiveBody(newBody);
        reflectiveCallsClass.addMethod(newMethod);
        PatchingChain newUnits = newBody.getUnits();
        LocalGenerator localGen = scene.createLocalGenerator(newBody);
        Value replacement = null;
        Local paramLocals[] = null;
        Local freshLocal;
        switch(_cls1..SwitchMap.soot.jimple.toolkits.reflection.ReflectionTraceInfo.Kind[callKind.ordinal()])
        {
        case 4: // '\004'
        {
            freshLocal = localGen.generateLocal(RefType.v("java.lang.Class"));
            replacement = ClassConstant.v(target.replace('.', '/'));
            break;
        }

        case 1: // '\001'
        {
            RefType targetType = RefType.v(target);
            freshLocal = localGen.generateLocal(targetType);
            replacement = jimp.newNewExpr(targetType);
            break;
        }

        case 2: // '\002'
        {
            SootMethod constructor = scene.getMethod(target);
            paramLocals = new Local[constructor.getParameterCount()];
            if(constructor.getParameterCount() > 0)
            {
                ArrayType arrayType = ArrayType.v(Scene.v().getObjectType(), 1);
                Local argArrayLocal = localGen.generateLocal(arrayType);
                newUnits.add(jimp.newIdentityStmt(argArrayLocal, jimp.newParameterRef(arrayType, 0)));
                int i = 0;
                for(Iterator iterator = constructor.getParameterTypes().iterator(); iterator.hasNext();)
                {
                    Type paramType = (Type)iterator.next();
                    paramLocals[i] = localGen.generateLocal(paramType);
                    unboxParameter(argArrayLocal, i, paramLocals, paramType, newUnits, localGen);
                    i++;
                }

            }
            RefType targetType = constructor.getDeclaringClass().getType();
            freshLocal = localGen.generateLocal(targetType);
            replacement = jimp.newNewExpr(targetType);
            break;
        }

        case 3: // '\003'
        {
            SootMethod method = scene.getMethod(target);
            RefType objectType = Scene.v().getObjectType();
            Local recvObject = localGen.generateLocal(objectType);
            newUnits.add(jimp.newIdentityStmt(recvObject, jimp.newParameterRef(objectType, 0)));
            paramLocals = new Local[method.getParameterCount()];
            if(method.getParameterCount() > 0)
            {
                ArrayType arrayType = ArrayType.v(Scene.v().getObjectType(), 1);
                Local argArrayLocal = localGen.generateLocal(arrayType);
                newUnits.add(jimp.newIdentityStmt(argArrayLocal, jimp.newParameterRef(arrayType, 1)));
                int i = 0;
                for(Iterator iterator1 = method.getParameterTypes().iterator(); iterator1.hasNext();)
                {
                    Type paramType = (Type)iterator1.next();
                    paramLocals[i] = localGen.generateLocal(paramType);
                    unboxParameter(argArrayLocal, i, paramLocals, paramType, newUnits, localGen);
                    i++;
                }

            }
            RefType targetType = method.getDeclaringClass().getType();
            freshLocal = localGen.generateLocal(targetType);
            replacement = jimp.newCastExpr(recvObject, method.getDeclaringClass().getType());
            break;
        }

        case 5: // '\005'
        case 6: // '\006'
        {
            RefType objectType = Scene.v().getObjectType();
            Local recvObject = localGen.generateLocal(objectType);
            newUnits.add(jimp.newIdentityStmt(recvObject, jimp.newParameterRef(objectType, 0)));
            RefType fieldClassType = scene.getField(target).getDeclaringClass().getType();
            freshLocal = localGen.generateLocal(fieldClassType);
            replacement = jimp.newCastExpr(recvObject, fieldClassType);
            break;
        }

        default:
        {
            throw new InternalError((new StringBuilder()).append("Unknown kind of reflective call ").append(callKind).toString());
        }
        }
        AssignStmt replStmt = jimp.newAssignStmt(freshLocal, replacement);
        newUnits.add(replStmt);
        Local retLocal = localGen.generateLocal(returnType);
        switch(_cls1..SwitchMap.soot.jimple.toolkits.reflection.ReflectionTraceInfo.Kind[callKind.ordinal()])
        {
        case 4: // '\004'
        {
            newUnits.add(jimp.newAssignStmt(retLocal, freshLocal));
            break;
        }

        case 1: // '\001'
        {
            newUnits.add(jimp.newInvokeStmt(jimp.newSpecialInvokeExpr(freshLocal, scene.makeMethodRef(scene.getSootClass(target), "<init>", Collections.emptyList(), VoidType.v(), false))));
            newUnits.add(jimp.newAssignStmt(retLocal, freshLocal));
            break;
        }

        case 2: // '\002'
        {
            newUnits.add(jimp.newInvokeStmt(jimp.newSpecialInvokeExpr(freshLocal, scene.getMethod(target).makeRef(), Arrays.asList(paramLocals))));
            newUnits.add(jimp.newAssignStmt(retLocal, freshLocal));
            break;
        }

        case 3: // '\003'
        {
            SootMethod method = scene.getMethod(target);
            InvokeExpr invokeExpr;
            if(method.isStatic())
                invokeExpr = jimp.newStaticInvokeExpr(method.makeRef(), Arrays.asList(paramLocals));
            else
                invokeExpr = jimp.newVirtualInvokeExpr(freshLocal, method.makeRef(), Arrays.asList(paramLocals));
            if(VoidType.v().equals(method.getReturnType()))
            {
                newUnits.add(jimp.newInvokeStmt(invokeExpr));
                newUnits.add(jimp.newAssignStmt(retLocal, NullConstant.v()));
            } else
            {
                newUnits.add(jimp.newAssignStmt(retLocal, invokeExpr));
            }
            break;
        }

        case 5: // '\005'
        {
            Local value = localGen.generateLocal(fieldSetGetType);
            newUnits.insertBeforeNoRedirect(jimp.newIdentityStmt(value, jimp.newParameterRef(fieldSetGetType, 1)), replStmt);
            SootField field = scene.getField(target);
            Local boxedOrCasted = localGen.generateLocal(field.getType());
            insertCastOrUnboxingCode(boxedOrCasted, value, newUnits);
            FieldRef fieldRef;
            if(field.isStatic())
                fieldRef = jimp.newStaticFieldRef(field.makeRef());
            else
                fieldRef = jimp.newInstanceFieldRef(freshLocal, field.makeRef());
            newUnits.add(jimp.newAssignStmt(fieldRef, boxedOrCasted));
            break;
        }

        case 6: // '\006'
        {
            SootField field = scene.getField(target);
            Local value = localGen.generateLocal(field.getType());
            FieldRef fieldRef;
            if(field.isStatic())
                fieldRef = jimp.newStaticFieldRef(field.makeRef());
            else
                fieldRef = jimp.newInstanceFieldRef(freshLocal, field.makeRef());
            newUnits.add(jimp.newAssignStmt(value, fieldRef));
            insertCastOrBoxingCode(retLocal, value, newUnits);
            break;
        }
        }
        if(!VoidType.v().equals(returnType))
            newUnits.add(jimp.newReturnStmt(retLocal));
        if(Options.v().validate())
            newBody.validate();
        cleanup(newBody);
        return newMethod;
    }

    private void insertCastOrUnboxingCode(Local lhs, Local rhs, Chain newUnits)
    {
        Type lhsType = lhs.getType();
        if(lhsType instanceof PrimType)
        {
            Type rhsType = rhs.getType();
            if(rhsType instanceof PrimType)
            {
                newUnits.add(Jimple.v().newAssignStmt(lhs, Jimple.v().newCastExpr(rhs, lhsType)));
            } else
            {
                RefType boxedType = (RefType)rhsType;
                SootMethodRef ref = Scene.v().makeMethodRef(boxedType.getSootClass(), (new StringBuilder()).append(lhsType.toString()).append("Value").toString(), Collections.emptyList(), lhsType, false);
                newUnits.add(Jimple.v().newAssignStmt(lhs, Jimple.v().newVirtualInvokeExpr(rhs, ref)));
            }
        }
    }

    private void insertCastOrBoxingCode(Local lhs, Local rhs, Chain newUnits)
    {
        Type lhsType = lhs.getType();
        if(lhsType instanceof RefLikeType)
        {
            Type rhsType = rhs.getType();
            if(rhsType instanceof RefLikeType)
            {
                newUnits.add(Jimple.v().newAssignStmt(lhs, Jimple.v().newCastExpr(rhs, lhsType)));
            } else
            {
                RefType boxedType = ((PrimType)rhsType).boxedType();
                SootMethodRef ref = Scene.v().makeMethodRef(boxedType.getSootClass(), "valueOf", Collections.singletonList(rhsType), boxedType, true);
                newUnits.add(Jimple.v().newAssignStmt(lhs, Jimple.v().newStaticInvokeExpr(ref, rhs)));
            }
        }
    }

    private void unboxParameter(Local argsArrayLocal, int paramIndex, Local paramLocals[], Type paramType, Chain newUnits, LocalGenerator localGen)
    {
        Jimple jimp = Jimple.v();
        if(paramType instanceof PrimType)
        {
            RefType boxedType = ((PrimType)paramType).boxedType();
            Local boxedLocal = localGen.generateLocal(Scene.v().getObjectType());
            newUnits.add(jimp.newAssignStmt(boxedLocal, jimp.newArrayRef(argsArrayLocal, IntConstant.v(paramIndex))));
            Local castedLocal = localGen.generateLocal(boxedType);
            newUnits.add(jimp.newAssignStmt(castedLocal, jimp.newCastExpr(boxedLocal, boxedType)));
            newUnits.add(jimp.newAssignStmt(paramLocals[paramIndex], jimp.newVirtualInvokeExpr(castedLocal, Scene.v().makeMethodRef(boxedType.getSootClass(), (new StringBuilder()).append(paramType).append("Value").toString(), Collections.emptyList(), paramType, false))));
        } else
        {
            Local boxedLocal = localGen.generateLocal(Scene.v().getObjectType());
            newUnits.add(jimp.newAssignStmt(boxedLocal, jimp.newArrayRef(argsArrayLocal, IntConstant.v(paramIndex))));
            Local castedLocal = localGen.generateLocal(paramType);
            newUnits.add(jimp.newAssignStmt(castedLocal, jimp.newCastExpr(boxedLocal, paramType)));
            newUnits.add(jimp.newAssignStmt(paramLocals[paramIndex], castedLocal));
        }
    }

    private static final String ALREADY_CHECKED_FIELDNAME = "SOOT$Reflection$alreadyChecked";
    private static final List fieldSets = Arrays.asList(new String[] {
        "set", "setBoolean", "setByte", "setChar", "setInt", "setLong", "setFloat", "setDouble", "setShort"
    });
    private static final List fieldGets = Arrays.asList(new String[] {
        "get", "getBoolean", "getByte", "getChar", "getInt", "getLong", "getFloat", "getDouble", "getShort"
    });
    private static final boolean useCaching = false;
    private ReflectionTraceInfo RTI;
    private SootMethodRef UNINTERPRETED_METHOD;
    private boolean initialized;
    private int callSiteId;
    private int callNum;
    private SootClass reflectiveCallsClass;

}

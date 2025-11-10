// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticMethodBinder.java

package soot.jimple.toolkits.invoke;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.*;
import soot.jimple.toolkits.scalar.LocalNameStandardizer;
import soot.options.SMBOptions;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.invoke:
//            AccessManager, ThrowManager, SynchronizerManager

public class StaticMethodBinder extends SceneTransformer
{

    public StaticMethodBinder(soot.Singletons.Global g)
    {
    }

    public static StaticMethodBinder v()
    {
        return G.v().soot_jimple_toolkits_invoke_StaticMethodBinder();
    }

    protected void internalTransform(String phaseName, Map opts)
    {
        Filter instanceInvokesFilter = new Filter(new InstanceInvokeEdgesPred());
        SMBOptions options = new SMBOptions(opts);
        String modifierOptions = PhaseOptions.getString(opts, "allowed-modifier-changes");
        HashMap instanceToStaticMap = new HashMap();
        Scene scene = Scene.v();
        CallGraph cg = scene.getCallGraph();
        Hierarchy hierarchy = scene.getActiveHierarchy();
        for(Iterator iterator = scene.getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            LinkedList methodsList = new LinkedList();
            SootMethod next;
            for(Iterator it = c.methodIterator(); it.hasNext(); methodsList.add(next))
                next = (SootMethod)it.next();

            while(!methodsList.isEmpty()) 
            {
                SootMethod container = (SootMethod)methodsList.removeFirst();
                if(container.isConcrete() && instanceInvokesFilter.wrap(cg.edgesOutOf(container)).hasNext())
                {
                    Body b = container.getActiveBody();
                    Chain bUnits = b.getUnits();
                    Iterator iterator1 = (new ArrayList(bUnits)).iterator();
                    while(iterator1.hasNext()) 
                    {
                        Unit u = (Unit)iterator1.next();
                        Stmt s = (Stmt)u;
                        if(s.containsInvokeExpr())
                        {
                            InvokeExpr ie = s.getInvokeExpr();
                            if(!(ie instanceof StaticInvokeExpr) && !(ie instanceof SpecialInvokeExpr))
                            {
                                Targets targets = new Targets(instanceInvokesFilter.wrap(cg.edgesOutOf(s)));
                                if(targets.hasNext())
                                {
                                    SootMethod target = (SootMethod)targets.next();
                                    if(!targets.hasNext() && AccessManager.ensureAccess(container, target, modifierOptions))
                                    {
                                        SootClass targetDeclClass = target.getDeclaringClass();
                                        if(targetDeclClass.isApplicationClass() && target.isConcrete() && targetDeclClass != scene.getSootClass(Scene.v().getObjectType().toString()))
                                        {
                                            if(!instanceToStaticMap.containsKey(target))
                                            {
                                                List newParameterTypes = new ArrayList();
                                                newParameterTypes.add(RefType.v(targetDeclClass.getName()));
                                                newParameterTypes.addAll(target.getParameterTypes());
                                                String newName = target.getName();
                                                do
                                                    newName = (new StringBuilder()).append(newName).append("_static").toString();
                                                while(targetDeclClass.declaresMethod(newName, newParameterTypes, target.getReturnType()));
                                                SootMethod ct = scene.makeSootMethod(newName, newParameterTypes, target.getReturnType(), target.getModifiers() | 8, target.getExceptions());
                                                targetDeclClass.addMethod(ct);
                                                methodsList.addLast(ct);
                                                Body ctBody = (Body)target.getActiveBody().clone();
                                                ct.setActiveBody(ctBody);
                                                Iterator oldUnits = target.getActiveBody().getUnits().iterator();
                                                for(Iterator iterator2 = ctBody.getUnits().iterator(); iterator2.hasNext();)
                                                {
                                                    Unit newStmt = (Unit)iterator2.next();
                                                    Unit oldStmt = (Unit)oldUnits.next();
                                                    Iterator edges = cg.edgesOutOf(oldStmt);
                                                    while(edges.hasNext()) 
                                                    {
                                                        Edge e = (Edge)edges.next();
                                                        cg.addEdge(new Edge(ct, newStmt, e.tgt(), e.kind()));
                                                        cg.removeEdge(e);
                                                    }
                                                }

                                                Chain ctBodyUnits = ctBody.getUnits();
                                                Iterator unitsIt = ctBodyUnits.snapshotIterator();
                                                do
                                                {
                                                    if(!unitsIt.hasNext())
                                                        break;
                                                    Stmt st = (Stmt)unitsIt.next();
                                                    if(st instanceof IdentityStmt)
                                                    {
                                                        IdentityStmt is = (IdentityStmt)st;
                                                        Value rightOp = is.getRightOp();
                                                        if(rightOp instanceof ThisRef)
                                                        {
                                                            Jimple jimp = Jimple.v();
                                                            ctBodyUnits.swapWith(st, jimp.newIdentityStmt(is.getLeftOp(), jimp.newParameterRef(rightOp.getType(), 0)));
                                                        } else
                                                        if(rightOp instanceof ParameterRef)
                                                        {
                                                            ParameterRef ro = (ParameterRef)rightOp;
                                                            ro.setIndex(ro.getIndex() + 1);
                                                        }
                                                    }
                                                } while(true);
                                                instanceToStaticMap.put(target, ct);
                                            }
                                            Value invokeBase = ((InstanceInvokeExpr)ie).getBase();
                                            Value thisToAdd = invokeBase;
                                            if(options.insert_redundant_casts())
                                            {
                                                SootClass localType = ((RefType)invokeBase.getType()).getSootClass();
                                                if(localType.isInterface() || hierarchy.isClassSuperclassOf(localType, targetDeclClass))
                                                {
                                                    Jimple jimp = Jimple.v();
                                                    RefType targetDeclClassType = targetDeclClass.getType();
                                                    Local castee = jimp.newLocal("__castee", targetDeclClassType);
                                                    b.getLocals().add(castee);
                                                    bUnits.insertBefore(jimp.newAssignStmt(castee, jimp.newCastExpr(invokeBase, targetDeclClassType)), s);
                                                    thisToAdd = castee;
                                                }
                                            }
                                            SootMethod clonedTarget = (SootMethod)instanceToStaticMap.get(target);
                                            List newArgs = new ArrayList();
                                            newArgs.add(thisToAdd);
                                            newArgs.addAll(ie.getArgs());
                                            s.getInvokeExprBox().setValue(Jimple.v().newStaticInvokeExpr(clonedTarget.makeRef(), newArgs));
                                            cg.addEdge(new Edge(container, s, clonedTarget));
                                            if(options.insert_null_checks())
                                            {
                                                Jimple jimp = Jimple.v();
                                                if(TrapManager.isExceptionCaughtAt(scene.getSootClass("java.lang.NullPointerException"), s, b))
                                                {
                                                    IfStmt insertee = jimp.newIfStmt(jimp.newNeExpr(invokeBase, NullConstant.v()), s);
                                                    bUnits.insertBefore(insertee, s);
                                                    insertee.setTarget(s);
                                                    ThrowManager.addThrowAfter(b.getLocals(), bUnits, insertee);
                                                } else
                                                {
                                                    bUnits.insertBefore(jimp.newIfStmt(jimp.newEqExpr(invokeBase, NullConstant.v()), ThrowManager.getNullPointerExceptionThrower(b)), s);
                                                }
                                            }
                                            if(target.isSynchronized())
                                            {
                                                clonedTarget.setModifiers(clonedTarget.getModifiers() & 0xffffffdf);
                                                SynchronizerManager.v().synchronizeStmtOn(s, b, (Local)invokeBase);
                                            }
                                            LocalNameStandardizer.v().transform(b, (new StringBuilder()).append(phaseName).append(".lns").toString());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

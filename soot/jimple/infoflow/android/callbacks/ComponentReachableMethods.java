// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComponentReachableMethods.java

package soot.jimple.infoflow.android.callbacks;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.toolkits.callgraph.*;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

public class ComponentReachableMethods
{

    public ComponentReachableMethods(InfoflowAndroidConfiguration config, SootClass originalComponent, Collection entryPoints)
    {
        allReachables = reachables.reader();
        this.config = config;
        this.originalComponent = originalComponent;
        unprocessedMethods = reachables.reader();
        addMethods(entryPoints.iterator());
    }

    private void addMethods(Iterator methods)
    {
        for(; methods.hasNext(); addMethod((MethodOrMethodContext)methods.next()));
    }

    private void addMethod(MethodOrMethodContext m)
    {
        if(!SystemClassHandler.v().isClassInSystemPackage(m.method().getDeclaringClass().getName()) && set.add(m))
            reachables.add(m);
    }

    public void update()
    {
        Iterator targets;
        for(; unprocessedMethods.hasNext(); addMethods(new Targets(targets)))
        {
            MethodOrMethodContext m = (MethodOrMethodContext)unprocessedMethods.next();
            Filter filter = new Filter(new EdgePredicate() {

                public boolean want(Edge e)
                {
                    if(e.kind() == Kind.CLINIT)
                        return false;
                    if(e.kind() == Kind.VIRTUAL)
                    {
                        if(!e.src().isStatic() && (e.srcStmt().getInvokeExpr() instanceof InstanceInvokeExpr))
                        {
                            SootMethod refMethod = e.srcStmt().getInvokeExpr().getMethod();
                            InstanceInvokeExpr iinv = (InstanceInvokeExpr)e.srcStmt().getInvokeExpr();
                            if(iinv.getBase() == e.src().getActiveBody().getThisLocal())
                            {
                                SootClass calleeClass = refMethod.getDeclaringClass();
                                if(Scene.v().getFastHierarchy().isSubclass(originalComponent, calleeClass))
                                {
                                    SootClass targetClass = e.getTgt().method().getDeclaringClass();
                                    return targetClass == originalComponent || Scene.v().getFastHierarchy().isSubclass(targetClass, originalComponent);
                                }
                            }
                            if(SystemClassHandler.v().isClassInSystemPackage(refMethod.getDeclaringClass().getName()))
                                return false;
                        }
                    } else
                    if(config.getCallbackConfig().getFilterThreadCallbacks())
                    {
                        if(e.kind() == Kind.THREAD || e.kind() == Kind.EXECUTOR)
                            return false;
                        if(e.tgt().getName().equals("run") && Scene.v().getFastHierarchy().canStoreType(e.tgt().getDeclaringClass().getType(), RefType.v("java.lang.Runnable")))
                            return false;
                    }
                    return true;
                }

                final ComponentReachableMethods this$0;

            
            {
                this.this$0 = ComponentReachableMethods.this;
                super();
            }
            }
);
            targets = filter.wrap(Scene.v().getCallGraph().edgesOutOf(m));
        }

    }

    public QueueReader listener()
    {
        return allReachables.clone();
    }

    public QueueReader newListener()
    {
        return reachables.reader();
    }

    public boolean contains(MethodOrMethodContext m)
    {
        return set.contains(m);
    }

    public int size()
    {
        return set.size();
    }

    private final InfoflowAndroidConfiguration config;
    private final SootClass originalComponent;
    private final Set set = new HashSet();
    private final ChunkedQueue reachables = new ChunkedQueue();
    private final QueueReader allReachables;
    private QueueReader unprocessedMethods;


}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodExtentBuilder.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.thread.mhp.pegcallgraph.CheckRecursiveCalls;
import soot.jimple.toolkits.thread.mhp.pegcallgraph.PegCallGraph;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            TargetMethodsFinder

public class MethodExtentBuilder
{

    public MethodExtentBuilder(Body unitBody, PegCallGraph pcg, CallGraph cg)
    {
        build(pcg, cg);
        CheckRecursiveCalls crc = new CheckRecursiveCalls(pcg, methodsNeedingInlining);
        propagate(pcg);
    }

    public Set getMethodsNeedingInlining()
    {
        return methodsNeedingInlining;
    }

    private void build(PegCallGraph pcg, CallGraph cg)
    {
        SootMethod method;
        for(Iterator it = pcg.iterator(); it.hasNext(); computeForMethodInlining(method, cg))
            method = (SootMethod)it.next();

    }

    private void computeForMethodInlining(SootMethod targetMethod, CallGraph cg)
    {
        if(targetMethod.isSynchronized())
        {
            methodsNeedingInlining.add(targetMethod);
            return;
        }
        Body mBody = targetMethod.getActiveBody();
        Iterator bodyIt = mBody.getUnits().iterator();
label0:
        do
            if(bodyIt.hasNext())
            {
                Stmt stmt = (Stmt)bodyIt.next();
                if(stmt instanceof MonitorStmt)
                {
                    methodsNeedingInlining.add(targetMethod);
                    return;
                }
                if(!stmt.containsInvokeExpr())
                    continue;
                Value invokeExpr = stmt.getInvokeExpr();
                SootMethod method = ((InvokeExpr)invokeExpr).getMethod();
                String name = method.getName();
                if(name.equals("wait") || name.equals("notify") || name.equals("notifyAll") || (name.equals("start") || name.equals("join") || name.equals("suspend") || name.equals("resume") || name.equals("destroy") || name.equals("stop")) && method.getDeclaringClass().getName().equals("java.lang.Thread"))
                {
                    methodsNeedingInlining.add(targetMethod);
                    return;
                }
                if(!method.isConcrete() || method.getDeclaringClass().isLibraryClass())
                    continue;
                Iterator it = cg.edgesOutOf(stmt);
                TargetMethodsFinder tmd = new TargetMethodsFinder();
                Iterator targetIt = tmd.find(stmt, cg, true, false).iterator();
                SootMethod target;
                do
                {
                    if(!targetIt.hasNext())
                        continue label0;
                    target = (SootMethod)targetIt.next();
                } while(!target.isSynchronized());
                break;
            } else
            {
                return;
            }
        while(true);
        methodsNeedingInlining.add(targetMethod);
    }

    protected void propagate(PegCallGraph cg)
    {
        Set gray = new HashSet();
        Iterator it = cg.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object o = it.next();
            if(!methodsNeedingInlining.contains(o) && (!gray.contains(o) && visitNode(o, gray, cg)))
                methodsNeedingInlining.add(o);
        } while(true);
    }

    private boolean visitNode(Object o, Set gray, PegCallGraph cg)
    {
        gray.add(o);
        for(Iterator childIt = cg.getSuccsOf(o).iterator(); childIt.hasNext();)
        {
            Object child = childIt.next();
            if(methodsNeedingInlining.contains(child))
            {
                gray.add(child);
                return true;
            }
            if(!gray.contains(child) && visitNode(child, gray, cg))
            {
                methodsNeedingInlining.add(child);
                return true;
            }
        }

        return false;
    }

    private final Set methodsNeedingInlining = new HashSet();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorConverter.java

package soot.dava.toolkits.base.misc;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DStaticInvokeExpr;
import soot.dava.internal.javaRep.DVirtualInvokeExpr;
import soot.grimp.internal.GInvokeStmt;
import soot.jimple.EnterMonitorStmt;
import soot.jimple.MonitorStmt;
import soot.util.IterableSet;

public class MonitorConverter
{

    public MonitorConverter(soot.Singletons.Global g)
    {
        SootClass davaMonitor = new SootClass("soot.dava.toolkits.base.DavaMonitor.DavaMonitor", 1);
        davaMonitor.setSuperclass(Scene.v().loadClassAndSupport("java.lang.Object"));
        LinkedList objectSingleton = new LinkedList();
        objectSingleton.add(RefType.v("java.lang.Object"));
        enter = Scene.v().makeSootMethod("enter", objectSingleton, VoidType.v(), 33);
        exit = Scene.v().makeSootMethod("exit", objectSingleton, VoidType.v(), 33);
        davaMonitor.addMethod(v);
        davaMonitor.addMethod(enter);
        davaMonitor.addMethod(exit);
        Scene.v().addClass(davaMonitor);
    }

    public static MonitorConverter v()
    {
        return G.v().soot_dava_toolkits_base_misc_MonitorConverter();
    }

    public void convert(DavaBody body)
    {
        for(Iterator iterator = body.get_MonitorFacts().iterator(); iterator.hasNext();)
        {
            AugmentedStmt mas = (AugmentedStmt)iterator.next();
            MonitorStmt ms = (MonitorStmt)mas.get_Stmt();
            body.addToImportList("soot.dava.toolkits.base.DavaMonitor.DavaMonitor");
            ArrayList arg = new ArrayList();
            arg.add(ms.getOp());
            if(ms instanceof EnterMonitorStmt)
                mas.set_Stmt(new GInvokeStmt(new DVirtualInvokeExpr(new DStaticInvokeExpr(v.makeRef(), new ArrayList()), enter.makeRef(), arg, new HashSet())));
            else
                mas.set_Stmt(new GInvokeStmt(new DVirtualInvokeExpr(new DStaticInvokeExpr(v.makeRef(), new ArrayList()), exit.makeRef(), arg, new HashSet())));
        }

    }

    private final SootMethod v = Scene.v().makeSootMethod("v", new LinkedList(), RefType.v("soot.dava.toolkits.base.DavaMonitor.DavaMonitor"), 9);
    private final SootMethod enter;
    private final SootMethod exit;
}

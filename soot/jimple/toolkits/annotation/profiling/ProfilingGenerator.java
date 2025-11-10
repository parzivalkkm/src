// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProfilingGenerator.java

package soot.jimple.toolkits.annotation.profiling;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.dotnet.members.DotnetMethod;
import soot.jimple.*;
import soot.options.Options;
import soot.options.ProfilingOptions;
import soot.util.Chain;

public class ProfilingGenerator extends BodyTransformer
{

    public ProfilingGenerator(soot.Singletons.Global g)
    {
        mainSignature = Options.v().src_prec() == 7 ? "void Main(System.String[])" : "void main(java.lang.String[])";
    }

    public static ProfilingGenerator v()
    {
        return G.v().soot_jimple_toolkits_annotation_profiling_ProfilingGenerator();
    }

    protected void internalTransform(Body body, String phaseName, Map opts)
    {
        ProfilingOptions options = new ProfilingOptions(opts);
        if(options.notmainentry())
            mainSignature = "long runBenchmark(java.lang.String[])";
        SootMethod m = body.getMethod();
        SootClass counterClass = Scene.v().loadClassAndSupport("MultiCounter");
        SootMethod reset = counterClass.getMethod("void reset()");
        SootMethod report = counterClass.getMethod("void report()");
        boolean isMainMethod = m.getSubSignature().equals(mainSignature);
        Chain units = body.getUnits();
        if(isMainMethod)
            units.addFirst(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(reset.makeRef())));
        Iterator stmtIt = body.getUnits().snapshotIterator();
        do
        {
            if(!stmtIt.hasNext())
                break;
            Stmt stmt = (Stmt)stmtIt.next();
            if(stmt instanceof InvokeStmt)
            {
                soot.jimple.InvokeExpr iexpr = ((InvokeStmt)stmt).getInvokeExpr();
                if(iexpr instanceof StaticInvokeExpr)
                {
                    SootMethod tempm = ((StaticInvokeExpr)iexpr).getMethod();
                    if(tempm.getSignature().equals("<java.lang.System: void exit(int)>"))
                        units.insertBefore(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(report.makeRef())), stmt);
                }
            } else
            if(isMainMethod && ((stmt instanceof ReturnStmt) || (stmt instanceof ReturnVoidStmt)))
                units.insertBefore(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(report.makeRef())), stmt);
        } while(true);
    }

    public String mainSignature;
}

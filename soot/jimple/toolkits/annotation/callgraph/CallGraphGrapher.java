// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallGraphGrapher.java

package soot.jimple.toolkits.annotation.callgraph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.*;
import soot.options.CGGOptions;
import soot.options.Options;
import soot.toolkits.graph.interaction.InteractionHandler;

// Referenced classes of package soot.jimple.toolkits.annotation.callgraph:
//            MethInfo, CallGraphInfo

public class CallGraphGrapher extends SceneTransformer
{

    public CallGraphGrapher(soot.Singletons.Global g)
    {
    }

    public static CallGraphGrapher v()
    {
        return G.v().soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher();
    }

    private ArrayList getTgtMethods(SootMethod method, boolean recurse)
    {
        if(!method.hasActiveBody())
            return new ArrayList();
        Body b = method.getActiveBody();
        ArrayList list = new ArrayList();
        for(Iterator sIt = b.getUnits().iterator(); sIt.hasNext();)
        {
            Stmt s = (Stmt)sIt.next();
            Iterator edges = cg.edgesOutOf(s);
            while(edges.hasNext()) 
            {
                Edge e = (Edge)edges.next();
                SootMethod sm = e.tgt();
                if(sm.getDeclaringClass().isLibraryClass())
                {
                    if(isShowLibMeths())
                        if(recurse)
                            list.add(new MethInfo(sm, hasTgtMethods(sm) | hasSrcMethods(sm), e.kind()));
                        else
                            list.add(new MethInfo(sm, true, e.kind()));
                } else
                if(recurse)
                    list.add(new MethInfo(sm, hasTgtMethods(sm) | hasSrcMethods(sm), e.kind()));
                else
                    list.add(new MethInfo(sm, true, e.kind()));
            }
        }

        return list;
    }

    private boolean hasTgtMethods(SootMethod meth)
    {
        ArrayList list = getTgtMethods(meth, false);
        return !list.isEmpty();
    }

    private boolean hasSrcMethods(SootMethod meth)
    {
        ArrayList list = getSrcMethods(meth, false);
        return list.size() > 1;
    }

    private ArrayList getSrcMethods(SootMethod method, boolean recurse)
    {
        ArrayList list = new ArrayList();
        for(Iterator momcIt = methodToContexts.get(method).iterator(); momcIt.hasNext();)
        {
            MethodOrMethodContext momc = (MethodOrMethodContext)momcIt.next();
            Iterator callerEdges = cg.edgesInto(momc);
            while(callerEdges.hasNext()) 
            {
                Edge callEdge = (Edge)callerEdges.next();
                SootMethod methodCaller = callEdge.src();
                if(methodCaller.getDeclaringClass().isLibraryClass())
                {
                    if(isShowLibMeths())
                        if(recurse)
                            list.add(new MethInfo(methodCaller, hasTgtMethods(methodCaller) | hasSrcMethods(methodCaller), callEdge.kind()));
                        else
                            list.add(new MethInfo(methodCaller, true, callEdge.kind()));
                } else
                if(recurse)
                    list.add(new MethInfo(methodCaller, hasTgtMethods(methodCaller) | hasSrcMethods(methodCaller), callEdge.kind()));
                else
                    list.add(new MethInfo(methodCaller, true, callEdge.kind()));
            }
        }

        return list;
    }

    protected void internalTransform(String phaseName, Map options)
    {
        CGGOptions opts = new CGGOptions(options);
        if(opts.show_lib_meths())
            setShowLibMeths(true);
        cg = Scene.v().getCallGraph();
        if(Options.v().interactive_mode())
            reset();
    }

    public void reset()
    {
        if(methodToContexts == null)
            methodToContexts = new MethodToContexts(Scene.v().getReachableMethods().listener());
        if(Scene.v().hasCallGraph())
        {
            SootClass sc = Scene.v().getMainClass();
            SootMethod sm = getFirstMethod(sc);
            ArrayList tgts = getTgtMethods(sm, true);
            ArrayList srcs = getSrcMethods(sm, true);
            CallGraphInfo info = new CallGraphInfo(sm, tgts, srcs);
            InteractionHandler.v().handleCallGraphStart(info, this);
        }
    }

    private SootMethod getFirstMethod(SootClass sc)
    {
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(ArrayType.v(RefType.v("java.lang.String"), 1));
        SootMethod sm = sc.getMethodUnsafe("main", paramTypes, VoidType.v());
        if(sm != null)
            return sm;
        else
            return (SootMethod)sc.getMethods().get(0);
    }

    public void handleNextMethod()
    {
        if(!getNextMethod().hasActiveBody())
        {
            return;
        } else
        {
            ArrayList tgts = getTgtMethods(getNextMethod(), true);
            ArrayList srcs = getSrcMethods(getNextMethod(), true);
            CallGraphInfo info = new CallGraphInfo(getNextMethod(), tgts, srcs);
            InteractionHandler.v().handleCallGraphPart(info);
            return;
        }
    }

    public void setNextMethod(SootMethod m)
    {
        nextMethod = m;
    }

    public SootMethod getNextMethod()
    {
        return nextMethod;
    }

    public void setShowLibMeths(boolean b)
    {
        showLibMeths = b;
    }

    public boolean isShowLibMeths()
    {
        return showLibMeths;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/callgraph/CallGraphGrapher);
    private MethodToContexts methodToContexts;
    private CallGraph cg;
    private boolean showLibMeths;
    private SootMethod nextMethod;

}

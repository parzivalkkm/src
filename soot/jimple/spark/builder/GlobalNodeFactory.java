// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GlobalNodeFactory.java

package soot.jimple.spark.builder;

import java.util.Collection;
import java.util.Iterator;
import soot.*;
import soot.jimple.spark.pag.*;
import soot.toolkits.scalar.Pair;

public class GlobalNodeFactory
{

    public GlobalNodeFactory(PAG pag)
    {
        this.pag = pag;
    }

    public final Node caseDefaultClassLoader()
    {
        soot.jimple.spark.pag.AllocNode a = pag.makeAllocNode("DEFAULT_CLASS_LOADER", AnySubType.v(rtClassLoader), null);
        VarNode v = pag.makeGlobalVarNode("DEFAULT_CLASS_LOADER_LOCAL", rtClassLoader);
        pag.addEdge(a, v);
        return v;
    }

    public final Node caseMainClassNameString()
    {
        soot.jimple.spark.pag.AllocNode a = pag.makeAllocNode("MAIN_CLASS_NAME_STRING", rtString, null);
        VarNode v = pag.makeGlobalVarNode("MAIN_CLASS_NAME_STRING_LOCAL", rtString);
        pag.addEdge(a, v);
        return v;
    }

    public final Node caseMainThreadGroup()
    {
        soot.jimple.spark.pag.AllocNode threadGroupNode = pag.makeAllocNode("MAIN_THREAD_GROUP_NODE", rtThreadGroup, null);
        VarNode threadGroupNodeLocal = pag.makeGlobalVarNode("MAIN_THREAD_GROUP_NODE_LOCAL", rtThreadGroup);
        pag.addEdge(threadGroupNode, threadGroupNodeLocal);
        return threadGroupNodeLocal;
    }

    public final Node casePrivilegedActionException()
    {
        soot.jimple.spark.pag.AllocNode a = pag.makeAllocNode("PRIVILEGED_ACTION_EXCEPTION", AnySubType.v(RefType.v("java.security.PrivilegedActionException")), null);
        VarNode v = pag.makeGlobalVarNode("PRIVILEGED_ACTION_EXCEPTION_LOCAL", RefType.v("java.security.PrivilegedActionException"));
        pag.addEdge(a, v);
        return v;
    }

    public final Node caseCanonicalPath()
    {
        soot.jimple.spark.pag.AllocNode a = pag.makeAllocNode("CANONICAL_PATH", rtString, null);
        VarNode v = pag.makeGlobalVarNode("CANONICAL_PATH_LOCAL", rtString);
        pag.addEdge(a, v);
        return v;
    }

    public final Node caseMainThread()
    {
        soot.jimple.spark.pag.AllocNode threadNode = pag.makeAllocNode("MAIN_THREAD_NODE", rtThread, null);
        VarNode threadNodeLocal = pag.makeGlobalVarNode("MAIN_THREAD_NODE_LOCAL", rtThread);
        pag.addEdge(threadNode, threadNodeLocal);
        return threadNodeLocal;
    }

    public final Node caseFinalizeQueue()
    {
        return pag.makeGlobalVarNode("FINALIZE_QUEUE", rtObject);
    }

    public final Node caseArgv()
    {
        ArrayType strArray = ArrayType.v(rtString, 1);
        soot.jimple.spark.pag.AllocNode argv = pag.makeAllocNode("STRING_ARRAY_NODE", strArray, null);
        VarNode sanl = pag.makeGlobalVarNode("STRING_ARRAY_NODE_LOCAL", strArray);
        soot.jimple.spark.pag.AllocNode stringNode = pag.makeAllocNode("STRING_NODE", rtString, null);
        VarNode stringNodeLocal = pag.makeGlobalVarNode("STRING_NODE_LOCAL", rtString);
        pag.addEdge(argv, sanl);
        pag.addEdge(stringNode, stringNodeLocal);
        pag.addEdge(stringNodeLocal, pag.makeFieldRefNode(sanl, ArrayElement.v()));
        return sanl;
    }

    public final Node caseNewInstance(VarNode cls)
    {
        if(cls instanceof ContextVarNode)
            cls = pag.findLocalVarNode(cls.getVariable());
        VarNode local = pag.makeGlobalVarNode(cls, rtObject);
        soot.jimple.spark.pag.AllocNode site;
        for(Iterator iterator = Scene.v().dynamicClasses().iterator(); iterator.hasNext(); pag.addEdge(site, local))
        {
            SootClass cl = (SootClass)iterator.next();
            site = pag.makeAllocNode(new Pair(cls, cl), cl.getType(), null);
        }

        return local;
    }

    public Node caseThrow()
    {
        VarNode ret = pag.makeGlobalVarNode("EXCEPTION_NODE", rtThrowable);
        ret.setInterProcTarget();
        ret.setInterProcSource();
        return ret;
    }

    protected final RefType rtObject = Scene.v().getObjectType();
    protected final RefType rtClassLoader = RefType.v("java.lang.ClassLoader");
    protected final RefType rtString = RefType.v("java.lang.String");
    protected final RefType rtThread = RefType.v("java.lang.Thread");
    protected final RefType rtThreadGroup = RefType.v("java.lang.ThreadGroup");
    protected final RefType rtThrowable = Scene.v().getBaseExceptionType();
    protected PAG pag;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryContentsFinder.java

package soot.dava.toolkits.base.AST;

import java.util.*;
import soot.*;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTTryNode;
import soot.jimple.*;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.AST:
//            ASTAnalysis

public class TryContentsFinder extends ASTAnalysis
{

    public TryContentsFinder(soot.Singletons.Global g)
    {
        curExceptionSet = new IterableSet();
    }

    public static TryContentsFinder v()
    {
        return G.v().soot_dava_toolkits_base_AST_TryContentsFinder();
    }

    public int getAnalysisDepth()
    {
        return 2;
    }

    public IterableSet remove_CurExceptionSet()
    {
        IterableSet s = curExceptionSet;
        set_CurExceptionSet(new IterableSet());
        return s;
    }

    public void set_CurExceptionSet(IterableSet curExceptionSet)
    {
        this.curExceptionSet = curExceptionSet;
    }

    public void analyseThrowStmt(ThrowStmt s)
    {
        Value op = s.getOp();
        if(op instanceof Local)
            add_ThrownType(((Local)op).getType());
        else
        if(op instanceof FieldRef)
            add_ThrownType(((FieldRef)op).getType());
    }

    private void add_ThrownType(Type t)
    {
        if(t instanceof RefType)
            curExceptionSet.add(((RefType)t).getSootClass());
    }

    public void analyseInvokeExpr(InvokeExpr ie)
    {
        curExceptionSet.addAll(ie.getMethod().getExceptions());
    }

    public void analyseInstanceInvokeExpr(InstanceInvokeExpr iie)
    {
        analyseInvokeExpr(iie);
    }

    public void analyseASTNode(ASTNode n)
    {
        if(n instanceof ASTTryNode)
        {
            ASTTryNode tryNode = (ASTTryNode)n;
            ArrayList toRemove = new ArrayList();
            IterableSet tryExceptionSet = (IterableSet)node2ExceptionSet.get(tryNode.get_TryBodyContainer());
            if(tryExceptionSet == null)
            {
                tryExceptionSet = new IterableSet();
                node2ExceptionSet.put(tryNode.get_TryBodyContainer(), tryExceptionSet);
            }
            List catchBodies = tryNode.get_CatchList();
            List subBodies = tryNode.get_SubBodies();
            Iterator cit = catchBodies.iterator();
            do
            {
                if(!cit.hasNext())
                    break;
                Object catchBody = cit.next();
                SootClass exception = (SootClass)tryNode.get_ExceptionMap().get(catchBody);
                if(!catches_Exception(tryExceptionSet, exception) && !catches_RuntimeException(exception))
                    toRemove.add(catchBody);
            } while(true);
            Object catchBody;
            for(Iterator trit = toRemove.iterator(); trit.hasNext(); catchBodies.remove(catchBody))
            {
                catchBody = trit.next();
                subBodies.remove(catchBody);
            }

            IterableSet passingSet = (IterableSet)tryExceptionSet.clone();
            for(cit = catchBodies.iterator(); cit.hasNext(); passingSet.remove(tryNode.get_ExceptionMap().get(cit.next())));
            for(cit = catchBodies.iterator(); cit.hasNext(); passingSet.addAll(get_ExceptionSet(cit.next())));
            node2ExceptionSet.put(n, passingSet);
        } else
        {
            for(Iterator sbit = n.get_SubBodies().iterator(); sbit.hasNext();)
            {
                Iterator it = ((List)sbit.next()).iterator();
                while(it.hasNext()) 
                    add_ExceptionSet(n, get_ExceptionSet(it.next()));
            }

        }
        remove_CurExceptionSet();
    }

    public IterableSet get_ExceptionSet(Object node)
    {
        IterableSet fullSet = (IterableSet)node2ExceptionSet.get(node);
        if(fullSet == null)
        {
            fullSet = new IterableSet();
            node2ExceptionSet.put(node, fullSet);
        }
        return fullSet;
    }

    public void add_ExceptionSet(Object node, IterableSet s)
    {
        IterableSet fullSet = (IterableSet)node2ExceptionSet.get(node);
        if(fullSet == null)
        {
            fullSet = new IterableSet();
            node2ExceptionSet.put(node, fullSet);
        }
        fullSet.addAll(s);
    }

    private boolean catches_Exception(IterableSet tryExceptionSet, SootClass c)
    {
label0:
        {
            Iterator it = tryExceptionSet.iterator();
            do
            {
                if(!it.hasNext())
                    break label0;
                SootClass thrownException = (SootClass)it.next();
                do
                {
                    if(thrownException == c)
                        return true;
                    if(!thrownException.hasSuperclass())
                        break;
                    thrownException = thrownException.getSuperclass();
                } while(true);
            } while(true);
        }
        return false;
    }

    private boolean catches_RuntimeException(SootClass c)
    {
        if(c == Scene.v().getSootClass("java.lang.Throwable") || c == Scene.v().getSootClass("java.lang.Exception"))
            return true;
        SootClass caughtException = c;
        SootClass runtimeException = Scene.v().getSootClass("java.lang.RuntimeException");
        do
        {
            if(caughtException == runtimeException)
                return true;
            if(!caughtException.hasSuperclass())
                return false;
            caughtException = caughtException.getSuperclass();
        } while(true);
    }

    private IterableSet curExceptionSet;
    private final HashMap node2ExceptionSet = new HashMap();
}

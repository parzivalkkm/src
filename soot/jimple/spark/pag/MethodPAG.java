// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodPAG.java

package soot.jimple.spark.pag;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.spark.builder.GlobalNodeFactory;
import soot.jimple.spark.builder.MethodNodeFactory;
import soot.jimple.spark.internal.SparkLibraryHelper;
import soot.jimple.toolkits.pointer.util.NativeMethodDriver;
import soot.options.CGOptions;
import soot.options.SparkOptions;
import soot.util.NumberedString;
import soot.util.StringNumberer;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.spark.pag:
//            Node, VarNode, LocalVarNode, FieldRefNode, 
//            ValNode, PAG

public final class MethodPAG
{

    public PAG pag()
    {
        return pag;
    }

    protected MethodPAG(PAG pag, SootMethod m)
    {
        internalReader = internalEdges.reader();
        inReader = inEdges.reader();
        outReader = outEdges.reader();
        hasBeenAdded = false;
        hasBeenBuilt = false;
        this.pag = pag;
        method = m;
        nodeFactory = new MethodNodeFactory(pag, this);
    }

    public void addToPAG(Context varNodeParameter)
    {
        if(!hasBeenBuilt)
            throw new RuntimeException(String.format("No PAG built for context %s and method %s", new Object[] {
                varNodeParameter, method
            }));
        if(varNodeParameter == null)
        {
            if(hasBeenAdded)
                return;
            hasBeenAdded = true;
        } else
        {
            if(addedContexts == null)
                addedContexts = new HashSet();
            if(!addedContexts.add(varNodeParameter))
                return;
        }
        Node src;
        Node dst;
        for(QueueReader reader = internalReader.clone(); reader.hasNext(); pag.addEdge(src, dst))
        {
            src = (Node)reader.next();
            src = parameterize(src, varNodeParameter);
            dst = (Node)reader.next();
            dst = parameterize(dst, varNodeParameter);
        }

        Node src;
        Node dst;
        for(QueueReader reader = inReader.clone(); reader.hasNext(); pag.addEdge(src, dst))
        {
            src = (Node)reader.next();
            dst = (Node)reader.next();
            dst = parameterize(dst, varNodeParameter);
        }

        Node src;
        Node dst;
        for(QueueReader reader = outReader.clone(); reader.hasNext(); pag.addEdge(src, dst))
        {
            src = (Node)reader.next();
            src = parameterize(src, varNodeParameter);
            dst = (Node)reader.next();
        }

    }

    public void addInternalEdge(Node src, Node dst)
    {
        if(src == null)
            return;
        internalEdges.add(src);
        internalEdges.add(dst);
        if(hasBeenAdded)
            pag.addEdge(src, dst);
    }

    public void addInEdge(Node src, Node dst)
    {
        if(src == null)
            return;
        inEdges.add(src);
        inEdges.add(dst);
        if(hasBeenAdded)
            pag.addEdge(src, dst);
    }

    public void addOutEdge(Node src, Node dst)
    {
        if(src == null)
            return;
        outEdges.add(src);
        outEdges.add(dst);
        if(hasBeenAdded)
            pag.addEdge(src, dst);
    }

    public SootMethod getMethod()
    {
        return method;
    }

    public MethodNodeFactory nodeFactory()
    {
        return nodeFactory;
    }

    public static MethodPAG v(PAG pag, SootMethod m)
    {
        MethodPAG ret = (MethodPAG)G.v().MethodPAG_methodToPag.get(m);
        if(ret == null)
        {
            ret = new MethodPAG(pag, m);
            G.v().MethodPAG_methodToPag.put(m, ret);
        }
        return ret;
    }

    public void build()
    {
        if(hasBeenBuilt)
            return;
        hasBeenBuilt = true;
        if(method.isNative())
        {
            if(pag().getOpts().simulate_natives())
                buildNative();
        } else
        if(method.isConcrete() && !method.isPhantom())
            buildNormal();
        addMiscEdges();
    }

    protected VarNode parameterize(LocalVarNode vn, Context varNodeParameter)
    {
        SootMethod m = vn.getMethod();
        if(m != method && m != null)
            throw new RuntimeException((new StringBuilder()).append("VarNode ").append(vn).append(" with method ").append(m).append(" parameterized in method ").append(method).toString());
        else
            return pag().makeContextVarNode(vn, varNodeParameter);
    }

    protected FieldRefNode parameterize(FieldRefNode frn, Context varNodeParameter)
    {
        return pag().makeFieldRefNode((VarNode)parameterize(((Node) (frn.getBase())), varNodeParameter), frn.getField());
    }

    public Node parameterize(Node n, Context varNodeParameter)
    {
        if(varNodeParameter == null)
            return n;
        if(n instanceof LocalVarNode)
            return parameterize((LocalVarNode)n, varNodeParameter);
        if(n instanceof FieldRefNode)
            return parameterize((FieldRefNode)n, varNodeParameter);
        else
            return n;
    }

    protected void buildNormal()
    {
        Body b = method.retrieveActiveBody();
        Unit u;
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext(); nodeFactory.handleStmt((Stmt)u))
            u = (Unit)iterator.next();

    }

    protected void buildNative()
    {
        ValNode thisNode = null;
        ValNode retNode = null;
        if(!method.isStatic())
            thisNode = (ValNode)nodeFactory.caseThis();
        if(method.getReturnType() instanceof RefLikeType)
        {
            retNode = (ValNode)nodeFactory.caseRet();
            if(pag.getCGOpts().library() != 1)
            {
                Type retType = method.getReturnType();
                retType.apply(new SparkLibraryHelper(pag, retNode, method));
            }
        }
        ValNode args[] = new ValNode[method.getParameterCount()];
        for(int i = 0; i < method.getParameterCount(); i++)
            if(method.getParameterType(i) instanceof RefLikeType)
                args[i] = (ValNode)nodeFactory.caseParm(i);

        pag.nativeMethodDriver.process(method, thisNode, retNode, args);
    }

    protected void addMiscEdges()
    {
label0:
        {
            String signature = method.getSignature();
            if(method.getSubSignature().equals(mainSubSignature))
                addInEdge(pag().nodeFactory().caseArgv(), nodeFactory.caseParm(0));
            else
            if(signature.equals("<java.lang.Thread: void <init>(java.lang.ThreadGroup,java.lang.String)>"))
            {
                addInEdge(pag().nodeFactory().caseMainThread(), nodeFactory.caseThis());
                addInEdge(pag().nodeFactory().caseMainThreadGroup(), nodeFactory.caseParm(0));
            } else
            if(signature.equals("<java.lang.ref.Finalizer: void <init>(java.lang.Object)>"))
                addInEdge(nodeFactory.caseThis(), pag().nodeFactory().caseFinalizeQueue());
            else
            if(signature.equals("<java.lang.ref.Finalizer: void runFinalizer()>"))
                addInEdge(pag.nodeFactory().caseFinalizeQueue(), nodeFactory.caseThis());
            else
            if(signature.equals("<java.lang.ref.Finalizer: void access$100(java.lang.Object)>"))
                addInEdge(pag.nodeFactory().caseFinalizeQueue(), nodeFactory.caseParm(0));
            else
            if(signature.equals("<java.lang.ClassLoader: void <init>()>"))
                addInEdge(pag.nodeFactory().caseDefaultClassLoader(), nodeFactory.caseThis());
            else
            if(signature.equals("<java.lang.Thread: void exit()>"))
                addInEdge(pag.nodeFactory().caseMainThread(), nodeFactory.caseThis());
            else
            if(signature.equals("<java.security.PrivilegedActionException: void <init>(java.lang.Exception)>"))
            {
                addInEdge(pag.nodeFactory().caseThrow(), nodeFactory.caseParm(0));
                addInEdge(pag.nodeFactory().casePrivilegedActionException(), nodeFactory.caseThis());
            }
            if(method.getNumberedSubSignature().equals(sigCanonicalize))
            {
                for(SootClass cl = method.getDeclaringClass(); cl != null; cl = cl.getSuperclassUnsafe())
                    if(cl.equals(Scene.v().getSootClassUnsafe("java.io.FileSystem")))
                        addInEdge(pag.nodeFactory().caseCanonicalPath(), nodeFactory.caseRet());

            }
            boolean isImplicit = false;
            Iterator iterator = EntryPoints.v().implicit().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod implicitMethod = (SootMethod)iterator.next();
                if(!implicitMethod.getNumberedSubSignature().equals(method.getNumberedSubSignature()))
                    continue;
                isImplicit = true;
                break;
            } while(true);
            if(!isImplicit)
                break label0;
            for(SootClass c = method.getDeclaringClass(); !c.getName().equals("java.lang.ClassLoader"); c = c.getSuperclass())
                if(!c.hasSuperclass())
                    break label0;

            if(!method.getName().equals("<init>"))
            {
                addInEdge(pag().nodeFactory().caseDefaultClassLoader(), nodeFactory.caseThis());
                addInEdge(pag().nodeFactory().caseMainClassNameString(), nodeFactory.caseParm(0));
            }
        }
    }

    private PAG pag;
    private Set addedContexts;
    private final ChunkedQueue internalEdges = new ChunkedQueue();
    private final ChunkedQueue inEdges = new ChunkedQueue();
    private final ChunkedQueue outEdges = new ChunkedQueue();
    private final QueueReader internalReader;
    private final QueueReader inReader;
    private final QueueReader outReader;
    SootMethod method;
    protected MethodNodeFactory nodeFactory;
    protected boolean hasBeenAdded;
    protected boolean hasBeenBuilt;
    private static final String mainSubSignature = SootMethod.getSubSignature("main", Collections.singletonList(ArrayType.v(RefType.v("java.lang.String"), 1)), VoidType.v());
    protected final NumberedString sigCanonicalize = Scene.v().getSubSigNumberer().findOrAdd("java.lang.String canonicalize(java.lang.String)");

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnTheFlyJimpleBasedICFG.java

package soot.jimple.toolkits.ide.icfg;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.pointer.LocalMustNotAliasAnalysis;
import soot.options.Options;

// Referenced classes of package soot.jimple.toolkits.ide.icfg:
//            AbstractJimpleBasedICFG

public class OnTheFlyJimpleBasedICFG extends AbstractJimpleBasedICFG
{

    public transient OnTheFlyJimpleBasedICFG(SootMethod entryPoints[])
    {
        this(((Collection) (Arrays.asList(entryPoints))));
    }

    public OnTheFlyJimpleBasedICFG(Collection entryPoints)
    {
        bodyToLMNAA = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public LocalMustNotAliasAnalysis load(Body body)
                throws Exception
            {
                return new LocalMustNotAliasAnalysis(getOrCreateUnitGraph(body), body);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((Body)obj);
            }

            final OnTheFlyJimpleBasedICFG this$0;

            
            {
                this.this$0 = OnTheFlyJimpleBasedICFG.this;
                super();
            }
        }
);
        unitToCallees = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Set load(Unit u)
                throws Exception
            {
                Stmt stmt = (Stmt)u;
                InvokeExpr ie = stmt.getInvokeExpr();
                FastHierarchy fastHierarchy = Scene.v().getFastHierarchy();
                if(ie instanceof InstanceInvokeExpr)
                {
                    if(ie instanceof SpecialInvokeExpr)
                        return Collections.singleton(ie.getMethod());
                    InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                    Local base = (Local)iie.getBase();
                    RefType concreteType = ((LocalMustNotAliasAnalysis)bodyToLMNAA.getUnchecked(getBodyOf(u))).concreteType(base, stmt);
                    if(concreteType != null)
                    {
                        SootMethod singleTargetMethod = fastHierarchy.resolveConcreteDispatch(concreteType.getSootClass(), iie.getMethod());
                        return Collections.singleton(singleTargetMethod);
                    }
                    SootClass baseTypeClass;
                    if(base.getType() instanceof RefType)
                    {
                        RefType refType = (RefType)base.getType();
                        baseTypeClass = refType.getSootClass();
                    } else
                    if(base.getType() instanceof ArrayType)
                        baseTypeClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
                    else
                    if(base.getType() instanceof NullType)
                        return Collections.emptySet();
                    else
                        throw new InternalError((new StringBuilder()).append("Unexpected base type:").append(base.getType()).toString());
                    return fastHierarchy.resolveAbstractDispatch(baseTypeClass, iie.getMethod());
                } else
                {
                    return Collections.singleton(ie.getMethod());
                }
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((Unit)obj);
            }

            final OnTheFlyJimpleBasedICFG this$0;

            
            {
                this.this$0 = OnTheFlyJimpleBasedICFG.this;
                super();
            }
        }
);
        methodToCallers = new HashMap();
        SootMethod m;
        for(Iterator iterator = entryPoints.iterator(); iterator.hasNext(); initForMethod(m))
            m = (SootMethod)iterator.next();

    }

    protected Body initForMethod(SootMethod m)
    {
        if(!$assertionsDisabled && !Scene.v().hasFastHierarchy())
            throw new AssertionError();
        Body b = null;
        if(m.isConcrete())
        {
            SootClass declaringClass = m.getDeclaringClass();
            ensureClassHasBodies(declaringClass);
            synchronized(Scene.v())
            {
                b = m.retrieveActiveBody();
            }
            if(b != null)
            {
                Iterator iterator = b.getUnits().iterator();
                Unit u;
                do
                {
                    if(!iterator.hasNext())
                        break;
                    u = (Unit)iterator.next();
                } while(setOwnerStatement(u, b));
            }
        }
        if(!$assertionsDisabled && !Scene.v().hasFastHierarchy())
            throw new AssertionError();
        else
            return b;
    }

    private synchronized void ensureClassHasBodies(SootClass cl)
    {
        if(!$assertionsDisabled && !Scene.v().hasFastHierarchy())
            throw new AssertionError();
        if(cl.resolvingLevel() < 3)
        {
            Scene.v().forceResolve(cl.getName(), 3);
            Scene.v().getOrMakeFastHierarchy();
        }
        if(!$assertionsDisabled && !Scene.v().hasFastHierarchy())
            throw new AssertionError();
        else
            return;
    }

    public Set getCalleesOfCallAt(Unit u)
    {
        Set targets = (Set)unitToCallees.getUnchecked(u);
        SootMethod m;
        for(Iterator iterator = targets.iterator(); iterator.hasNext(); initForMethod(m))
        {
            m = (SootMethod)iterator.next();
            addCallerForMethod(u, m);
        }

        return targets;
    }

    private void addCallerForMethod(Unit callSite, SootMethod target)
    {
        synchronized(methodToCallers)
        {
            Set callers = (Set)methodToCallers.get(target);
            if(callers == null)
            {
                callers = new HashSet();
                methodToCallers.put(target, callers);
            }
            callers.add(callSite);
        }
    }

    public Set getCallersOf(SootMethod m)
    {
        Set callers = (Set)methodToCallers.get(m);
        return callers != null ? callers : Collections.emptySet();
    }

    public static void loadAllClassesOnClassPathToSignatures()
    {
        for(Iterator iterator = SourceLocator.explodeClassPath(Scene.v().getSootClassPath()).iterator(); iterator.hasNext();)
        {
            String path = (String)iterator.next();
            Iterator iterator1 = SourceLocator.v().getClassesUnder(path).iterator();
            while(iterator1.hasNext()) 
            {
                String cl = (String)iterator1.next();
                Scene.v().forceResolve(cl, 2);
            }
        }

    }

    public static void main(String args[])
    {
        PackManager.v().getPack("wjtp").add(new Transform("wjtp.onflyicfg", new SceneTransformer() {

            protected void internalTransform(String phaseName, Map options)
            {
                if(Scene.v().hasCallGraph())
                    throw new RuntimeException("call graph present!");
                OnTheFlyJimpleBasedICFG.loadAllClassesOnClassPathToSignatures();
                SootMethod mainMethod = Scene.v().getMainMethod();
                OnTheFlyJimpleBasedICFG icfg = new OnTheFlyJimpleBasedICFG(new SootMethod[] {
                    mainMethod
                });
                Set worklist = new LinkedHashSet();
                Set visited = new HashSet();
                worklist.add(mainMethod);
                int monomorphic = 0;
                int polymorphic = 0;
                while(!worklist.isEmpty()) 
                {
                    Iterator iter = worklist.iterator();
                    SootMethod currMethod = (SootMethod)iter.next();
                    iter.remove();
                    visited.add(currMethod);
                    System.err.println(currMethod);
                    Body body = currMethod.getActiveBody();
                    if(body != null)
                    {
                        Iterator iterator = body.getUnits().iterator();
                        while(iterator.hasNext()) 
                        {
                            Unit u = (Unit)iterator.next();
                            Stmt s = (Stmt)u;
                            if(s.containsInvokeExpr())
                            {
                                Set calleesOfCallAt = icfg.getCalleesOfCallAt(s);
                                if((s.getInvokeExpr() instanceof VirtualInvokeExpr) || (s.getInvokeExpr() instanceof InterfaceInvokeExpr))
                                {
                                    if(calleesOfCallAt.size() <= 1)
                                        monomorphic++;
                                    else
                                        polymorphic++;
                                    System.err.println((new StringBuilder()).append("mono: ").append(monomorphic).append("   poly: ").append(polymorphic).toString());
                                }
                                Iterator iterator1 = calleesOfCallAt.iterator();
                                while(iterator1.hasNext()) 
                                {
                                    SootMethod callee = (SootMethod)iterator1.next();
                                    if(!visited.contains(callee))
                                        System.err.println(callee);
                                }
                            }
                        }
                    }
                }
            }

        }
));
        Options.v().set_on_the_fly(true);
        Main.main(args);
    }

    public volatile Collection getCallersOf(Object obj)
    {
        return getCallersOf((SootMethod)obj);
    }

    public volatile Collection getCalleesOfCallAt(Object obj)
    {
        return getCalleesOfCallAt((Unit)obj);
    }

    protected final LoadingCache bodyToLMNAA;
    protected final LoadingCache unitToCallees;
    protected Map methodToCallers;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/ide/icfg/OnTheFlyJimpleBasedICFG.desiredAssertionStatus();

}

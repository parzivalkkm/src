// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultSourceSinkManager.java

package soot.jimple.infoflow.sourcesSinks.manager;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.definitions.*;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.util.Chain;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            SourceInfo, SinkInfo, ISourceSinkManager

public class DefaultSourceSinkManager
    implements ISourceSinkManager
{

    public DefaultSourceSinkManager(Collection sources, Collection sinks)
    {
        this(sources, sinks, null, null);
    }

    public DefaultSourceSinkManager(Collection sources, Collection sinks, Collection parameterTaintMethods, Collection returnTaintMethods)
    {
        interfacesOf = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Collection load(SootClass sc)
                throws Exception
            {
                Set set = new HashSet(sc.getInterfaceCount());
                SootClass i;
                for(Iterator iterator = sc.getInterfaces().iterator(); iterator.hasNext(); set.addAll((Collection)interfacesOf.getUnchecked(i)))
                {
                    i = (SootClass)iterator.next();
                    set.add(i);
                }

                SootClass superClass = sc.getSuperclassUnsafe();
                if(superClass != null)
                    set.addAll((Collection)interfacesOf.getUnchecked(superClass));
                return set;
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootClass)obj);
            }

            final DefaultSourceSinkManager this$0;

            
            {
                this.this$0 = DefaultSourceSinkManager.this;
                super();
            }
        }
);
        sourceDefs = sources;
        sinkDefs = sinks;
        parameterTaintMethodDefs = ((Collection) (parameterTaintMethods == null ? ((Collection) (new HashSet())) : parameterTaintMethods));
        returnTaintMethodDefs = ((Collection) (returnTaintMethods == null ? ((Collection) (new HashSet())) : returnTaintMethods));
    }

    public DefaultSourceSinkManager(ISourceSinkDefinitionProvider sourceSinkProvider)
    {
        interfacesOf = IDESolver.DEFAULT_CACHE_BUILDER.build(new _cls1());
        sourceDefs = new HashSet();
        sinkDefs = new HashSet();
        Iterator iterator = sourceSinkProvider.getSources().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ISourceSinkDefinition ssd = (ISourceSinkDefinition)iterator.next();
            if(ssd instanceof MethodSourceSinkDefinition)
            {
                MethodSourceSinkDefinition mssd = (MethodSourceSinkDefinition)ssd;
                sourceDefs.add(mssd.getMethod().getSignature());
            }
        } while(true);
        iterator = sourceSinkProvider.getSinks().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ISourceSinkDefinition ssd = (ISourceSinkDefinition)iterator.next();
            if(ssd instanceof MethodSourceSinkDefinition)
            {
                MethodSourceSinkDefinition mssd = (MethodSourceSinkDefinition)ssd;
                sinkDefs.add(mssd.getMethod().getSignature());
            }
        } while(true);
    }

    public void setSources(List sources)
    {
        sourceDefs = sources;
    }

    public void setSinks(List sinks)
    {
        sinkDefs = sinks;
    }

    public SourceInfo getSourceInfo(Stmt sCallSite, InfoflowManager manager)
    {
        SootMethod callee = sCallSite.containsInvokeExpr() ? sCallSite.getInvokeExpr().getMethod() : null;
        AccessPath targetAP = null;
        if(isSourceMethod(manager, sCallSite))
        {
            if(callee.getReturnType() != null && (sCallSite instanceof DefinitionStmt))
            {
                soot.Value leftOp = ((DefinitionStmt)sCallSite).getLeftOp();
                targetAP = manager.getAccessPathFactory().createAccessPath(leftOp, true);
            } else
            if(sCallSite.getInvokeExpr() instanceof InstanceInvokeExpr)
            {
                soot.Value base = ((InstanceInvokeExpr)sCallSite.getInvokeExpr()).getBase();
                targetAP = manager.getAccessPathFactory().createAccessPath(base, true);
            }
        } else
        if(sCallSite instanceof IdentityStmt)
        {
            IdentityStmt istmt = (IdentityStmt)sCallSite;
            if(istmt.getRightOp() instanceof ParameterRef)
            {
                ParameterRef pref = (ParameterRef)istmt.getRightOp();
                SootMethod currentMethod = (SootMethod)manager.getICFG().getMethodOf(istmt);
                if(parameterTaintMethods != null && parameterTaintMethods.contains(currentMethod))
                    targetAP = manager.getAccessPathFactory().createAccessPath(currentMethod.getActiveBody().getParameterLocal(pref.getIndex()), true);
            }
        }
        if(targetAP == null)
            return null;
        else
            return new SourceInfo(callee != null ? ((ISourceSinkDefinition) (new MethodSourceSinkDefinition(new SootMethodAndClass(callee)))) : null, targetAP);
    }

    protected boolean isSourceMethod(InfoflowManager manager, Stmt sCallSite)
    {
        if(!sCallSite.containsInvokeExpr())
            return false;
        SootMethod callee = sCallSite.getInvokeExpr().getMethod();
        if(sources.contains(callee))
            return true;
        String subSig = callee.getSubSignature();
        for(Iterator iterator = ((Collection)interfacesOf.getUnchecked(sCallSite.getInvokeExpr().getMethod().getDeclaringClass())).iterator(); iterator.hasNext();)
        {
            SootClass i = (SootClass)iterator.next();
            SootMethod sm = i.getMethodUnsafe(subSig);
            if(sm != null && sources.contains(sm))
                return true;
        }

        for(Iterator iterator1 = manager.getICFG().getCalleesOfCallAt(sCallSite).iterator(); iterator1.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator1.next();
            if(sources.contains(sm))
                return true;
        }

        return false;
    }

    public SinkInfo getSinkInfo(Stmt sCallSite, InfoflowManager manager, AccessPath ap)
    {
        if(returnTaintMethods != null && (sCallSite instanceof ReturnStmt))
        {
            SootMethod sm = (SootMethod)manager.getICFG().getMethodOf(sCallSite);
            if(returnTaintMethods != null && returnTaintMethods.contains(sm))
                return new SinkInfo(new MethodSourceSinkDefinition(new SootMethodAndClass(sm)));
        }
        if(sinks != null && !sinks.isEmpty() && sCallSite.containsInvokeExpr())
        {
            InvokeExpr iexpr = sCallSite.getInvokeExpr();
            SootMethodAndClass smac = isSinkMethod(manager, sCallSite);
            if(smac != null && SystemClassHandler.v().isTaintVisible(ap, iexpr.getMethod()))
            {
                if(ap == null)
                    return new SinkInfo(new MethodSourceSinkDefinition(smac));
                if(!ap.isStaticFieldRef())
                {
                    for(int i = 0; i < iexpr.getArgCount(); i++)
                        if(iexpr.getArg(i) == ap.getPlainValue() && (ap.getTaintSubFields() || ap.isLocal()))
                            return new SinkInfo(new MethodSourceSinkDefinition(smac));

                    if((iexpr instanceof InstanceInvokeExpr) && ((InstanceInvokeExpr)iexpr).getBase() == ap.getPlainValue())
                        return new SinkInfo(new MethodSourceSinkDefinition(smac));
                }
            }
        }
        return null;
    }

    protected SootMethodAndClass isSinkMethod(InfoflowManager manager, Stmt sCallSite)
    {
        SootMethod callee = sCallSite.getInvokeExpr().getMethod();
        if(sinks.contains(callee))
            return new SootMethodAndClass(callee);
        String subSig = callee.getSubSignature();
        for(Iterator iterator = ((Collection)interfacesOf.getUnchecked(sCallSite.getInvokeExpr().getMethod().getDeclaringClass())).iterator(); iterator.hasNext();)
        {
            SootClass i = (SootClass)iterator.next();
            SootMethod sm = i.getMethodUnsafe(subSig);
            if(sm != null && sinks.contains(sm))
                return new SootMethodAndClass(sm);
        }

        for(Iterator iterator1 = manager.getICFG().getCalleesOfCallAt(sCallSite).iterator(); iterator1.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator1.next();
            if(sinks.contains(sm))
                return new SootMethodAndClass(sm);
        }

        return null;
    }

    public void setParameterTaintMethods(List parameterTaintMethods)
    {
        parameterTaintMethodDefs = parameterTaintMethods;
    }

    public void setReturnTaintMethods(List returnTaintMethods)
    {
        returnTaintMethodDefs = returnTaintMethods;
    }

    public void initialize()
    {
        if(sourceDefs != null)
        {
            sources = new HashSet();
            Iterator iterator = sourceDefs.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String signature = (String)iterator.next();
                SootMethod sm = Scene.v().grabMethod(signature);
                if(sm != null)
                    sources.add(sm);
            } while(true);
            sourceDefs = null;
        }
        if(sinkDefs != null)
        {
            sinks = new HashSet();
            Iterator iterator1 = sinkDefs.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                String signature = (String)iterator1.next();
                SootMethod sm = Scene.v().grabMethod(signature);
                if(sm != null)
                    sinks.add(sm);
            } while(true);
            sinkDefs = null;
        }
        if(returnTaintMethodDefs != null)
        {
            returnTaintMethods = new HashSet();
            Iterator iterator2 = returnTaintMethodDefs.iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                String signature = (String)iterator2.next();
                SootMethod sm = Scene.v().grabMethod(signature);
                if(sm != null)
                    returnTaintMethods.add(sm);
            } while(true);
            returnTaintMethodDefs = null;
        }
        if(parameterTaintMethodDefs != null)
        {
            parameterTaintMethods = new HashSet();
            Iterator iterator3 = parameterTaintMethodDefs.iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                String signature = (String)iterator3.next();
                SootMethod sm = Scene.v().grabMethod(signature);
                if(sm != null)
                    parameterTaintMethods.add(sm);
            } while(true);
            parameterTaintMethodDefs = null;
        }
    }

    protected Collection sourceDefs;
    protected Collection sinkDefs;
    private Collection sources;
    private Collection sinks;
    private Collection returnTaintMethodDefs;
    private Collection parameterTaintMethodDefs;
    private Collection returnTaintMethods;
    private Collection parameterTaintMethods;
    protected final LoadingCache interfacesOf;
}

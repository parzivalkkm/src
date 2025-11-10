// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseSourceSinkManager.java

package soot.jimple.infoflow.sourcesSinks.manager;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import heros.solver.Pair;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.callbacks.CallbackDefinition;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.definitions.*;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.infoflow.values.IValueProvider;
import soot.jimple.infoflow.values.SimpleConstantValueProvider;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.*;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            SinkInfo, SourceInfo, ISourceSinkManager, IOneSourceAtATimeManager

public abstract class BaseSourceSinkManager
    implements ISourceSinkManager, IOneSourceAtATimeManager
{
    public static final class SourceType extends Enum
    {

        public static SourceType[] values()
        {
            return (SourceType[])$VALUES.clone();
        }

        public static SourceType valueOf(String name)
        {
            return (SourceType)Enum.valueOf(soot/jimple/infoflow/sourcesSinks/manager/BaseSourceSinkManager$SourceType, name);
        }

        public static final SourceType NoSource;
        public static final SourceType MethodCall;
        public static final SourceType Callback;
        public static final SourceType UISource;
        private static final SourceType $VALUES[];

        static 
        {
            NoSource = new SourceType("NoSource", 0);
            MethodCall = new SourceType("MethodCall", 1);
            Callback = new SourceType("Callback", 2);
            UISource = new SourceType("UISource", 3);
            $VALUES = (new SourceType[] {
                NoSource, MethodCall, Callback, UISource
            });
        }

        private SourceType(String s, int i)
        {
            super(s, i);
        }
    }


    public BaseSourceSinkManager(Collection sources, Collection sinks, InfoflowConfiguration config)
    {
        this(sources, sinks, Collections.emptySet(), config);
    }

    public BaseSourceSinkManager(Collection sources, Collection sinks, Set callbackMethods, InfoflowConfiguration config)
    {
        logger = LoggerFactory.getLogger(getClass());
        excludedMethods = new HashSet();
        oneSourceAtATime = false;
        osaatType = SourceType.MethodCall;
        osaatIterator = null;
        currentSource = null;
        valueProvider = new SimpleConstantValueProvider();
        interfacesOf = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Collection load(SootClass sc)
                throws Exception
            {
                Set set = new HashSet(sc.getInterfaceCount());
                SootClass i;
                for(Iterator iterator3 = sc.getInterfaces().iterator(); iterator3.hasNext(); set.addAll((Collection)interfacesOf.getUnchecked(i)))
                {
                    i = (SootClass)iterator3.next();
                    set.add(i);
                }

                if(sc.hasSuperclass())
                    set.addAll((Collection)interfacesOf.getUnchecked(sc.getSuperclass()));
                return set;
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootClass)obj);
            }

            final BaseSourceSinkManager this$0;

            
            {
                this.this$0 = BaseSourceSinkManager.this;
                super();
            }
        }
);
        sourceSinkConfig = config.getSourceSinkConfig();
        sourceDefs = new HashMultiMap();
        ISourceSinkDefinition am;
        for(Iterator iterator = sources.iterator(); iterator.hasNext(); sourceDefs.put(getSignature(am), am))
            am = (ISourceSinkDefinition)iterator.next();

        sinkDefs = new HashMultiMap();
        ISourceSinkDefinition am;
        for(Iterator iterator1 = sinks.iterator(); iterator1.hasNext(); sinkDefs.put(getSignature(am), am))
            am = (ISourceSinkDefinition)iterator1.next();

        this.callbackMethods = new HashMap();
        CallbackDefinition cb;
        for(Iterator iterator2 = callbackMethods.iterator(); iterator2.hasNext(); this.callbackMethods.put(cb.getTargetMethod(), cb))
            cb = (CallbackDefinition)iterator2.next();

        logger.info(String.format("Created a SourceSinkManager with %d sources, %d sinks, and %d callback methods.", new Object[] {
            Integer.valueOf(sourceDefs.size()), Integer.valueOf(sinkDefs.size()), Integer.valueOf(this.callbackMethods.size())
        }));
    }

    private String getSignature(ISourceSinkDefinition am)
    {
        if(am instanceof MethodSourceSinkDefinition)
        {
            MethodSourceSinkDefinition methodSource = (MethodSourceSinkDefinition)am;
            return methodSource.getMethod().getSignature();
        }
        if(am instanceof FieldSourceSinkDefinition)
        {
            FieldSourceSinkDefinition fieldSource = (FieldSourceSinkDefinition)am;
            return fieldSource.getFieldSignature();
        }
        if(am instanceof StatementSourceSinkDefinition)
            return "--GLOBAL--";
        else
            throw new RuntimeException(String.format("Invalid type of source/sink definition: %s", new Object[] {
                am.getClass().getName()
            }));
    }

    protected ISourceSinkDefinition getSinkDefinition(Stmt sCallSite, InfoflowManager manager, AccessPath ap)
    {
        ISourceSinkDefinition def = (ISourceSinkDefinition)sinkStatements.get(sCallSite);
        if(def != null)
            return def;
        if(sCallSite.containsInvokeExpr())
        {
            SootMethod callee = sCallSite.getInvokeExpr().getMethod();
            if(!SystemClassHandler.v().isTaintVisible(ap, callee))
                return null;
            ISourceSinkDefinition def = (ISourceSinkDefinition)sinkMethods.get(sCallSite.getInvokeExpr().getMethod());
            if(def != null)
                return def;
            String subSig = callee.getSubSignature();
            for(Iterator iterator = ((Collection)interfacesOf.getUnchecked(sCallSite.getInvokeExpr().getMethod().getDeclaringClass())).iterator(); iterator.hasNext();)
            {
                SootClass i = (SootClass)iterator.next();
                if(i.declaresMethod(subSig))
                {
                    ISourceSinkDefinition def = (ISourceSinkDefinition)sinkMethods.get(i.getMethod(subSig));
                    if(def != null)
                        return def;
                }
            }

            for(Iterator iterator1 = manager.getICFG().getCalleesOfCallAt(sCallSite).iterator(); iterator1.hasNext();)
            {
                SootMethod sm = (SootMethod)iterator1.next();
                ISourceSinkDefinition def = (ISourceSinkDefinition)sinkMethods.get(sm);
                if(def != null)
                    return def;
            }

            if(callee.getDeclaringClass().isPhantom())
            {
                ISourceSinkDefinition def = findDefinitionInHierarchy(callee, sinkMethods);
                if(def != null)
                    return def;
            }
            return null;
        } else
        {
            if(sCallSite instanceof AssignStmt)
            {
                AssignStmt assignStmt = (AssignStmt)sCallSite;
                if(assignStmt.getLeftOp() instanceof FieldRef)
                {
                    FieldRef fieldRef = (FieldRef)assignStmt.getLeftOp();
                    ISourceSinkDefinition def = (ISourceSinkDefinition)sinkFields.get(fieldRef.getField());
                    if(def != null)
                        return def;
                }
            } else
            if(sCallSite instanceof ReturnStmt)
                return (ISourceSinkDefinition)sinkReturnMethods.get(manager.getICFG().getMethodOf(sCallSite));
            return null;
        }
    }

    private static ISourceSinkDefinition findDefinitionInHierarchy(SootMethod callee, Map map)
    {
        String subSig = callee.getSubSignature();
        for(SootClass curClass = callee.getDeclaringClass(); curClass != null;)
        {
            SootMethod curMethod = curClass.getMethodUnsafe(subSig);
            if(curMethod != null)
            {
                ISourceSinkDefinition def = (ISourceSinkDefinition)map.get(curMethod);
                if(def != null)
                {
                    map.put(callee, def);
                    return def;
                }
            }
            if(curClass.hasSuperclass() && (curClass.isPhantom() || callee.hasTag("SimulatedCodeElementTag")))
                curClass = curClass.getSuperclass();
            else
                curClass = null;
        }

        return null;
    }

    public SinkInfo getSinkInfo(Stmt sCallSite, InfoflowManager manager, AccessPath ap)
    {
        if(excludedMethods.contains(manager.getICFG().getMethodOf(sCallSite)))
            return null;
        if(sCallSite.hasTag("SimulatedCodeElementTag"))
        {
            return null;
        } else
        {
            ISourceSinkDefinition def = getSinkDefinition(sCallSite, manager, ap);
            return def != null ? new SinkInfo(def) : null;
        }
    }

    public SourceInfo getSourceInfo(Stmt sCallSite, InfoflowManager manager)
    {
        if(excludedMethods.contains(manager.getICFG().getMethodOf(sCallSite)))
            return null;
        if(sCallSite.hasTag("SimulatedCodeElementTag"))
        {
            return null;
        } else
        {
            ISourceSinkDefinition def = getSource(sCallSite, manager.getICFG());
            return createSourceInfo(sCallSite, manager, def);
        }
    }

    protected SourceInfo createSourceInfo(Stmt sCallSite, InfoflowManager manager, ISourceSinkDefinition def)
    {
        if(def == null)
            return null;
        if(!sCallSite.containsInvokeExpr())
            if(sCallSite instanceof DefinitionStmt)
            {
                DefinitionStmt defStmt = (DefinitionStmt)sCallSite;
                return new SourceInfo(def, manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), null, null, null, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength, false));
            } else
            {
                return null;
            }
        InvokeExpr iexpr = sCallSite.getInvokeExpr();
        Type returnType = iexpr.getMethod().getReturnType();
        if((sCallSite instanceof DefinitionStmt) && returnType != null && returnType != VoidType.v())
        {
            DefinitionStmt defStmt = (DefinitionStmt)sCallSite;
            return new SourceInfo(def, manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), null, null, null, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength, false));
        }
        if((iexpr instanceof InstanceInvokeExpr) && returnType == VoidType.v())
        {
            InstanceInvokeExpr iinv = (InstanceInvokeExpr)sCallSite.getInvokeExpr();
            return new SourceInfo(def, manager.getAccessPathFactory().createAccessPath(iinv.getBase(), true));
        } else
        {
            return null;
        }
    }

    protected ISourceSinkDefinition getSourceMethod(SootMethod method)
    {
        if(oneSourceAtATime && (osaatType != SourceType.MethodCall || currentSource != method))
            return null;
        else
            return (ISourceSinkDefinition)sourceMethods.get(method);
    }

    protected ISourceSinkDefinition getSourceDefinition(SootMethod method)
    {
        if(oneSourceAtATime)
        {
            if(osaatType == SourceType.MethodCall && currentSource == method)
                return (ISourceSinkDefinition)sourceMethods.get(method);
            else
                return null;
        } else
        {
            return (ISourceSinkDefinition)sourceMethods.get(method);
        }
    }

    protected CallbackDefinition getCallbackDefinition(SootMethod method)
    {
        if(oneSourceAtATime)
        {
            if(osaatType == SourceType.Callback && currentSource == method)
                return (CallbackDefinition)callbackMethods.get(method);
            else
                return null;
        } else
        {
            return (CallbackDefinition)callbackMethods.get(method);
        }
    }

    protected ISourceSinkDefinition getSource(Stmt sCallSite, IInfoflowCFG cfg)
    {
        if(!$assertionsDisabled && cfg == null)
            throw new AssertionError();
        if(!$assertionsDisabled && !(cfg instanceof BiDiInterproceduralCFG))
            throw new AssertionError();
        ISourceSinkDefinition def = (ISourceSinkDefinition)sourceStatements.get(sCallSite);
        if(def != null)
            return def;
        def = null;
        if((!oneSourceAtATime || osaatType == SourceType.MethodCall) && sCallSite.containsInvokeExpr())
        {
            SootMethod callee = sCallSite.getInvokeExpr().getMethod();
            def = getSourceDefinition(callee);
            if(def != null)
                return def;
            String subSig = callee.getSubSignature();
            for(Iterator iterator = ((Collection)interfacesOf.getUnchecked(callee.getDeclaringClass())).iterator(); iterator.hasNext();)
            {
                SootClass i = (SootClass)iterator.next();
                SootMethod m = i.getMethodUnsafe(subSig);
                if(m != null)
                {
                    def = getSourceDefinition(m);
                    if(def != null)
                        return def;
                }
            }

            for(Iterator iterator1 = cfg.getCalleesOfCallAt(sCallSite).iterator(); iterator1.hasNext();)
            {
                SootMethod sm = (SootMethod)iterator1.next();
                def = getSourceDefinition(sm);
                if(def != null)
                    return def;
            }

            if(callee.getDeclaringClass().isPhantom() || callee.hasTag("SimulatedCodeElementTag"))
            {
                def = findDefinitionInHierarchy(callee, sourceMethods);
                if(def != null)
                    return def;
            }
        }
        if(!oneSourceAtATime || osaatType == SourceType.UISource)
        {
            def = getUISourceDefinition(sCallSite, cfg);
            if(def != null)
                return def;
        }
        def = checkCallbackParamSource(sCallSite, cfg);
        if(def != null)
            return def;
        def = checkFieldSource(sCallSite, cfg);
        if(def != null)
            return def;
        else
            return null;
    }

    private ISourceSinkDefinition checkFieldSource(Stmt stmt, IInfoflowCFG cfg)
    {
        if(stmt instanceof AssignStmt)
        {
            AssignStmt assignStmt = (AssignStmt)stmt;
            if(assignStmt.getRightOp() instanceof FieldRef)
            {
                FieldRef fieldRef = (FieldRef)assignStmt.getRightOp();
                return (ISourceSinkDefinition)sourceFields.get(fieldRef.getField());
            }
        }
        return null;
    }

    protected ISourceSinkDefinition checkCallbackParamSource(Stmt sCallSite, IInfoflowCFG cfg)
    {
label0:
        {
            if(sourceSinkConfig.getCallbackSourceMode() == soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.NoParametersAsSources)
                return null;
            if(oneSourceAtATime && osaatType != SourceType.Callback)
                return null;
            if(!(sCallSite instanceof IdentityStmt))
                return null;
            IdentityStmt is = (IdentityStmt)sCallSite;
            if(!(is.getRightOp() instanceof ParameterRef))
                return null;
            ParameterRef paramRef = (ParameterRef)is.getRightOp();
            SootMethod parentMethod = (SootMethod)cfg.getMethodOf(sCallSite);
            if(parentMethod == null)
                return null;
            if(!sourceSinkConfig.getEnableLifecycleSources() && isEntryPointMethod(parentMethod))
                return null;
            CallbackDefinition def = getCallbackDefinition(parentMethod);
            if(def == null)
                return null;
            if(sourceSinkConfig.getCallbackSourceMode() == soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.AllParametersAsSources)
                return MethodSourceSinkDefinition.createParameterSource(paramRef.getIndex(), soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.Callback);
            ISourceSinkDefinition sourceSinkDef = (ISourceSinkDefinition)sourceMethods.get(def.getParentMethod());
            if(!(sourceSinkDef instanceof MethodSourceSinkDefinition))
                break label0;
            MethodSourceSinkDefinition methodDef = (MethodSourceSinkDefinition)sourceSinkDef;
            if(sourceSinkConfig.getCallbackSourceMode() != soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.SourceListOnly || sourceSinkDef == null)
                break label0;
            Set methodParamDefs[] = methodDef.getParameters();
            if(methodParamDefs == null || methodParamDefs.length <= paramRef.getIndex())
                break label0;
            Set apTuples = methodDef.getParameters()[paramRef.getIndex()];
            if(apTuples == null || apTuples.isEmpty())
                break label0;
            Iterator iterator = apTuples.iterator();
            AccessPathTuple curTuple;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                curTuple = (AccessPathTuple)iterator.next();
            } while(!curTuple.getSourceSinkType().isSource());
            return sourceSinkDef;
        }
        return null;
    }

    protected abstract boolean isEntryPointMethod(SootMethod sootmethod);

    protected ISourceSinkDefinition getUISourceDefinition(Stmt sCallSite, IInfoflowCFG cfg)
    {
        return null;
    }

    public void initialize()
    {
        if(sourceDefs != null)
        {
            sourceMethods = new HashMap();
            sourceFields = new HashMap();
            sourceStatements = new HashMap();
            Iterator iterator = sourceDefs.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Pair entry = (Pair)iterator.next();
                ISourceSinkDefinition sourceSinkDef = (ISourceSinkDefinition)entry.getO2();
                if(sourceSinkDef instanceof MethodSourceSinkDefinition)
                {
                    SootMethodAndClass method = ((MethodSourceSinkDefinition)sourceSinkDef).getMethod();
                    String returnType = method.getReturnType();
                    if(returnType == null || returnType.isEmpty())
                    {
                        String className = method.getClassName();
                        String subSignatureWithoutReturnType = ((MethodSourceSinkDefinition)sourceSinkDef).getMethod().getSubSignature();
                        SootMethod sootMethod = grabMethodWithoutReturn(className, subSignatureWithoutReturnType);
                        if(sootMethod != null)
                            sourceMethods.put(sootMethod, sourceSinkDef);
                    } else
                    {
                        SootMethod sm = Scene.v().grabMethod((String)entry.getO1());
                        if(sm != null)
                            sourceMethods.put(sm, sourceSinkDef);
                    }
                } else
                if(sourceSinkDef instanceof FieldSourceSinkDefinition)
                {
                    soot.SootField sf = Scene.v().grabField((String)entry.getO1());
                    if(sf != null)
                        sourceFields.put(sf, sourceSinkDef);
                } else
                if(sourceSinkDef instanceof StatementSourceSinkDefinition)
                {
                    StatementSourceSinkDefinition sssd = (StatementSourceSinkDefinition)sourceSinkDef;
                    sourceStatements.put(sssd.getStmt(), sssd);
                }
            } while(true);
            sourceDefs = null;
        }
        if(sinkDefs != null)
        {
            sinkMethods = new HashMap();
            sinkFields = new HashMap();
            sinkReturnMethods = new HashMap();
            sinkStatements = new HashMap();
            Iterator iterator1 = sinkDefs.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Pair entry = (Pair)iterator1.next();
                ISourceSinkDefinition sourceSinkDef = (ISourceSinkDefinition)entry.getO2();
                if(sourceSinkDef instanceof MethodSourceSinkDefinition)
                {
                    MethodSourceSinkDefinition methodSourceSinkDef = (MethodSourceSinkDefinition)sourceSinkDef;
                    if(methodSourceSinkDef.getCallType() == soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.Return)
                    {
                        SootMethodAndClass method = methodSourceSinkDef.getMethod();
                        SootMethod m = Scene.v().grabMethod(method.getSignature());
                        if(m != null)
                            sinkReturnMethods.put(m, methodSourceSinkDef);
                    } else
                    {
                        SootMethodAndClass method = methodSourceSinkDef.getMethod();
                        String returnType = method.getReturnType();
                        boolean isMethodWithoutReturnType = returnType == null || returnType.isEmpty();
                        if(isMethodWithoutReturnType)
                        {
                            String className = method.getClassName();
                            String subSignatureWithoutReturnType = ((MethodSourceSinkDefinition)sourceSinkDef).getMethod().getSubSignature();
                            SootMethod sootMethod = grabMethodWithoutReturn(className, subSignatureWithoutReturnType);
                            if(sootMethod != null)
                                sinkMethods.put(sootMethod, sourceSinkDef);
                        } else
                        {
                            SootMethod sm = Scene.v().grabMethod((String)entry.getO1());
                            if(sm != null)
                                sinkMethods.put(sm, entry.getO2());
                        }
                    }
                } else
                if(sourceSinkDef instanceof FieldSourceSinkDefinition)
                {
                    soot.SootField sf = Scene.v().grabField((String)entry.getO1());
                    if(sf != null)
                        sinkFields.put(sf, sourceSinkDef);
                } else
                if(sourceSinkDef instanceof StatementSourceSinkDefinition)
                {
                    StatementSourceSinkDefinition sssd = (StatementSourceSinkDefinition)sourceSinkDef;
                    sinkStatements.put(sssd.getStmt(), sssd);
                }
            } while(true);
            sinkDefs = null;
        }
    }

    private SootMethod grabMethodWithoutReturn(String sootClassName, String subSignature)
    {
label0:
        {
            SootClass sootClass = Scene.v().getSootClassUnsafe(sootClassName);
            if(sootClass == null)
                return null;
            List sootMethods = null;
            if(sootClass.resolvingLevel() == 0)
                break label0;
            sootMethods = sootClass.getMethods();
            Iterator iterator = sootMethods.iterator();
            SootMethod s;
            String tempSignature[];
            do
            {
                if(!iterator.hasNext())
                    break label0;
                s = (SootMethod)iterator.next();
                tempSignature = s.getSubSignature().split(" ");
            } while(tempSignature.length != 2 || !tempSignature[1].equals(subSignature));
            return s;
        }
        return null;
    }

    public void setOneSourceAtATimeEnabled(boolean enabled)
    {
        oneSourceAtATime = enabled;
    }

    public boolean isOneSourceAtATimeEnabled()
    {
        return oneSourceAtATime;
    }

    public void resetCurrentSource()
    {
        osaatIterator = sourceMethods.keySet().iterator();
        osaatType = SourceType.MethodCall;
    }

    public void nextSource()
    {
        if(osaatType == SourceType.MethodCall || osaatType == SourceType.Callback)
            currentSource = (SootMethod)osaatIterator.next();
    }

    public boolean hasNextSource()
    {
        if(osaatType == SourceType.MethodCall)
            if(osaatIterator.hasNext())
            {
                return true;
            } else
            {
                osaatType = SourceType.Callback;
                osaatIterator = callbackMethods.keySet().iterator();
                return hasNextSource();
            }
        if(osaatType == SourceType.Callback)
            if(osaatIterator.hasNext())
            {
                return true;
            } else
            {
                osaatType = SourceType.UISource;
                return true;
            }
        if(osaatType == SourceType.UISource)
        {
            osaatType = SourceType.NoSource;
            return false;
        } else
        {
            return false;
        }
    }

    public void excludeMethod(SootMethod toExclude)
    {
        excludedMethods.add(toExclude);
    }

    private static final String GLOBAL_SIG = "--GLOBAL--";
    private final Logger logger;
    protected MultiMap sourceDefs;
    protected MultiMap sinkDefs;
    protected Map sourceMethods;
    protected Map sourceStatements;
    protected Map sinkMethods;
    protected Map sinkReturnMethods;
    protected Map callbackMethods;
    protected Map sourceFields;
    protected Map sinkFields;
    protected Map sinkStatements;
    protected final soot.jimple.infoflow.InfoflowConfiguration.SourceSinkConfiguration sourceSinkConfig;
    protected final Set excludedMethods;
    protected boolean oneSourceAtATime;
    protected SourceType osaatType;
    protected Iterator osaatIterator;
    protected SootMethod currentSource;
    protected IValueProvider valueProvider;
    protected final LoadingCache interfacesOf;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/sourcesSinks/manager/BaseSourceSinkManager.desiredAssertionStatus();

}

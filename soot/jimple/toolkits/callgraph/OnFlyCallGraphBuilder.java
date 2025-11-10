// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnFlyCallGraphBuilder.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dotnet.members.DotnetMethod;
import soot.jimple.*;
import soot.jimple.spark.pag.AllocDotField;
import soot.jimple.toolkits.annotation.nullcheck.NullnessAnalysis;
import soot.jimple.toolkits.reflection.ReflectionTraceInfo;
import soot.options.*;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.*;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            VirtualEdgesSummaries, InvokeCallSite, VirtualCallSite, ConstantArrayAnalysis, 
//            Edge, ContextManager, ReachableMethods, VirtualCalls, 
//            ReflectionModel, CallGraph

public class OnFlyCallGraphBuilder
{
    private static abstract class AbstractMethodIterator
        implements Iterator
    {

        protected void findNextMethod()
        {
            next = null;
            if(methodIterator != null)
                do
                    if(methodIterator.hasNext())
                    {
                        SootMethod n = (SootMethod)methodIterator.next();
                        if(n.isPublic() && !n.isStatic() && !n.isConstructor() && !n.isStaticInitializer() && n.isConcrete() && acceptMethod(n))
                        {
                            next = n;
                            return;
                        }
                    } else
                    {
                        if(!currClass.hasSuperclass())
                        {
                            methodIterator = null;
                            return;
                        }
                        SootClass superclass = currClass.getSuperclass();
                        if(superclass.isPhantom() || Scene.v().getObjectType().toString().equals(superclass.getName()))
                        {
                            methodIterator = null;
                            return;
                        }
                        methodIterator = superclass.methodIterator();
                        currClass = superclass;
                    }
                while(true);
            else
                return;
        }

        public boolean hasNext()
        {
            return next != null;
        }

        public SootMethod next()
        {
            SootMethod toRet = next;
            findNextMethod();
            return toRet;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        protected abstract boolean acceptMethod(SootMethod sootmethod);

        public volatile Object next()
        {
            return next();
        }

        private SootMethod next;
        private SootClass currClass;
        private Iterator methodIterator;

        AbstractMethodIterator(SootClass baseClass)
        {
            currClass = baseClass;
            next = null;
            methodIterator = baseClass.methodIterator();
            findNextMethod();
        }
    }

    static final class Guard
    {

        final SootMethod container;
        final Stmt stmt;
        final String message;

        public Guard(SootMethod container, Stmt stmt, String message)
        {
            this.container = container;
            this.stmt = stmt;
            this.message = message;
        }
    }

    public class TraceBasedReflectionModel
        implements ReflectionModel
    {

        public void classForName(SootMethod container, Stmt forNameInvokeStmt)
        {
            Set classNames = reflectionInfo.classForNameClassNames(container);
            if(classNames == null || classNames.isEmpty())
            {
                registerGuard(container, forNameInvokeStmt, "Class.forName() call site; Soot did not expect this site to be reached");
            } else
            {
                String clsName;
                for(Iterator iterator = classNames.iterator(); iterator.hasNext(); constantForName(clsName, container, forNameInvokeStmt))
                    clsName = (String)iterator.next();

            }
        }

        public void classNewInstance(SootMethod container, Stmt newInstanceInvokeStmt)
        {
            Set classNames = reflectionInfo.classNewInstanceClassNames(container);
            if(classNames == null || classNames.isEmpty())
            {
                registerGuard(container, newInstanceInvokeStmt, "Class.newInstance() call site; Soot did not expect this site to be reached");
            } else
            {
                Scene sc = Scene.v();
                Iterator iterator = classNames.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    String clsName = (String)iterator.next();
                    SootMethod constructor = sc.getSootClass(clsName).getMethodUnsafe(sigInit);
                    if(constructor != null)
                        addEdge(container, newInstanceInvokeStmt, constructor, Kind.REFL_CLASS_NEWINSTANCE);
                } while(true);
            }
        }

        public void contructorNewInstance(SootMethod container, Stmt newInstanceInvokeStmt)
        {
            Set constructorSignatures = reflectionInfo.constructorNewInstanceSignatures(container);
            if(constructorSignatures == null || constructorSignatures.isEmpty())
            {
                registerGuard(container, newInstanceInvokeStmt, "Constructor.newInstance(..) call site; Soot did not expect this site to be reached");
            } else
            {
                Scene sc = Scene.v();
                SootMethod constructor;
                for(Iterator iterator = constructorSignatures.iterator(); iterator.hasNext(); addEdge(container, newInstanceInvokeStmt, constructor, Kind.REFL_CONSTR_NEWINSTANCE))
                {
                    String constructorSignature = (String)iterator.next();
                    constructor = sc.getMethod(constructorSignature);
                }

            }
        }

        public void methodInvoke(SootMethod container, Stmt invokeStmt)
        {
            Set methodSignatures = reflectionInfo.methodInvokeSignatures(container);
            if(methodSignatures == null || methodSignatures.isEmpty())
            {
                registerGuard(container, invokeStmt, "Method.invoke(..) call site; Soot did not expect this site to be reached");
            } else
            {
                Scene sc = Scene.v();
                SootMethod method;
                for(Iterator iterator = methodSignatures.iterator(); iterator.hasNext(); addEdge(container, invokeStmt, method, Kind.REFL_INVOKE))
                {
                    String methodSignature = (String)iterator.next();
                    method = sc.getMethod(methodSignature);
                }

            }
        }

        private void registerGuard(SootMethod container, Stmt stmt, String string)
        {
            guards.add(new Guard(container, stmt, string));
            if(options.verbose())
            {
                OnFlyCallGraphBuilder.logger.debug((new StringBuilder()).append("Incomplete trace file: Class.forName() is called in method '").append(container).append("' but trace contains no information about the receiver class of this call.").toString());
                String s = options.guards();
                byte byte0 = -1;
                switch(s.hashCode())
                {
                case -1190396462: 
                    if(s.equals("ignore"))
                        byte0 = 0;
                    break;

                case 106934957: 
                    if(s.equals("print"))
                        byte0 = 1;
                    break;

                case 110339814: 
                    if(s.equals("throw"))
                        byte0 = 2;
                    break;
                }
                switch(byte0)
                {
                case 0: // '\0'
                    OnFlyCallGraphBuilder.logger.debug("Guarding strategy is set to 'ignore'. Will ignore this problem.");
                    break;

                case 1: // '\001'
                    OnFlyCallGraphBuilder.logger.debug("Guarding strategy is set to 'print'. Program will print a stack trace if this location is reached during execution.");
                    break;

                case 2: // '\002'
                    OnFlyCallGraphBuilder.logger.debug("Guarding strategy is set to 'throw'. Program will throw an error if this location is reached during execution.");
                    break;

                default:
                    throw new RuntimeException((new StringBuilder()).append("Invalid value for phase option (guarding): ").append(options.guards()).toString());
                }
            }
            if(!OnFlyCallGraphBuilder.registeredGuardsTransformation)
            {
                OnFlyCallGraphBuilder.registeredGuardsTransformation = true;
                PackManager.v().getPack("wjap").add(new Transform("wjap.guards", new SceneTransformer() {

                    protected void internalTransform(String phaseName, Map options)
                    {
                        Guard g;
                        for(Iterator iterator = guards.iterator(); iterator.hasNext(); insertGuard(g))
                            g = (Guard)iterator.next();

                    }

                    final TraceBasedReflectionModel this$1;

                
                {
                    this.this$1 = TraceBasedReflectionModel.this;
                    super();
                }
                }
));
                PhaseOptions.v().setPhaseOption("wjap.guards", "enabled");
            }
        }

        private void insertGuard(Guard guard)
        {
            if("ignore".equals(options.guards()))
                return;
            SootMethod container = guard.container;
            if(!container.hasActiveBody())
            {
                OnFlyCallGraphBuilder.logger.warn((new StringBuilder()).append("Tried to insert guard into ").append(container).append(" but couldn't because method has no body.").toString());
            } else
            {
                Jimple jimp = Jimple.v();
                Body body = container.getActiveBody();
                UnitPatchingChain units = body.getUnits();
                LocalGenerator lg = Scene.v().createLocalGenerator(body);
                RefType runtimeExceptionType = RefType.v("java.lang.Error");
                Local exceptionLocal = lg.generateLocal(runtimeExceptionType);
                AssignStmt assignStmt = jimp.newAssignStmt(exceptionLocal, jimp.newNewExpr(runtimeExceptionType));
                units.insertBefore(assignStmt, guard.stmt);
                SootMethodRef cref = runtimeExceptionType.getSootClass().getMethod("<init>", Collections.singletonList(RefType.v("java.lang.String"))).makeRef();
                InvokeStmt initStmt = jimp.newInvokeStmt(jimp.newSpecialInvokeExpr(exceptionLocal, cref, StringConstant.v(guard.message)));
                units.insertAfter(initStmt, assignStmt);
                String s = options.guards();
                byte byte0 = -1;
                switch(s.hashCode())
                {
                case 106934957: 
                    if(s.equals("print"))
                        byte0 = 0;
                    break;

                case 110339814: 
                    if(s.equals("throw"))
                        byte0 = 1;
                    break;
                }
                switch(byte0)
                {
                case 0: // '\0'
                    soot.jimple.VirtualInvokeExpr printStackTraceExpr = jimp.newVirtualInvokeExpr(exceptionLocal, Scene.v().getSootClass(Scene.v().getBaseExceptionType().toString()).getMethod("printStackTrace", Collections.emptyList()).makeRef());
                    units.insertAfter(jimp.newInvokeStmt(printStackTraceExpr), initStmt);
                    break;

                case 1: // '\001'
                    units.insertAfter(jimp.newThrowStmt(exceptionLocal), initStmt);
                    break;

                default:
                    throw new RuntimeException((new StringBuilder()).append("Invalid value for phase option (guarding): ").append(options.guards()).toString());
                }
            }
        }

        protected final Set guards;
        protected final ReflectionTraceInfo reflectionInfo;
        final OnFlyCallGraphBuilder this$0;


        private TraceBasedReflectionModel()
        {
            this.this$0 = OnFlyCallGraphBuilder.this;
            super();
            String logFile = options.reflection_log();
            if(logFile == null)
            {
                throw new InternalError("Trace based refection model enabled but no trace file given!?");
            } else
            {
                reflectionInfo = new ReflectionTraceInfo(logFile);
                guards = new HashSet();
                return;
            }
        }

    }

    public class TypeBasedReflectionModel extends DefaultReflectionModel
    {

        public void methodInvoke(SootMethod container, Stmt invokeStmt)
        {
            if(container.getDeclaringClass().isJavaLibraryClass())
            {
                super.methodInvoke(container, invokeStmt);
                return;
            }
            InstanceInvokeExpr d = (InstanceInvokeExpr)invokeStmt.getInvokeExpr();
            Value base = d.getArg(0);
            if(!(base instanceof Local))
            {
                super.methodInvoke(container, invokeStmt);
                return;
            } else
            {
                addInvokeCallSite(invokeStmt, container, d);
                return;
            }
        }

        final OnFlyCallGraphBuilder this$0;

        public TypeBasedReflectionModel()
        {
            this.this$0 = OnFlyCallGraphBuilder.this;
            super();
        }
    }

    public class DefaultReflectionModel
        implements ReflectionModel
    {

        public void classForName(SootMethod source, Stmt s)
        {
            List stringConstants = (List)methodToStringConstants.get(source);
            if(stringConstants == null)
                methodToStringConstants.put(source, stringConstants = new ArrayList());
            Value className = s.getInvokeExpr().getArg(0);
            if(className instanceof StringConstant)
            {
                String cls = ((StringConstant)className).value;
                constantForName(cls, source, s);
            } else
            if(className instanceof Local)
            {
                Local constant = (Local)className;
                if(options.safe_forname())
                {
                    SootMethod tgt;
                    for(Iterator iterator = EntryPoints.v().clinits().iterator(); iterator.hasNext(); addEdge(source, s, tgt, Kind.CLINIT))
                        tgt = (SootMethod)iterator.next();

                } else
                {
                    EntryPoints ep = EntryPoints.v();
                    for(Iterator iterator1 = Scene.v().dynamicClasses().iterator(); iterator1.hasNext();)
                    {
                        SootClass cls = (SootClass)iterator1.next();
                        Iterator iterator2 = ep.clinitsOf(cls).iterator();
                        while(iterator2.hasNext()) 
                        {
                            SootMethod clinit = (SootMethod)iterator2.next();
                            addEdge(source, s, clinit, Kind.CLINIT);
                        }
                    }

                    VirtualCallSite site = new VirtualCallSite(s, source, null, null, Kind.CLINIT);
                    List sites = (List)stringConstToSites.get(constant);
                    if(sites == null)
                    {
                        stringConstToSites.put(constant, sites = new ArrayList());
                        stringConstants.add(constant);
                    }
                    sites.add(site);
                }
            }
        }

        public void classNewInstance(SootMethod source, Stmt s)
        {
            if(options.safe_newinstance())
            {
                SootMethod tgt;
                for(Iterator iterator = EntryPoints.v().inits().iterator(); iterator.hasNext(); addEdge(source, s, tgt, Kind.NEWINSTANCE))
                    tgt = (SootMethod)iterator.next();

            } else
            {
                Iterator iterator1 = Scene.v().dynamicClasses().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    SootClass cls = (SootClass)iterator1.next();
                    SootMethod sm = cls.getMethodUnsafe(sigInit);
                    if(sm != null)
                        addEdge(source, s, sm, Kind.NEWINSTANCE);
                } while(true);
                if(options.verbose())
                    OnFlyCallGraphBuilder.logger.warn((new StringBuilder()).append("Method ").append(source).append(" is reachable, and calls Class.newInstance; graph will be incomplete! Use safe-newinstance option for a conservative result.").toString());
            }
        }

        public void contructorNewInstance(SootMethod source, Stmt s)
        {
            if(options.safe_newinstance())
            {
                SootMethod tgt;
                for(Iterator iterator = EntryPoints.v().allInits().iterator(); iterator.hasNext(); addEdge(source, s, tgt, Kind.NEWINSTANCE))
                    tgt = (SootMethod)iterator.next();

            } else
            {
                for(Iterator iterator1 = Scene.v().dynamicClasses().iterator(); iterator1.hasNext();)
                {
                    SootClass cls = (SootClass)iterator1.next();
                    Iterator iterator2 = cls.getMethods().iterator();
                    while(iterator2.hasNext()) 
                    {
                        SootMethod m = (SootMethod)iterator2.next();
                        if("<init>".equals(m.getName()))
                            addEdge(source, s, m, Kind.NEWINSTANCE);
                    }
                }

                if(options.verbose())
                    OnFlyCallGraphBuilder.logger.warn((new StringBuilder()).append("Method ").append(source).append(" is reachable, and calls Constructor.newInstance; graph will be incomplete! Use safe-newinstance option for a conservative result.").toString());
            }
        }

        public void methodInvoke(SootMethod container, Stmt invokeStmt)
        {
            if(!warnedAlready(container))
            {
                if(options.verbose())
                    OnFlyCallGraphBuilder.logger.warn((new StringBuilder()).append("Call to java.lang.reflect.Method: invoke() from ").append(container).append("; graph will be incomplete!").toString());
                markWarned(container);
            }
        }

        private void markWarned(SootMethod m)
        {
            warnedAlready.add(m);
        }

        private boolean warnedAlready(SootMethod m)
        {
            return warnedAlready.contains(m);
        }

        protected final CGOptions options = new CGOptions(PhaseOptions.v().getPhaseOptions("cg"));
        protected final HashSet warnedAlready = new HashSet();
        final OnFlyCallGraphBuilder this$0;

        public DefaultReflectionModel()
        {
            this.this$0 = OnFlyCallGraphBuilder.this;
            super();
        }
    }


    public OnFlyCallGraphBuilder(ContextManager cm, ReachableMethods rm, boolean appOnly)
    {
        clRunnable = RefType.v("java.lang.Runnable");
        clAsyncTask = RefType.v("android.os.AsyncTask");
        clHandler = RefType.v("android.os.Handler");
        cicg = Scene.v().internalMakeCallGraph();
        analyzedMethods = new HashSet();
        baseToInvokeSite = new HashMultiMap();
        invokeArgsToInvokeSite = new HashMultiMap();
        invokeArgsToSize = new IdentityHashMap();
        allocDotFieldToLocal = new HashMultiMap();
        reachingArgTypes = new HashMultiMap();
        reachingBaseTypes = new HashMultiMap();
        targetsQueue = new ChunkedQueue();
        targets = targetsQueue.reader();
        virtualEdgeSummaries = initializeEdgeSummaries();
        nullnessCache = null;
        arrayCache = null;
        analysisKey = null;
        Scene sc = Scene.v();
        StringNumberer nmbr = sc.getSubSigNumberer();
        if(Options.v().src_prec() == 7)
            sigFinalize = nmbr.findOrAdd("void Finalize()");
        else
            sigFinalize = nmbr.findOrAdd("void finalize()");
        sigInit = nmbr.findOrAdd("void <init>()");
        sigForName = nmbr.findOrAdd("void <init>()");
        receiverToSites = new LargeNumberedMap(sc.getLocalNumberer());
        soot.util.IterableNumberer methodNumberer = sc.getMethodNumberer();
        methodToReceivers = new LargeNumberedMap(methodNumberer);
        methodToInvokeBases = new LargeNumberedMap(methodNumberer);
        methodToInvokeArgs = new LargeNumberedMap(methodNumberer);
        methodToStringConstants = new LargeNumberedMap(methodNumberer);
        stringConstToSites = new SmallNumberedMap();
        this.cm = cm;
        this.rm = rm;
        worklist = rm.listener();
        options = new CGOptions(PhaseOptions.v().getPhaseOptions("cg"));
        if(!options.verbose())
            logger.debug("[Call Graph] For information on where the call graph may be incomplete, use the verbose option to the cg phase.");
        if(options.reflection_log() == null || options.reflection_log().length() == 0)
        {
            if(options.types_for_invoke() && (new SparkOptions(PhaseOptions.v().getPhaseOptions("cg.spark"))).enabled())
                reflectionModel = new TypeBasedReflectionModel();
            else
                reflectionModel = new DefaultReflectionModel();
        } else
        {
            reflectionModel = new TraceBasedReflectionModel();
        }
        this.appOnly = appOnly;
    }

    public OnFlyCallGraphBuilder(ContextManager cm, ReachableMethods rm)
    {
        this(cm, rm, false);
    }

    protected VirtualEdgesSummaries initializeEdgeSummaries()
    {
        return new VirtualEdgesSummaries();
    }

    public ContextManager getContextManager()
    {
        return cm;
    }

    public LargeNumberedMap methodToReceivers()
    {
        return methodToReceivers;
    }

    public LargeNumberedMap methodToInvokeArgs()
    {
        return methodToInvokeArgs;
    }

    public LargeNumberedMap methodToInvokeBases()
    {
        return methodToInvokeBases;
    }

    public LargeNumberedMap methodToStringConstants()
    {
        return methodToStringConstants;
    }

    public void processReachables()
    {
        do
        {
            if(!worklist.hasNext())
            {
                rm.update();
                if(!worklist.hasNext())
                    break;
            }
            MethodOrMethodContext momc = (MethodOrMethodContext)worklist.next();
            SootMethod m = momc.method();
            if(!appOnly || m.getDeclaringClass().isApplicationClass())
            {
                if(analyzedMethods.add(m))
                    processNewMethod(m);
                processNewMethodContext(momc);
            }
        } while(true);
    }

    public boolean wantTypes(Local receiver)
    {
        return receiverToSites.get(receiver) != null || baseToInvokeSite.get(receiver) != null;
    }

    public void addBaseType(Local base, Context context, Type ty)
    {
        if(!$assertionsDisabled && context != null)
            throw new AssertionError();
        Set invokeSites = baseToInvokeSite.get(base);
        if(invokeSites != null && reachingBaseTypes.put(base, ty) && !invokeSites.isEmpty())
            resolveInvoke(invokeSites);
    }

    public void addInvokeArgType(Local argArray, Context context, Type t)
    {
        if(!$assertionsDisabled && context != null)
            throw new AssertionError();
        Set invokeSites = invokeArgsToInvokeSite.get(argArray);
        if(invokeSites != null && reachingArgTypes.put(argArray, t))
            resolveInvoke(invokeSites);
    }

    public void setArgArrayNonDetSize(Local argArray, Context context)
    {
        if(!$assertionsDisabled && context != null)
            throw new AssertionError();
        Set invokeSites = invokeArgsToInvokeSite.get(argArray);
        if(invokeSites != null && !invokeArgsToSize.containsKey(argArray))
        {
            invokeArgsToSize.put(argArray, null);
            resolveInvoke(invokeSites);
        }
    }

    public void addPossibleArgArraySize(Local argArray, int value, Context context)
    {
        if(!$assertionsDisabled && context != null)
            throw new AssertionError();
        Set invokeSites = invokeArgsToInvokeSite.get(argArray);
        if(invokeSites != null)
        {
            BitSet sizeSet = (BitSet)invokeArgsToSize.get(argArray);
            if(sizeSet == null || !sizeSet.isEmpty())
            {
                if(sizeSet == null)
                    invokeArgsToSize.put(argArray, sizeSet = new BitSet());
                if(!sizeSet.get(value))
                {
                    sizeSet.set(value);
                    resolveInvoke(invokeSites);
                }
            }
        }
    }

    private static Set resolveToClasses(Set rawTypes)
    {
        Set toReturn = new HashSet();
        if(!rawTypes.isEmpty())
        {
            FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
            Iterator iterator = rawTypes.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Type ty = (Type)iterator.next();
                if(ty instanceof AnySubType)
                {
                    AnySubType anySubType = (AnySubType)ty;
                    RefType base = anySubType.getBase();
                    Set classRoots;
                    if(base.getSootClass().isInterface())
                        classRoots = fh.getAllImplementersOfInterface(base.getSootClass());
                    else
                        classRoots = Collections.singleton(base.getSootClass());
                    toReturn.addAll(getTransitiveSubClasses(classRoots));
                } else
                if(ty instanceof RefType)
                    toReturn.add((RefType)ty);
            } while(true);
        }
        return toReturn;
    }

    private static Collection getTransitiveSubClasses(Set classRoots)
    {
        Set resolved = new HashSet();
        if(!classRoots.isEmpty())
        {
            FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
            LinkedList worklist = new LinkedList(classRoots);
            do
            {
                if(worklist.isEmpty())
                    break;
                SootClass cls = (SootClass)worklist.removeFirst();
                if(resolved.add(cls.getType()))
                    worklist.addAll(fh.getSubclassesOf(cls));
            } while(true);
        }
        return resolved;
    }

    private void resolveInvoke(Collection list)
    {
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            InvokeCallSite ics = (InvokeCallSite)iterator.next();
            Set s = reachingBaseTypes.get(ics.base());
            if(s != null && !s.isEmpty())
                if(ics.reachingTypes() != null)
                {
                    if(!$assertionsDisabled && ics.nullnessCode() == 0)
                        throw new AssertionError();
                    resolveStaticTypes(s, ics);
                } else
                {
                    boolean mustNotBeNull = ics.nullnessCode() == 1;
                    boolean mustBeNull = ics.nullnessCode() == 0;
                    if(mustBeNull || ics.nullnessCode() == -1 && (!invokeArgsToSize.containsKey(ics.argArray()) || !reachingArgTypes.containsKey(ics.argArray())))
                    {
                        Iterator iterator1 = resolveToClasses(s).iterator();
                        while(iterator1.hasNext()) 
                        {
                            Type bType = (Type)iterator1.next();
                            if(!$assertionsDisabled && !(bType instanceof RefType))
                                throw new AssertionError();
                            if(!(bType instanceof ArrayType))
                            {
                                SootClass baseClass = ((RefType)bType).getSootClass();
                                if(!$assertionsDisabled && baseClass.isInterface())
                                    throw new AssertionError();
                                Iterator mIt = getPublicNullaryMethodIterator(baseClass);
                                while(mIt.hasNext()) 
                                {
                                    SootMethod sm = (SootMethod)mIt.next();
                                    cm.addVirtualEdge(ics.getContainer(), ics.getStmt(), sm, Kind.REFL_INVOKE, null);
                                }
                            }
                        }
                    } else
                    {
                        Set reachingTypes = reachingArgTypes.get(ics.argArray());
                        if(reachingTypes == null || !invokeArgsToSize.containsKey(ics.argArray()))
                            if(!$assertionsDisabled && ics.nullnessCode() != 1)
                                throw new AssertionError(ics);
                            else
                                return;
                        BitSet methodSizes = (BitSet)invokeArgsToSize.get(ics.argArray());
                        Iterator iterator2 = resolveToClasses(s).iterator();
                        while(iterator2.hasNext()) 
                        {
                            Type bType = (Type)iterator2.next();
                            if(!$assertionsDisabled && !(bType instanceof RefLikeType))
                                throw new AssertionError();
                            if(!(bType instanceof NullType) && !(bType instanceof ArrayType))
                            {
                                SootClass baseClass = ((RefType)bType).getSootClass();
                                Iterator mIt = getPublicMethodIterator(baseClass, reachingTypes, methodSizes, mustNotBeNull);
                                while(mIt.hasNext()) 
                                {
                                    SootMethod sm = (SootMethod)mIt.next();
                                    cm.addVirtualEdge(ics.container(), ics.stmt(), sm, Kind.REFL_INVOKE, null);
                                }
                            }
                        }
                    }
                }
        }

    }

    private void resolveStaticTypes(Set s, InvokeCallSite ics)
    {
        ConstantArrayAnalysis.ArrayTypes at = ics.reachingTypes();
        Iterator iterator = resolveToClasses(s).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Type bType = (Type)iterator.next();
            if(!(bType instanceof ArrayType))
            {
                SootClass baseClass = ((RefType)bType).getSootClass();
                Iterator mIt = getPublicMethodIterator(baseClass, at);
                while(mIt.hasNext()) 
                {
                    SootMethod sm = (SootMethod)mIt.next();
                    cm.addVirtualEdge(ics.getContainer(), ics.getStmt(), sm, Kind.REFL_INVOKE, null);
                }
            }
        } while(true);
    }

    private static Iterator getPublicMethodIterator(SootClass baseClass, ConstantArrayAnalysis.ArrayTypes at)
    {
        return new AbstractMethodIterator(baseClass, at) {

            protected boolean acceptMethod(SootMethod m)
            {
                if(!at.possibleSizes.contains(Integer.valueOf(m.getParameterCount())))
                    return false;
                for(int i = 0; i < m.getParameterCount(); i++)
                {
                    Set possibleType = at.possibleTypes[i];
                    if(!possibleType.isEmpty() && !OnFlyCallGraphBuilder.isReflectionCompatible(m.getParameterType(i), possibleType))
                        return false;
                }

                return true;
            }

            final ConstantArrayAnalysis.ArrayTypes val$at;

            
            {
                at = arraytypes;
                super(baseClass);
            }
        }
;
    }

    private static PrimType[] narrowings(PrimType f)
    {
        if(f instanceof IntType)
            return INT_NARROWINGS;
        if(f instanceof ShortType)
            return SHORT_NARROWINGS;
        if(f instanceof LongType)
            return LONG_NARROWINGS;
        if(f instanceof ByteType)
            return BYTE_NARROWINGS;
        if(f instanceof FloatType)
            return FLOAT_NARROWINGS;
        if(f instanceof BooleanType)
            return BOOLEAN_NARROWINGS;
        if(f instanceof DoubleType)
            return DOUBLE_NARROWINGS;
        if(f instanceof CharType)
            return CHAR_NARROWINGS;
        else
            throw new RuntimeException((new StringBuilder()).append("Unexpected primitive type: ").append(f).toString());
    }

    private static boolean isReflectionCompatible(Type paramType, Set reachingTypes)
    {
        if(reachingTypes.contains(NullType.v()))
            return true;
        if(paramType instanceof RefLikeType)
        {
            FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
            for(Iterator iterator = reachingTypes.iterator(); iterator.hasNext();)
            {
                Type rType = (Type)iterator.next();
                if(fh.canStoreType(rType, paramType))
                    return true;
            }

            return false;
        } else
        if(paramType instanceof PrimType)
        {
            PrimType aprimtype[] = narrowings((PrimType)paramType);
            int i = aprimtype.length;
            for(int j = 0; j < i; j++)
            {
                PrimType narrowings = aprimtype[j];
                if(reachingTypes.contains(narrowings.boxedType()))
                    return true;
            }

            return false;
        } else
        {
            return false;
        }
    }

    private static Iterator getPublicMethodIterator(SootClass baseClass, Set reachingTypes, BitSet methodSizes, boolean mustNotBeNull)
    {
        if(baseClass.isPhantom())
            return Collections.emptyIterator();
        else
            return new AbstractMethodIterator(baseClass, methodSizes, mustNotBeNull, reachingTypes) {

                protected boolean acceptMethod(SootMethod n)
                {
                    if(methodSizes != null)
                    {
                        int nParams = n.getParameterCount();
                        boolean compatibleSize = methodSizes.get(nParams) || !mustNotBeNull && nParams == 0;
                        if(!compatibleSize)
                            return false;
                    }
                    for(Iterator iterator = n.getParameterTypes().iterator(); iterator.hasNext();)
                    {
                        Type pTy = (Type)iterator.next();
                        if(!OnFlyCallGraphBuilder.isReflectionCompatible(pTy, reachingTypes))
                            return false;
                    }

                    return true;
                }

                final BitSet val$methodSizes;
                final boolean val$mustNotBeNull;
                final Set val$reachingTypes;

            
            {
                methodSizes = bitset;
                mustNotBeNull = flag;
                reachingTypes = set;
                super(baseClass);
            }
            }
;
    }

    private static Iterator getPublicNullaryMethodIterator(SootClass baseClass)
    {
        if(baseClass.isPhantom())
            return Collections.emptyIterator();
        else
            return new AbstractMethodIterator(baseClass) {

                protected boolean acceptMethod(SootMethod n)
                {
                    return n.getParameterCount() == 0;
                }

            }
;
    }

    public void addType(Local receiver, Context srcContext, Type type, Context typeContext)
    {
        List rcvrToCallSites = (List)receiverToSites.get(receiver);
        if(rcvrToCallSites != null)
        {
            VirtualCalls virtualCalls = VirtualCalls.v();
            Scene sc = Scene.v();
            FastHierarchy fh = sc.getOrMakeFastHierarchy();
            Iterator iterator = rcvrToCallSites.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                VirtualCallSite site = (VirtualCallSite)iterator.next();
                if(!skipSite(site, fh, type))
                {
                    InstanceInvokeExpr iie = site.iie();
                    if((iie instanceof SpecialInvokeExpr) && !Kind.isFake(site.kind()))
                    {
                        SootMethod target = virtualCalls.resolveSpecial(iie.getMethodRef(), site.getContainer(), appOnly);
                        if(target != null)
                            targetsQueue.add(target);
                    } else
                    {
                        SootMethodRef ref = null;
                        Type receiverType = receiver.getType();
                        if(receiverType instanceof RefType)
                        {
                            SootClass receiverClass = ((RefType)receiverType).getSootClass();
                            MethodSubSignature subsig = site.subSig();
                            ref = sc.makeMethodRef(receiverClass, subsig.methodName, subsig.parameterTypes, subsig.getReturnType(), Kind.isStatic(site.kind()));
                        } else
                        {
                            ref = site.getStmt().getInvokeExpr().getMethodRef();
                        }
                        if(ref != null)
                        {
                            virtualCalls.resolve(type, receiver.getType(), ref, site.getContainer(), targetsQueue, appOnly);
                            if(!targets.hasNext() && options.resolve_all_abstract_invokes())
                                virtualCalls.resolveSuperType(type, receiver.getType(), iie.getMethodRef(), targetsQueue, appOnly);
                        }
                    }
                    while(targets.hasNext()) 
                    {
                        SootMethod target = (SootMethod)targets.next();
                        cm.addVirtualEdge(MethodContext.v(site.getContainer(), srcContext), site.getStmt(), target, site.kind(), typeContext);
                    }
                }
            } while(true);
        }
        if(baseToInvokeSite.get(receiver) != null)
            addBaseType(receiver, srcContext, type);
    }

    protected boolean skipSite(VirtualCallSite site, FastHierarchy fh, Type type)
    {
        Kind k = site.kind();
        if(k == Kind.THREAD)
            return !fh.canStoreType(type, clRunnable);
        if(k == Kind.EXECUTOR)
            return !fh.canStoreType(type, clRunnable);
        if(k == Kind.ASYNCTASK)
            return !fh.canStoreType(type, clAsyncTask);
        if(k == Kind.HANDLER)
            return !fh.canStoreType(type, clHandler);
        else
            return false;
    }

    public boolean wantStringConstants(Local stringConst)
    {
        return stringConstToSites.get(stringConst) != null;
    }

    public void addStringConstant(Local l, Context srcContext, String constant)
    {
        if(constant != null)
        {
            Scene sc = Scene.v();
            Iterator siteIt = ((List)stringConstToSites.get(l)).iterator();
            do
            {
                if(!siteIt.hasNext())
                    break;
                VirtualCallSite site = (VirtualCallSite)siteIt.next();
                int constLen = constant.length();
                if(constLen > 0 && constant.charAt(0) == '[')
                {
                    if(constLen <= 2 || constant.charAt(1) != 'L' || constant.charAt(constLen - 1) != ';')
                        continue;
                    constant = constant.substring(2, constLen - 1);
                }
                if(sc.containsClass(constant))
                {
                    SootClass sootcls = sc.getSootClass(constant);
                    if(!sootcls.isApplicationClass() && !sootcls.isPhantom())
                        sootcls.setLibraryClass();
                    Iterator iterator = EntryPoints.v().clinitsOf(sootcls).iterator();
                    while(iterator.hasNext()) 
                    {
                        SootMethod clinit = (SootMethod)iterator.next();
                        cm.addStaticEdge(MethodContext.v(site.getContainer(), srcContext), site.getStmt(), clinit, Kind.CLINIT);
                    }
                } else
                if(options.verbose())
                    logger.warn((new StringBuilder()).append("Class ").append(constant).append(" is a dynamic class and was not specified as such; graph will be incomplete!").toString());
            } while(true);
        } else
        if(options.verbose())
        {
            VirtualCallSite site;
            for(Iterator siteIt = ((List)stringConstToSites.get(l)).iterator(); siteIt.hasNext(); logger.warn((new StringBuilder()).append("Method ").append(site.getContainer()).append(" is reachable, and calls Class.forName on a non-constant String; graph will be incomplete! Use safe-forname option for a conservative result.").toString()))
                site = (VirtualCallSite)siteIt.next();

        }
    }

    public boolean wantArrayField(AllocDotField df)
    {
        return allocDotFieldToLocal.containsKey(df);
    }

    public void addInvokeArgType(AllocDotField df, Context context, Type type)
    {
        if(allocDotFieldToLocal.containsKey(df))
        {
            Local l;
            for(Iterator iterator = allocDotFieldToLocal.get(df).iterator(); iterator.hasNext(); addInvokeArgType(l, context, type))
                l = (Local)iterator.next();

        }
    }

    public boolean wantInvokeArg(Local receiver)
    {
        return invokeArgsToInvokeSite.containsKey(receiver);
    }

    public void addInvokeArgDotField(Local receiver, AllocDotField dot)
    {
        allocDotFieldToLocal.put(dot, receiver);
    }

    private void addInvokeCallSite(Stmt s, SootMethod container, InstanceInvokeExpr d)
    {
        Local l = (Local)d.getArg(0);
        Value argArray = d.getArg(1);
        InvokeCallSite ics;
        if(argArray instanceof NullConstant)
        {
            ics = new InvokeCallSite(s, container, d, l);
        } else
        {
            if(analysisKey != container)
            {
                soot.toolkits.graph.ExceptionalUnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(container.getActiveBody());
                nullnessCache = new NullnessAnalysis(graph);
                arrayCache = new ConstantArrayAnalysis(graph, container.getActiveBody());
                analysisKey = container;
            }
            Local argLocal = (Local)argArray;
            int nullnessCode;
            if(nullnessCache.isAlwaysNonNullBefore(s, argLocal))
                nullnessCode = 1;
            else
            if(nullnessCache.isAlwaysNullBefore(s, argLocal))
                nullnessCode = 0;
            else
                nullnessCode = -1;
            if(nullnessCode != 0 && arrayCache.isConstantBefore(s, argLocal))
            {
                ConstantArrayAnalysis.ArrayTypes reachingArgTypes = arrayCache.getArrayTypesBefore(s, argLocal);
                if(nullnessCode == -1)
                    reachingArgTypes.possibleSizes.add(Integer.valueOf(0));
                ics = new InvokeCallSite(s, container, d, l, reachingArgTypes, nullnessCode);
            } else
            {
                ics = new InvokeCallSite(s, container, d, l, argLocal, nullnessCode);
                invokeArgsToInvokeSite.put(argLocal, ics);
            }
        }
        baseToInvokeSite.put(l, ics);
    }

    private void addVirtualCallSite(Stmt s, SootMethod m, Local receiver, InstanceInvokeExpr iie, MethodSubSignature subSig, Kind kind)
    {
        List sites = (List)receiverToSites.get(receiver);
        if(sites == null)
        {
            receiverToSites.put(receiver, sites = new ArrayList());
            List receivers = (List)methodToReceivers.get(m);
            if(receivers == null)
                methodToReceivers.put(m, receivers = new ArrayList());
            receivers.add(receiver);
        }
        sites.add(new VirtualCallSite(s, m, iie, subSig, kind));
    }

    protected void processNewMethod(SootMethod m)
    {
        if(m.isConcrete())
        {
            Body b = m.retrieveActiveBody();
            getImplicitTargets(m);
            findReceivers(m, b);
        }
    }

    protected void findReceivers(SootMethod m, Body b)
    {
label0:
        {
            InvokeExpr ie;
label1:
            do
            {
                for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
                {
                    Unit u = (Unit)iterator.next();
                    Stmt s = (Stmt)u;
                    if(s.containsInvokeExpr())
                    {
                        ie = s.getInvokeExpr();
                        if(ie instanceof InstanceInvokeExpr)
                        {
                            InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                            Local receiver = (Local)iie.getBase();
                            MethodSubSignature subSig = new MethodSubSignature(iie.getMethodRef());
                            addVirtualCallSite(s, m, receiver, iie, new MethodSubSignature(iie.getMethodRef()), Edge.ieToKind(iie));
                            VirtualEdgesSummaries.VirtualEdge virtualEdge = virtualEdgeSummaries.getVirtualEdgesMatchingSubSig(subSig);
                            if(virtualEdge != null)
                            {
                                Iterator iterator2 = virtualEdge.targets.iterator();
                                while(iterator2.hasNext()) 
                                {
                                    VirtualEdgesSummaries.VirtualEdgeTarget t = (VirtualEdgesSummaries.VirtualEdgeTarget)iterator2.next();
                                    processVirtualEdgeSummary(m, s, receiver, t, virtualEdge.edgeType);
                                }
                            }
                        } else
                        if(ie instanceof DynamicInvokeExpr)
                        {
                            if(options.verbose())
                                logger.warn((new StringBuilder()).append("InvokeDynamic to ").append(ie).append(" not resolved during call-graph construction.").toString());
                        } else
                        {
                            SootMethod tgt = ie.getMethod();
                            if(tgt == null)
                                continue label1;
                            addEdge(m, s, tgt);
                            String signature = tgt.getSignature();
                            VirtualEdgesSummaries.VirtualEdge virtualEdge = virtualEdgeSummaries.getVirtualEdgesMatchingFunction(signature);
                            if(virtualEdge != null)
                            {
                                Iterator iterator1 = virtualEdge.targets.iterator();
                                while(iterator1.hasNext()) 
                                {
                                    VirtualEdgesSummaries.VirtualEdgeTarget t = (VirtualEdgesSummaries.VirtualEdgeTarget)iterator1.next();
                                    if(t instanceof VirtualEdgesSummaries.DirectTarget)
                                    {
                                        VirtualEdgesSummaries.DirectTarget directTarget = (VirtualEdgesSummaries.DirectTarget)t;
                                        if(!t.isBase())
                                        {
                                            Value runnable = ie.getArg(t.argIndex);
                                            if(runnable instanceof Local)
                                                addVirtualCallSite(s, m, (Local)runnable, null, directTarget.targetMethod, Kind.GENERIC_FAKE);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                break label0;
            } while(Options.v().ignore_resolution_errors());
            throw new InternalError((new StringBuilder()).append("Unresolved target ").append(ie.getMethod()).append(". Resolution error should have occured earlier.").toString());
        }
    }

    protected void processVirtualEdgeSummary(SootMethod m, Stmt s, Local receiver, VirtualEdgesSummaries.VirtualEdgeTarget target, Kind edgeType)
    {
        processVirtualEdgeSummary(m, s, s, receiver, target, edgeType);
    }

    protected void processVirtualEdgeSummary(SootMethod callSiteMethod, Stmt callSite, Stmt curStmt, Local receiver, VirtualEdgesSummaries.VirtualEdgeTarget target, Kind edgeType)
    {
        InvokeExpr ie = curStmt.getInvokeExpr();
        Local targetLocal = null;
        if(target.isBase())
            targetLocal = receiver;
        else
        if(target.argIndex < ie.getArgCount())
        {
            Value runnable = ie.getArg(target.argIndex);
            if(runnable instanceof Local)
                targetLocal = (Local)runnable;
        }
        if(targetLocal == null)
            return;
        if(target instanceof VirtualEdgesSummaries.DirectTarget)
        {
            VirtualEdgesSummaries.DirectTarget directTarget = (VirtualEdgesSummaries.DirectTarget)target;
            addVirtualCallSite(callSite, callSiteMethod, targetLocal, (InstanceInvokeExpr)ie, directTarget.targetMethod, edgeType);
        } else
        if(target instanceof VirtualEdgesSummaries.IndirectTarget)
        {
            VirtualEdgesSummaries.IndirectTarget w = (VirtualEdgesSummaries.IndirectTarget)target;
            List indirectSites = (List)receiverToSites.get(targetLocal);
            if(indirectSites != null)
            {
                for(Iterator iterator = (new ArrayList(indirectSites)).iterator(); iterator.hasNext();)
                {
                    VirtualCallSite site = (VirtualCallSite)iterator.next();
                    if(w.getTargetMethod().equals(site.subSig()))
                    {
                        Iterator iterator1 = w.getTargets().iterator();
                        while(iterator1.hasNext()) 
                        {
                            VirtualEdgesSummaries.VirtualEdgeTarget siteTarget = (VirtualEdgesSummaries.VirtualEdgeTarget)iterator1.next();
                            Stmt siteStmt = site.getStmt();
                            if(siteStmt.containsInvokeExpr())
                                processVirtualEdgeSummary(callSiteMethod, callSite, siteStmt, receiver, siteTarget, edgeType);
                        }
                    }
                }

            }
        }
    }

    private void getImplicitTargets(SootMethod source)
    {
        SootClass scl = source.getDeclaringClass();
        if(!source.isConcrete())
            return;
        if(source.getSubSignature().contains("<init>"))
            handleInit(source, scl);
        Iterator iterator = source.retrieveActiveBody().getUnits().iterator();
label0:
        do
        {
            Stmt s;
            Value rhs;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                Unit u = (Unit)iterator.next();
                s = (Stmt)u;
                if(s.containsInvokeExpr())
                {
                    InvokeExpr ie = s.getInvokeExpr();
                    SootMethodRef methodRef = ie.getMethodRef();
                    String s1 = methodRef.getDeclaringClass().getName();
                    byte byte0 = -1;
                    switch(s1.hashCode())
                    {
                    case 253453190: 
                        if(s1.equals("java.lang.reflect.Method"))
                            byte0 = 0;
                        break;

                    case -530663260: 
                        if(s1.equals("java.lang.Class"))
                            byte0 = 1;
                        break;

                    case -600300427: 
                        if(s1.equals("java.lang.reflect.Constructor"))
                            byte0 = 2;
                        break;
                    }
                    switch(byte0)
                    {
                    case 0: // '\0'
                        if("java.lang.Object invoke(java.lang.Object,java.lang.Object[])".equals(methodRef.getSubSignature().getString()))
                            reflectionModel.methodInvoke(source, s);
                        break;

                    case 1: // '\001'
                        if("java.lang.Object newInstance()".equals(methodRef.getSubSignature().getString()))
                            reflectionModel.classNewInstance(source, s);
                        break;

                    case 2: // '\002'
                        if("java.lang.Object newInstance(java.lang.Object[])".equals(methodRef.getSubSignature().getString()))
                            reflectionModel.contructorNewInstance(source, s);
                        break;
                    }
                    if(methodRef.getSubSignature() == sigForName)
                        reflectionModel.classForName(source, s);
                    if(ie instanceof StaticInvokeExpr)
                    {
                        SootClass cl = ie.getMethodRef().getDeclaringClass();
                        SootMethod clinit;
                        for(Iterator iterator2 = EntryPoints.v().clinitsOf(cl).iterator(); iterator2.hasNext(); addEdge(source, s, clinit, Kind.CLINIT))
                            clinit = (SootMethod)iterator2.next();

                    }
                }
                if(s.containsFieldRef())
                {
                    FieldRef fr = s.getFieldRef();
                    if(fr instanceof StaticFieldRef)
                    {
                        SootClass cl = fr.getFieldRef().declaringClass();
                        SootMethod clinit;
                        for(Iterator iterator1 = EntryPoints.v().clinitsOf(cl).iterator(); iterator1.hasNext(); addEdge(source, s, clinit, Kind.CLINIT))
                            clinit = (SootMethod)iterator1.next();

                    }
                }
                if(s instanceof AssignStmt)
                {
                    rhs = ((AssignStmt)s).getRightOp();
                    if(!(rhs instanceof NewExpr))
                        continue;
                    NewExpr r = (NewExpr)rhs;
                    SootClass cl = r.getBaseType().getSootClass();
                    Iterator iterator3 = EntryPoints.v().clinitsOf(cl).iterator();
                    while(iterator3.hasNext()) 
                    {
                        SootMethod clinit = (SootMethod)iterator3.next();
                        addEdge(source, s, clinit, Kind.CLINIT);
                    }
                }
                continue label0;
            } while(!(rhs instanceof NewArrayExpr) && !(rhs instanceof NewMultiArrayExpr));
            Type t = rhs.getType();
            if(t instanceof ArrayType)
                t = ((ArrayType)t).baseType;
            if(t instanceof RefType)
            {
                SootClass cl = ((RefType)t).getSootClass();
                Iterator iterator4 = EntryPoints.v().clinitsOf(cl).iterator();
                while(iterator4.hasNext()) 
                {
                    SootMethod clinit = (SootMethod)iterator4.next();
                    addEdge(source, s, clinit, Kind.CLINIT);
                }
            }
        } while(true);
    }

    protected void processNewMethodContext(MethodOrMethodContext momc)
    {
        SootMethod m = momc.method();
        Edge e;
        for(Iterator it = cicg.edgesOutOf(m); it.hasNext(); cm.addStaticEdge(momc, e.srcUnit(), e.tgt(), e.kind()))
            e = (Edge)it.next();

    }

    private void handleInit(SootMethod source, SootClass scl)
    {
        addEdge(source, null, scl, sigFinalize, Kind.FINALIZE);
    }

    private void constantForName(String cls, SootMethod src, Stmt srcUnit)
    {
        int clsLen = cls.length();
        if(clsLen > 0 && cls.charAt(0) == '[')
        {
            if(clsLen > 2 && cls.charAt(1) == 'L' && cls.charAt(clsLen - 1) == ';')
                constantForName(cls.substring(2, clsLen - 1), src, srcUnit);
        } else
        {
            Scene sc = Scene.v();
            if(sc.containsClass(cls))
            {
                SootClass sootcls = sc.getSootClass(cls);
                if(!sootcls.isPhantomClass())
                {
                    if(!sootcls.isApplicationClass())
                        sootcls.setLibraryClass();
                    SootMethod clinit;
                    for(Iterator iterator = EntryPoints.v().clinitsOf(sootcls).iterator(); iterator.hasNext(); addEdge(src, srcUnit, clinit, Kind.CLINIT))
                        clinit = (SootMethod)iterator.next();

                }
            } else
            if(options.verbose())
                logger.warn((new StringBuilder()).append("Class ").append(cls).append(" is a dynamic class and was not specified as such; graph will be incomplete!").toString());
        }
    }

    private void addEdge(SootMethod src, Stmt stmt, SootMethod tgt, Kind kind)
    {
        if(src.equals(tgt) && src.isStaticInitializer())
        {
            return;
        } else
        {
            cicg.addEdge(new Edge(src, stmt, tgt, kind));
            return;
        }
    }

    private void addEdge(SootMethod src, Stmt stmt, SootClass cls, NumberedString methodSubSig, Kind kind)
    {
        SootMethod sm = cls.getMethodUnsafe(methodSubSig);
        if(sm != null)
            addEdge(src, stmt, sm, kind);
    }

    private void addEdge(SootMethod src, Stmt stmt, SootMethod tgt)
    {
        InvokeExpr ie = stmt.getInvokeExpr();
        addEdge(src, stmt, tgt, Edge.ieToKind(ie));
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/callgraph/OnFlyCallGraphBuilder);
    static boolean registeredGuardsTransformation = false;
    private static final PrimType CHAR_NARROWINGS[];
    private static final PrimType INT_NARROWINGS[];
    private static final PrimType SHORT_NARROWINGS[];
    private static final PrimType LONG_NARROWINGS[];
    private static final ByteType BYTE_NARROWINGS[];
    private static final PrimType FLOAT_NARROWINGS[];
    private static final PrimType BOOLEAN_NARROWINGS[] = {
        BooleanType.v()
    };
    private static final PrimType DOUBLE_NARROWINGS[];
    protected final NumberedString sigFinalize;
    protected final NumberedString sigInit;
    protected final NumberedString sigForName;
    protected final RefType clRunnable;
    protected final RefType clAsyncTask;
    protected final RefType clHandler;
    private final CallGraph cicg;
    protected final LargeNumberedMap receiverToSites;
    protected final LargeNumberedMap methodToReceivers;
    protected final LargeNumberedMap methodToInvokeBases;
    protected final LargeNumberedMap methodToInvokeArgs;
    protected final LargeNumberedMap methodToStringConstants;
    protected final SmallNumberedMap stringConstToSites;
    protected final HashSet analyzedMethods;
    protected final MultiMap baseToInvokeSite;
    protected final MultiMap invokeArgsToInvokeSite;
    protected final Map invokeArgsToSize;
    protected final MultiMap allocDotFieldToLocal;
    protected final MultiMap reachingArgTypes;
    protected final MultiMap reachingBaseTypes;
    protected final ChunkedQueue targetsQueue;
    protected final QueueReader targets;
    protected final ReflectionModel reflectionModel;
    protected final CGOptions options;
    protected boolean appOnly;
    protected final ReachableMethods rm;
    protected final QueueReader worklist;
    protected final ContextManager cm;
    protected final VirtualEdgesSummaries virtualEdgeSummaries;
    protected NullnessAnalysis nullnessCache;
    protected ConstantArrayAnalysis arrayCache;
    protected SootMethod analysisKey;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/callgraph/OnFlyCallGraphBuilder.desiredAssertionStatus();

    static 
    {
        CharType cT = CharType.v();
        IntType iT = IntType.v();
        ShortType sT = ShortType.v();
        ByteType bT = ByteType.v();
        LongType lT = LongType.v();
        FloatType fT = FloatType.v();
        CHAR_NARROWINGS = (new PrimType[] {
            cT
        });
        INT_NARROWINGS = (new PrimType[] {
            iT, cT, sT, bT, sT
        });
        SHORT_NARROWINGS = (new PrimType[] {
            sT, bT
        });
        LONG_NARROWINGS = (new PrimType[] {
            lT, iT, cT, sT, bT, sT
        });
        BYTE_NARROWINGS = (new ByteType[] {
            bT
        });
        FLOAT_NARROWINGS = (new PrimType[] {
            fT, lT, iT, cT, sT, bT, sT
        });
        DOUBLE_NARROWINGS = (new PrimType[] {
            DoubleType.v(), fT, lT, iT, cT, sT, bT, sT
        });
    }





}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultCallbackAnalyzer.java

package soot.jimple.infoflow.android.callbacks;

import heros.solver.Pair;
import java.io.IOException;
import java.util.*;
import org.slf4j.Logger;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.callbacks.filters.ICallbackFilter;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.infoflow.values.IValueProvider;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.util.HashMultiMap;
import soot.util.MultiMap;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.infoflow.android.callbacks:
//            AbstractCallbackAnalyzer, ComponentReachableMethods, AndroidCallbackDefinition

public class DefaultCallbackAnalyzer extends AbstractCallbackAnalyzer
    implements IMemoryBoundedSolver
{

    public DefaultCallbackAnalyzer(InfoflowAndroidConfiguration config, Set entryPointClasses)
        throws IOException
    {
        super(config, entryPointClasses);
        callbackWorklist = null;
        entryPointUtils = new AndroidEntryPointUtils();
        notificationListeners = new HashSet();
        isKilled = null;
    }

    public DefaultCallbackAnalyzer(InfoflowAndroidConfiguration config, Set entryPointClasses, MultiMap viewCallbacks, String callbackFile)
        throws IOException
    {
        super(config, entryPointClasses, callbackFile);
        callbackWorklist = null;
        entryPointUtils = new AndroidEntryPointUtils();
        notificationListeners = new HashSet();
        isKilled = null;
        this.viewCallbacks = viewCallbacks;
    }

    public DefaultCallbackAnalyzer(InfoflowAndroidConfiguration config, Set entryPointClasses, MultiMap viewCallbacks, Set androidCallbacks)
        throws IOException
    {
        super(config, entryPointClasses, androidCallbacks);
        callbackWorklist = null;
        entryPointUtils = new AndroidEntryPointUtils();
        notificationListeners = new HashSet();
        isKilled = null;
        this.viewCallbacks = viewCallbacks;
    }

    public void collectCallbackMethods()
    {
        super.collectCallbackMethods();
        Transform transform = new Transform("wjtp.ajc", new SceneTransformer() {

            protected void internalTransform(String phaseName, Map options)
            {
                soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener;
                for(Iterator iterator = notificationListeners.iterator(); iterator.hasNext(); listener.notifySolverStarted(DefaultCallbackAnalyzer.this))
                    listener = (soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification)iterator.next();

                if(callbackWorklist == null)
                {
                    logger.info("Collecting callbacks in DEFAULT mode...");
                    callbackWorklist = new HashMultiMap();
                    findClassLayoutMappings();
                    Iterator iterator1 = entryPointClasses.iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        SootClass sc = (SootClass)iterator1.next();
                        if(isKilled != null)
                            break;
                        List methods = new ArrayList(entryPointUtils.getLifecycleMethods(sc));
                        analyzeReachableMethods(sc, methods);
                        analyzeMethodOverrideCallbacks(sc);
                        analyzeClassInterfaceCallbacks(sc, sc, sc);
                    } while(true);
                    reachableChangedListener = Scene.v().getReachableMethods().listener();
                    logger.info("Callback analysis done.");
                } else
                {
                    findClassLayoutMappings();
                    MultiMap reverseViewCallbacks = new HashMultiMap();
                    Pair i;
                    for(Iterator iterator3 = viewCallbacks.iterator(); iterator3.hasNext(); reverseViewCallbacks.put(((AndroidCallbackDefinition)i.getO2()).getTargetMethod(), i.getO1()))
                        i = (Pair)iterator3.next();

                    while(reachableChangedListener.hasNext()) 
                    {
                        SootMethod m = ((MethodOrMethodContext)reachableChangedListener.next()).method();
                        Set o = reverseViewCallbacks.get(m);
                        Iterator iterator4 = o.iterator();
                        while(iterator4.hasNext()) 
                        {
                            SootClass i = (SootClass)iterator4.next();
                            callbackWorklist.put(i, m);
                        }
                    }
                    logger.info(String.format("Running incremental callback analysis for %d components...", new Object[] {
                        Integer.valueOf(callbackWorklist.size())
                    }));
                    MultiMap workList = new HashMultiMap(callbackWorklist);
                    for(Iterator it = workList.keySet().iterator(); it.hasNext() && isKilled == null;)
                    {
                        SootClass componentClass = (SootClass)it.next();
                        Set callbacks = callbackWorklist.get(componentClass);
                        callbackWorklist.remove(componentClass);
                        Set activityComponents = fragmentClassesRev.get(componentClass);
                        if(activityComponents == null || activityComponents.isEmpty())
                            activityComponents = Collections.singleton(componentClass);
                        if(config.getCallbackConfig().getMaxCallbacksPerComponent() > 0 && callbacks.size() > config.getCallbackConfig().getMaxCallbacksPerComponent())
                        {
                            callbackMethods.remove(componentClass);
                            entryPointClasses.remove(componentClass);
                        } else
                        {
                            analyzeMethodOverrideCallbacks(componentClass);
                            SootClass activityComponent;
                            for(Iterator iterator5 = activityComponents.iterator(); iterator5.hasNext(); analyzeClassInterfaceCallbacks(componentClass, componentClass, activityComponent))
                            {
                                activityComponent = (SootClass)iterator5.next();
                                if(activityComponent == null)
                                    activityComponent = componentClass;
                            }

                            List entryClasses = new ArrayList(callbacks.size());
                            Iterator iterator6 = callbacks.iterator();
                            do
                            {
                                if(!iterator6.hasNext())
                                    break;
                                SootMethod sm = (SootMethod)iterator6.next();
                                if(sm != null)
                                    entryClasses.add(sm);
                            } while(true);
                            analyzeReachableMethods(componentClass, entryClasses);
                        }
                    }

                    logger.info("Incremental callback analysis done.");
                }
                soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener;
                for(Iterator iterator2 = notificationListeners.iterator(); iterator2.hasNext(); listener.notifySolverTerminated(DefaultCallbackAnalyzer.this))
                    listener = (soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification)iterator2.next();

            }

            final DefaultCallbackAnalyzer this$0;

            
            {
                this.this$0 = DefaultCallbackAnalyzer.this;
                super();
            }
        }
);
        PackManager.v().getPack("wjtp").add(transform);
    }

    private void analyzeReachableMethods(SootClass lifecycleElement, List methods)
    {
        ComponentReachableMethods rm = new ComponentReachableMethods(config, lifecycleElement, methods);
        rm.update();
        QueueReader reachableMethods = rm.listener();
        do
        {
            if(!reachableMethods.hasNext() || isKilled != null)
                break;
            ICallbackFilter filter;
            for(Iterator iterator = callbackFilters.iterator(); iterator.hasNext(); filter.setReachableMethods(rm))
                filter = (ICallbackFilter)iterator.next();

            SootMethod method = ((MethodOrMethodContext)reachableMethods.next()).method();
            if(method.isConcrete())
            {
                analyzeMethodForCallbackRegistrations(lifecycleElement, method);
                analyzeMethodForDynamicBroadcastReceiver(method);
                analyzeMethodForServiceConnection(method);
                analyzeMethodForFragmentTransaction(lifecycleElement, method);
                analyzeMethodForViewPagers(lifecycleElement, method);
            }
        } while(true);
    }

    protected boolean checkAndAddMethod(SootMethod method, SootMethod parentMethod, SootClass lifecycleClass, AndroidCallbackDefinition.CallbackType callbackType)
    {
        if(!excludedEntryPoints.contains(lifecycleClass) && super.checkAndAddMethod(method, parentMethod, lifecycleClass, callbackType))
        {
            callbackWorklist.put(lifecycleClass, method);
            return true;
        } else
        {
            return false;
        }
    }

    protected void checkAndAddFragment(SootClass componentClass, SootClass fragmentClass)
    {
        if(!excludedEntryPoints.contains(componentClass))
        {
            super.checkAndAddFragment(componentClass, fragmentClass);
            Iterator iterator = fragmentClass.getMethods().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod sm = (SootMethod)iterator.next();
                if(sm.isConstructor() || AndroidEntryPointConstants.getFragmentLifecycleMethods().contains(sm.getSubSignature()))
                    callbackWorklist.put(fragmentClass, sm);
            } while(true);
        }
    }

    private void findClassLayoutMappings()
    {
        if(rmIterator == null)
            rmIterator = Scene.v().getReachableMethods().listener();
        while(rmIterator.hasNext()) 
        {
            SootMethod sm = ((MethodOrMethodContext)rmIterator.next()).method();
            if(sm.isConcrete() && !SystemClassHandler.v().isClassInSystemPackage(sm.getDeclaringClass().getName()))
            {
                RefType fragmentType = RefType.v("android.app.Fragment");
                Iterator iterator = sm.retrieveActiveBody().getUnits().iterator();
                while(iterator.hasNext()) 
                {
                    Unit u = (Unit)iterator.next();
                    if(u instanceof Stmt)
                    {
                        Stmt stmt = (Stmt)u;
                        if(stmt.containsInvokeExpr())
                        {
                            InvokeExpr inv = stmt.getInvokeExpr();
                            if(invokesSetContentView(inv))
                            {
                                Iterator iterator1 = inv.getArgs().iterator();
                                do
                                {
                                    if(!iterator1.hasNext())
                                        break;
                                    Value val = (Value)iterator1.next();
                                    Integer intValue = (Integer)valueProvider.getValue(sm, stmt, val, java/lang/Integer);
                                    if(intValue != null)
                                        layoutClasses.put(sm.getDeclaringClass(), intValue);
                                } while(true);
                            }
                            if(invokesInflate(inv))
                            {
                                Integer intValue = (Integer)valueProvider.getValue(sm, stmt, inv.getArg(0), java/lang/Integer);
                                if(intValue != null)
                                    layoutClasses.put(sm.getDeclaringClass(), intValue);
                            }
                        }
                    }
                }
            }
        }
    }

    public void forceTerminate(ISolverTerminationReason reason)
    {
        isKilled = reason;
    }

    public boolean isTerminated()
    {
        return isKilled != null;
    }

    public boolean isKilled()
    {
        return isKilled != null;
    }

    public void reset()
    {
        isKilled = null;
    }

    public void addStatusListener(soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener)
    {
        notificationListeners.add(listener);
    }

    public void excludeEntryPoint(SootClass entryPoint)
    {
        super.excludeEntryPoint(entryPoint);
        callbackWorklist.remove(entryPoint);
        callbackMethods.remove(entryPoint);
    }

    public ISolverTerminationReason getTerminationReason()
    {
        return isKilled;
    }

    private MultiMap callbackWorklist;
    private AndroidEntryPointUtils entryPointUtils;
    private Set notificationListeners;
    private ISolverTerminationReason isKilled;
    private MultiMap viewCallbacks;
    QueueReader reachableChangedListener;
    Iterator rmIterator;








}

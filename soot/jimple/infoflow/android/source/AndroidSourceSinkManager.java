// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidSourceSinkManager.java

package soot.jimple.infoflow.android.source;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils;
import soot.jimple.infoflow.android.resources.ARSCFileParser;
import soot.jimple.infoflow.android.resources.controls.AndroidLayoutControl;
import soot.jimple.infoflow.callbacks.CallbackDefinition;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition;
import soot.jimple.infoflow.sourcesSinks.manager.*;
import soot.jimple.infoflow.values.IValueProvider;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.jimple.toolkits.scalar.ConstantPropagatorAndFolder;
import soot.tagkit.IntegerConstantValueTag;
import soot.tagkit.Tag;

public class AndroidSourceSinkManager extends BaseSourceSinkManager
    implements ISourceSinkManager, IOneSourceAtATimeManager
{

    public AndroidSourceSinkManager(Collection sources, Collection sinks, InfoflowAndroidConfiguration config)
    {
        this(sources, sinks, Collections.emptySet(), config, null);
    }

    public AndroidSourceSinkManager(Collection sources, Collection sinks, Set callbackMethods, InfoflowAndroidConfiguration config, Map layoutControls)
    {
        super(sources, sinks, callbackMethods, config);
        logger = LoggerFactory.getLogger(getClass());
        appPackageName = "";
        analyzedLayoutMethods = new HashSet();
        iccBaseClasses = null;
        entryPointUtils = new AndroidEntryPointUtils();
        this.layoutControls = layoutControls;
    }

    public void initialize()
    {
        super.initialize();
        smActivityFindViewById = Scene.v().grabMethod("<android.app.Activity: android.view.View findViewById(int)>");
        smViewFindViewById = Scene.v().grabMethod("<android.view.View: android.view.View findViewById(int)>");
        if(iccBaseClasses == null)
            iccBaseClasses = (new SootClass[] {
                Scene.v().getSootClass("android.content.Context"), Scene.v().getSootClass("android.content.ContentResolver"), Scene.v().getSootClass("android.app.Activity")
            });
    }

    private soot.jimple.infoflow.android.resources.ARSCFileParser.AbstractResource findResource(String resName, String resID, String packageName)
    {
        Iterator iterator = resourcePackages.iterator();
        soot.jimple.infoflow.android.resources.ARSCFileParser.ResType type;
        soot.jimple.infoflow.android.resources.ARSCFileParser.AbstractResource res;
label0:
        do
            if(iterator.hasNext())
            {
                soot.jimple.infoflow.android.resources.ARSCFileParser.ResPackage pkg = (soot.jimple.infoflow.android.resources.ARSCFileParser.ResPackage)iterator.next();
                boolean matches = (packageName == null || packageName.isEmpty()) && pkg.getPackageName().equals(appPackageName);
                matches |= pkg.getPackageName().equals(packageName);
                if(!matches)
                    continue;
                Iterator iterator1 = pkg.getDeclaredTypes().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    type = (soot.jimple.infoflow.android.resources.ARSCFileParser.ResType)iterator1.next();
                } while(!type.getTypeName().equals(resID));
                break;
            } else
            {
                return null;
            }
        while(true);
        res = type.getFirstResource(resName);
        return res;
    }

    private Integer findLastResIDAssignment(Stmt stmt, Local local, BiDiInterproceduralCFG cfg, Set doneSet)
    {
        if(!doneSet.add(stmt))
            return null;
        if(stmt instanceof AssignStmt)
        {
            AssignStmt assign = (AssignStmt)stmt;
            if(assign.getLeftOp() == local)
            {
                if(assign.getRightOp() instanceof IntConstant)
                    return Integer.valueOf(((IntConstant)assign.getRightOp()).value);
                if(assign.getRightOp() instanceof FieldRef)
                {
                    SootField field = ((FieldRef)assign.getRightOp()).getField();
                    for(Iterator iterator1 = field.getTags().iterator(); iterator1.hasNext(); logger.error(String.format("Constant %s was of unexpected type", new Object[] {
    field.toString()
})))
                    {
                        Tag tag = (Tag)iterator1.next();
                        if(tag instanceof IntegerConstantValueTag)
                            return Integer.valueOf(((IntegerConstantValueTag)tag).getIntValue());
                    }

                } else
                if(assign.getRightOp() instanceof InvokeExpr)
                {
                    InvokeExpr inv = (InvokeExpr)assign.getRightOp();
                    if(inv.getMethod().getName().equals("getIdentifier") && inv.getMethod().getDeclaringClass().getName().equals("android.content.res.Resources") && resourcePackages != null)
                    {
                        if(inv.getArgCount() != 3)
                        {
                            logger.error(String.format("Invalid parameter count (%d) for call to getIdentifier", new Object[] {
                                Integer.valueOf(inv.getArgCount())
                            }));
                            return null;
                        }
                        String resName = "";
                        String resID = "";
                        String packageName = "";
                        if(inv.getArg(0) instanceof StringConstant)
                            resName = ((StringConstant)inv.getArg(0)).value;
                        if(inv.getArg(1) instanceof StringConstant)
                            resID = ((StringConstant)inv.getArg(1)).value;
                        Value thirdArg = inv.getArg(2);
                        if(thirdArg instanceof StringConstant)
                            packageName = ((StringConstant)thirdArg).value;
                        else
                        if(thirdArg instanceof Local)
                            packageName = findLastStringAssignment(stmt, (Local)thirdArg, cfg);
                        else
                        if(thirdArg instanceof NullConstant)
                        {
                            return null;
                        } else
                        {
                            logger.error(String.format("Unknown parameter type %s in call to getIdentifier", new Object[] {
                                inv.getArg(2).getClass().getName()
                            }));
                            return null;
                        }
                        soot.jimple.infoflow.android.resources.ARSCFileParser.AbstractResource res = findResource(resName, resID, packageName);
                        if(res != null)
                            return Integer.valueOf(res.getResourceID());
                    }
                }
            }
        }
        for(Iterator iterator = cfg.getPredsOf(stmt).iterator(); iterator.hasNext();)
        {
            Unit pred = (Unit)iterator.next();
            if(pred instanceof Stmt)
            {
                Integer lastAssignment = findLastResIDAssignment((Stmt)pred, local, cfg, doneSet);
                if(lastAssignment != null)
                    return lastAssignment;
            }
        }

        return null;
    }

    public void setResourcePackages(List resourcePackages)
    {
        this.resourcePackages = resourcePackages;
    }

    public void setAppPackageName(String appPackageName)
    {
        this.appPackageName = appPackageName;
    }

    private String findLastStringAssignment(Stmt stmt, Local local, BiDiInterproceduralCFG cfg)
    {
        LinkedList workList = new LinkedList();
        Set seen = new HashSet();
        workList.add(stmt);
        while(!workList.isEmpty()) 
        {
            stmt = (Stmt)workList.removeFirst();
            if(stmt instanceof AssignStmt)
            {
                AssignStmt assign = (AssignStmt)stmt;
                if(assign.getLeftOp() == local && (assign.getRightOp() instanceof StringConstant))
                    return ((StringConstant)assign.getRightOp()).value;
            }
            Iterator iterator = cfg.getPredsOf(stmt).iterator();
            while(iterator.hasNext()) 
            {
                Unit pred = (Unit)iterator.next();
                if(pred instanceof Stmt)
                {
                    Stmt s = (Stmt)pred;
                    if(seen.add(s))
                        workList.add(s);
                }
            }
        }
        return null;
    }

    protected AndroidLayoutControl getLayoutControl(Stmt sCallSite, IInfoflowCFG cfg)
    {
        if(layoutControls == null)
            return null;
        SootMethod uiMethod = (SootMethod)cfg.getMethodOf(sCallSite);
        if(analyzedLayoutMethods.add(uiMethod))
            ConstantPropagatorAndFolder.v().transform(uiMethod.getActiveBody());
        InvokeExpr iexpr = sCallSite.getInvokeExpr();
        if(iexpr.getArgCount() != 1)
        {
            logger.error("Framework method call with unexpected number of arguments");
            return null;
        }
        Integer id = (Integer)valueProvider.getValue(uiMethod, sCallSite, iexpr.getArg(0), java/lang/Integer);
        if(id == null && (iexpr.getArg(0) instanceof Local))
            id = findLastResIDAssignment(sCallSite, (Local)iexpr.getArg(0), cfg, new HashSet(((SootMethod)cfg.getMethodOf(sCallSite)).getActiveBody().getUnits().size()));
        if(id == null)
        {
            logger.debug((new StringBuilder()).append("Could not find assignment to local ").append(((Local)iexpr.getArg(0)).getName()).append(" in method ").append(((SootMethod)cfg.getMethodOf(sCallSite)).getSignature()).toString());
            return null;
        }
        AndroidLayoutControl control = (AndroidLayoutControl)layoutControls.get(id);
        if(control == null)
            return null;
        else
            return control;
    }

    protected ISourceSinkDefinition getUISourceDefinition(Stmt sCallSite, IInfoflowCFG cfg)
    {
        SootMethod callee;
        boolean isResourceCall;
label0:
        {
            if(sourceSinkConfig.getLayoutMatchingMode() == soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.NoMatch || !sCallSite.containsInvokeExpr())
                return null;
            if(!(sCallSite instanceof AssignStmt))
                return null;
            InvokeExpr ie = sCallSite.getInvokeExpr();
            callee = ie.getMethod();
            isResourceCall = callee == smActivityFindViewById || callee == smViewFindViewById;
            if(isResourceCall)
                break label0;
            Iterator iterator = cfg.getCalleesOfCallAt(sCallSite).iterator();
            SootMethod cfgCallee;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                cfgCallee = (SootMethod)iterator.next();
            } while(cfgCallee != smActivityFindViewById && cfgCallee != smViewFindViewById);
            isResourceCall = true;
        }
        if(!isResourceCall && (callee.getDeclaringClass().getName().startsWith("android.support.v") || callee.getDeclaringClass().getName().startsWith("androidx.")) && callee.getSubSignature().equals(smActivityFindViewById.getSubSignature()))
            isResourceCall = true;
        if(isResourceCall)
        {
            if(sourceSinkConfig.getLayoutMatchingMode() == soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.MatchAll)
                return MethodSourceSinkDefinition.createReturnSource(soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
            AndroidLayoutControl control = getLayoutControl(sCallSite, cfg);
            if(control != null && sourceSinkConfig.getLayoutMatchingMode() == soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.MatchSensitiveOnly && control.isSensitive())
                return control.getSourceDefinition();
        }
        return null;
    }

    protected boolean isEntryPointMethod(SootMethod method)
    {
        return entryPointUtils.isEntryPointMethod(method);
    }

    protected ISourceSinkDefinition getSinkDefinition(Stmt sCallSite, InfoflowManager manager, AccessPath ap)
    {
        ISourceSinkDefinition definition = super.getSinkDefinition(sCallSite, manager, ap);
        if(definition != null)
            return definition;
        if(sCallSite.containsInvokeExpr())
        {
            SootMethod callee = sCallSite.getInvokeExpr().getMethod();
            String subSig = callee.getSubSignature();
            SootClass sc = callee.getDeclaringClass();
            boolean isParamTainted = false;
            if(ap != null && !sc.isInterface() && !ap.isStaticFieldRef())
            {
                int i = 0;
                do
                {
                    if(i >= sCallSite.getInvokeExpr().getArgCount())
                        break;
                    if(sCallSite.getInvokeExpr().getArg(i) == ap.getPlainValue())
                    {
                        isParamTainted = true;
                        break;
                    }
                    i++;
                } while(true);
            }
            if(isParamTainted || ap == null)
            {
                SootClass asootclass[] = iccBaseClasses;
                int j = asootclass.length;
                for(int k = 0; k < j; k++)
                {
                    SootClass clazz = asootclass[k];
                    if(!Scene.v().getOrMakeFastHierarchy().isSubclass(sc, clazz))
                        continue;
                    SootMethod sm = clazz.getMethodUnsafe(subSig);
                    if(sm == null)
                        continue;
                    ISourceSinkDefinition def = (ISourceSinkDefinition)sinkMethods.get(sm);
                    if(def != null)
                        return def;
                    break;
                }

            }
        }
        return null;
    }

    protected CallbackDefinition getCallbackDefinition(SootMethod method)
    {
        CallbackDefinition def = super.getCallbackDefinition(method);
        if(def instanceof AndroidCallbackDefinition)
        {
            AndroidCallbackDefinition d = (AndroidCallbackDefinition)def;
            if(d.getCallbackType() == soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition.CallbackType.Widget && sourceSinkConfig.getLayoutMatchingMode() != soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.MatchAll)
                return null;
        }
        return def;
    }

    private final Logger logger;
    protected static final String Activity_FindViewById = "<android.app.Activity: android.view.View findViewById(int)>";
    protected static final String View_FindViewById = "<android.view.View: android.view.View findViewById(int)>";
    protected SootMethod smActivityFindViewById;
    protected SootMethod smViewFindViewById;
    protected final Map layoutControls;
    protected List resourcePackages;
    protected String appPackageName;
    protected final Set analyzedLayoutMethods;
    protected SootClass iccBaseClasses[];
    protected AndroidEntryPointUtils entryPointUtils;
}

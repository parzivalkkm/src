// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.entryPointCreators.components.AbstractComponentEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.ActivityEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.BroadcastReceiverEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.ComponentEntryPointCollection;
import soot.jimple.infoflow.android.entryPointCreators.components.ContentProviderEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.FragmentEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.ServiceConnectionEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.ServiceEntryPointCreator;
import soot.jimple.infoflow.android.manifest.IAndroidApplication;
import soot.jimple.infoflow.android.manifest.IManifestHandler;
import soot.jimple.infoflow.cfg.LibraryClassPatcher;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.entryPointCreators.IEntryPointCreator;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.toolkits.scalar.NopEliminator;
import soot.options.Options;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators:
//            AbstractAndroidEntryPointCreator, AndroidEntryPointConstants, AndroidEntryPointUtils

public class AndroidEntryPointCreator extends AbstractAndroidEntryPointCreator
    implements IEntryPointCreator
{

    public AndroidEntryPointCreator(IManifestHandler manifest, Collection components)
    {
        super(manifest);
        callbackFunctions = new HashMultiMap();
        applicationClass = null;
        applicationLocal = null;
        activityLifecycleCallbacks = new HashMultiMap();
        applicationCallbackClasses = new HashMultiMap();
        callbackClassToField = new HashMap();
        fragmentClasses = null;
        this.components = components;
        overwriteDummyMainMethod = true;
    }

    protected SootMethod createDummyMainInternal()
    {
        reset();
        logger.info(String.format("Creating Android entry point for %d components...", new Object[] {
            Integer.valueOf(components.size())
        }));
        boolean hasContentProviders = false;
        NopStmt beforeContentProvidersStmt = Jimple.v().newNopStmt();
        body.getUnits().add(beforeContentProvidersStmt);
        Iterator iterator = components.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass currentClass = (SootClass)iterator.next();
            if(entryPointUtils.getComponentType(currentClass) == AndroidEntryPointUtils.ComponentType.ContentProvider)
            {
                Local localVal = generateClassConstructor(currentClass);
                if(localVal != null)
                {
                    localVarsForClasses.put(currentClass, localVal);
                    NopStmt thenStmt = Jimple.v().newNopStmt();
                    createIfStmt(thenStmt);
                    searchAndBuildMethod("boolean onCreate()", currentClass, localVal);
                    body.getUnits().add(thenStmt);
                    hasContentProviders = true;
                }
            }
        } while(true);
        if(hasContentProviders)
            createIfStmt(beforeContentProvidersStmt);
        initializeApplicationClass();
        if(applicationClass != null)
        {
            applicationLocal = generateClassConstructor(applicationClass);
            localVarsForClasses.put(applicationClass, applicationLocal);
            if(applicationLocal != null)
            {
                localVarsForClasses.put(applicationClass, applicationLocal);
                boolean hasApplicationCallbacks = applicationCallbackClasses != null && !applicationCallbackClasses.isEmpty();
                boolean hasActivityLifecycleCallbacks = activityLifecycleCallbacks != null && !activityLifecycleCallbacks.isEmpty();
                if(hasApplicationCallbacks || hasActivityLifecycleCallbacks)
                {
                    NopStmt beforeCbCons = Jimple.v().newNopStmt();
                    body.getUnits().add(beforeCbCons);
                    if(hasApplicationCallbacks)
                        createClassInstances(applicationCallbackClasses.keySet());
                    if(hasActivityLifecycleCallbacks)
                    {
                        createClassInstances(activityLifecycleCallbacks.keySet());
                        Iterator iterator3 = activityLifecycleCallbacks.keySet().iterator();
                        do
                        {
                            if(!iterator3.hasNext())
                                break;
                            SootClass sc = (SootClass)iterator3.next();
                            SootField fld = (SootField)callbackClassToField.get(sc);
                            Local lc = (Local)localVarsForClasses.get(sc);
                            if(sc != null && lc != null)
                                body.getUnits().add(Jimple.v().newAssignStmt(Jimple.v().newStaticFieldRef(fld.makeRef()), lc));
                        } while(true);
                    }
                    createIfStmt(beforeCbCons);
                }
                searchAndBuildMethod("void onCreate()", applicationClass, applicationLocal);
                SootClass scApplicationHolder = LibraryClassPatcher.createOrGetApplicationHolder();
                body.getUnits().add(Jimple.v().newAssignStmt(Jimple.v().newStaticFieldRef(scApplicationHolder.getFieldByName("application").makeRef()), applicationLocal));
            }
        }
        NopStmt outerStartStmt = Jimple.v().newNopStmt();
        body.getUnits().add(outerStartStmt);
        Map fragmentToMainMethod = new HashMap();
        for(Iterator iterator1 = fragmentClasses.keySet().iterator(); iterator1.hasNext();)
        {
            SootClass parentActivity = (SootClass)iterator1.next();
            Set fragments = fragmentClasses.get(parentActivity);
            Iterator iterator4 = fragments.iterator();
            while(iterator4.hasNext()) 
            {
                SootClass fragment = (SootClass)iterator4.next();
                FragmentEntryPointCreator entryPointCreator = new FragmentEntryPointCreator(fragment, applicationClass, manifest);
                entryPointCreator.setDummyClassName(mainMethod.getDeclaringClass().getName());
                entryPointCreator.setCallbacks(callbackFunctions.get(fragment));
                SootMethod fragmentMethod = entryPointCreator.createDummyMain();
                fragmentToMainMethod.put(fragment, fragmentMethod);
                componentToInfo.put(fragment, fragmentMethod);
            }
        }

        Stmt afterComponentStmt;
        for(Iterator iterator2 = components.iterator(); iterator2.hasNext(); body.getUnits().add(afterComponentStmt))
        {
            SootClass currentClass = (SootClass)iterator2.next();
            currentClass.setApplicationClass();
            AndroidEntryPointUtils.ComponentType componentType = entryPointUtils.getComponentType(currentClass);
            Stmt beforeComponentStmt = Jimple.v().newNopStmt();
            afterComponentStmt = Jimple.v().newNopStmt();
            body.getUnits().add(beforeComponentStmt);
            AbstractComponentEntryPointCreator componentCreator = null;
            static class _cls1
            {

                static final int $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[];

                static 
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType = new int[AndroidEntryPointUtils.ComponentType.values().length];
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.Activity.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.Service.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.GCMBaseIntentService.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.GCMListenerService.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.HostApduService.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.ServiceConnection.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.BroadcastReceiver.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[AndroidEntryPointUtils.ComponentType.ContentProvider.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                }
            }

            switch(_cls1..SwitchMap.soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType[componentType.ordinal()])
            {
            case 1: // '\001'
                Map curActivityToFragmentMethod = new HashMap();
                if(fragmentClasses != null)
                {
                    Set fragments = fragmentClasses.get(currentClass);
                    if(fragments != null && !fragments.isEmpty())
                    {
                        SootClass fragment;
                        for(Iterator iterator5 = fragments.iterator(); iterator5.hasNext(); curActivityToFragmentMethod.put(fragment, fragmentToMainMethod.get(fragment)))
                            fragment = (SootClass)iterator5.next();

                    }
                }
                componentCreator = new ActivityEntryPointCreator(currentClass, applicationClass, activityLifecycleCallbacks, callbackClassToField, curActivityToFragmentMethod, manifest);
                break;

            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
                componentCreator = new ServiceEntryPointCreator(currentClass, applicationClass, manifest);
                break;

            case 6: // '\006'
                componentCreator = new ServiceConnectionEntryPointCreator(currentClass, applicationClass, manifest);
                break;

            case 7: // '\007'
                componentCreator = new BroadcastReceiverEntryPointCreator(currentClass, applicationClass, manifest);
                break;

            case 8: // '\b'
                componentCreator = new ContentProviderEntryPointCreator(currentClass, applicationClass, manifest);
                break;

            default:
                componentCreator = null;
                break;
            }
            createIfStmt(afterComponentStmt);
            if(componentCreator != null)
            {
                componentCreator.setDummyClassName(mainMethod.getDeclaringClass().getName());
                componentCreator.setCallbacks(callbackFunctions.get(currentClass));
                SootMethod lifecycleMethod = componentCreator.createDummyMain();
                componentToInfo.put(currentClass, componentCreator.getComponentInfo());
                body.getUnits().add(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(lifecycleMethod.makeRef(), Collections.singletonList(NullConstant.v()))));
            }
            createIfStmt(beforeComponentStmt);
        }

        if(applicationLocal != null)
        {
            Unit beforeAppCallbacks = Jimple.v().newNopStmt();
            body.getUnits().add(beforeAppCallbacks);
            addApplicationCallbackMethods();
            createIfStmt(beforeAppCallbacks);
        }
        createIfStmt(outerStartStmt);
        if(applicationLocal != null)
            searchAndBuildMethod("void onTerminate()", applicationClass, applicationLocal);
        body.getUnits().add(Jimple.v().newReturnVoidStmt());
        NopEliminator.v().transform(body);
        eliminateSelfLoops();
        eliminateFallthroughIfs(body);
        if(Options.v().validate())
            mainMethod.getActiveBody().validate();
        return mainMethod;
    }

    private void initializeApplicationClass()
    {
label0:
        {
            IAndroidApplication app = manifest.getApplication();
            if(app == null)
                break label0;
            String applicationName = app.getName();
            if(applicationName == null || applicationName.isEmpty())
                return;
            Iterator iterator = components.iterator();
            SootClass currentClass;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                currentClass = (SootClass)iterator.next();
            } while(!entryPointUtils.isApplicationClass(currentClass) || !currentClass.getName().equals(applicationName));
            if(applicationClass != null && currentClass != applicationClass)
                throw new RuntimeException("Multiple application classes in app");
            applicationClass = currentClass;
        }
        if(applicationClass == null)
            return;
        SootClass scActCallbacks = Scene.v().getSootClassUnsafe("android.app.Application$ActivityLifecycleCallbacks");
        Collection callbacks = callbackFunctions.get(applicationClass);
        if(callbacks != null)
        {
            for(Iterator iterator1 = callbacks.iterator(); iterator1.hasNext();)
            {
                SootMethod smCallback = (SootMethod)iterator1.next();
                if(scActCallbacks != null && Scene.v().getOrMakeFastHierarchy().canStoreType(smCallback.getDeclaringClass().getType(), scActCallbacks.getType()))
                    activityLifecycleCallbacks.put(smCallback.getDeclaringClass(), smCallback.getSignature());
                else
                    applicationCallbackClasses.put(smCallback.getDeclaringClass(), smCallback.getSignature());
            }

        }
        SootClass callbackClass;
        SootField fld;
        for(Iterator iterator2 = activityLifecycleCallbacks.keySet().iterator(); iterator2.hasNext(); callbackClassToField.put(callbackClass, fld))
        {
            callbackClass = (SootClass)iterator2.next();
            String baseName = callbackClass.getName();
            if(baseName.contains("."))
                baseName = baseName.substring(baseName.lastIndexOf(".") + 1);
            SootClass dummyMainClass = mainMethod.getDeclaringClass();
            int idx = 0;
            String fieldName;
            for(fieldName = baseName; dummyMainClass.declaresFieldByName(fieldName);)
            {
                fieldName = (new StringBuilder()).append(baseName).append("_").append(idx).toString();
                idx++;
            }

            fld = Scene.v().makeSootField(fieldName, RefType.v(callbackClass), 10);
            mainMethod.getDeclaringClass().addField(fld);
        }

    }

    private void eliminateFallthroughIfs(Body body)
    {
        boolean changed = false;
        do
        {
            changed = false;
            IfStmt ifs = null;
            Iterator unitIt = body.getUnits().snapshotIterator();
            do
            {
                if(!unitIt.hasNext())
                    break;
                Unit u = (Unit)unitIt.next();
                if(ifs != null && ifs.getTarget() == u)
                {
                    body.getUnits().remove(ifs);
                    changed = true;
                }
                ifs = null;
                if(u instanceof IfStmt)
                    ifs = (IfStmt)u;
            } while(true);
        } while(changed);
    }

    private void addApplicationCallbackMethods()
    {
        if(!callbackFunctions.containsKey(applicationClass))
            return;
        if(applicationClass.isAbstract())
            return;
        if(applicationClass.isPhantom())
        {
            logger.warn("Skipping possible application callbacks in phantom class %s", applicationClass);
            return;
        }
        List lifecycleMethods = AndroidEntryPointConstants.getApplicationLifecycleMethods();
        for(Iterator iterator = applicationCallbackClasses.keySet().iterator(); iterator.hasNext();)
        {
            SootClass sc = (SootClass)iterator.next();
            Iterator iterator1 = applicationCallbackClasses.get(sc).iterator();
            while(iterator1.hasNext()) 
            {
                String methodSig = (String)iterator1.next();
                SootMethodAndClass methodAndClass = SootMethodRepresentationParser.v().parseSootMethodString(methodSig);
                String subSig = methodAndClass.getSubSignature();
                SootMethod method = findMethod(Scene.v().getSootClass(sc.getName()), subSig);
                if((sc != applicationClass || !lifecycleMethods.contains(subSig)) && (!activityLifecycleCallbacks.containsKey(sc) || !lifecycleMethods.contains(subSig)) && method != null && !SystemClassHandler.v().isClassInSystemPackage(method.getDeclaringClass().getName()))
                {
                    Local local = (Local)localVarsForClasses.get(sc);
                    if(local == null)
                    {
                        logger.warn(String.format("Could not create call to application callback %s. Local was null.", new Object[] {
                            method.getSignature()
                        }));
                    } else
                    {
                        NopStmt thenStmt = Jimple.v().newNopStmt();
                        createIfStmt(thenStmt);
                        buildMethodCall(method, local);
                        body.getUnits().add(thenStmt);
                    }
                }
            }
        }

    }

    public Collection getRequiredClasses()
    {
        Set requiredClasses = new HashSet(components.size());
        SootClass sc;
        for(Iterator iterator = components.iterator(); iterator.hasNext(); requiredClasses.add(sc.getName()))
            sc = (SootClass)iterator.next();

        return requiredClasses;
    }

    public void setFragments(MultiMap fragments)
    {
        fragmentClasses = fragments;
    }

    public Collection getAdditionalMethods()
    {
        return componentToInfo.getLifecycleMethods();
    }

    public Collection getAdditionalFields()
    {
        return componentToInfo.getAdditionalFields();
    }

    public ComponentEntryPointCollection getComponentToEntryPointInfo()
    {
        return componentToInfo;
    }

    public void setCallbackFunctions(MultiMap callbackFunctions)
    {
        this.callbackFunctions = callbackFunctions;
    }

    public MultiMap getCallbackFunctions()
    {
        return callbackFunctions;
    }

    public void reset()
    {
        super.reset();
        Iterator iterator = getAdditionalMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod sm = (SootMethod)iterator.next();
            if(sm.isDeclared())
                sm.getDeclaringClass().removeMethod(sm);
        } while(true);
        iterator = getAdditionalFields().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootField sf = (SootField)iterator.next();
            if(sf.isDeclared())
                sf.getDeclaringClass().removeField(sf);
        } while(true);
        iterator = callbackClassToField.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootField fld = (SootField)iterator.next();
            if(fld.isDeclared())
                fld.getDeclaringClass().removeField(fld);
        } while(true);
        componentToInfo.clear();
        callbackClassToField.clear();
    }

    public void setComponents(Collection components)
    {
        this.components = components;
    }

    public void removeGeneratedMethods(boolean removeClass)
    {
        SootClass mainClass = mainMethod.getDeclaringClass();
        if(removeClass)
            Scene.v().removeClass(mainClass);
        else
            mainClass.removeMethod(mainMethod);
        Iterator iterator = getAdditionalMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod sm = (SootMethod)iterator.next();
            if(sm.isDeclared())
            {
                SootClass declaringClass = sm.getDeclaringClass();
                if(declaringClass.isInScene())
                    declaringClass.removeMethod(sm);
            }
        } while(true);
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private static final boolean DEBUG = false;
    protected MultiMap callbackFunctions;
    private SootClass applicationClass;
    private Local applicationLocal;
    private MultiMap activityLifecycleCallbacks;
    private MultiMap applicationCallbackClasses;
    private Map callbackClassToField;
    private MultiMap fragmentClasses;
    private final ComponentEntryPointCollection componentToInfo = new ComponentEntryPointCollection();
    private Collection components;
}

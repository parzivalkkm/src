// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ActivityEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.jimple.infoflow.android.manifest.IManifestHandler;
import soot.jimple.infoflow.cfg.LibraryClassPatcher;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            AbstractComponentEntryPointCreator, ActivityEntryPointInfo, ComponentEntryPointInfo

public class ActivityEntryPointCreator extends AbstractComponentEntryPointCreator
{

    public ActivityEntryPointCreator(SootClass component, SootClass applicationClass, MultiMap activityLifecycleCallbacks, Map callbackClassToField, Map fragmentToMainMethod, IManifestHandler manifest)
    {
        super(component, applicationClass, manifest);
        resultIntentField = null;
        this.activityLifecycleCallbacks = activityLifecycleCallbacks;
        this.callbackClassToField = callbackClassToField;
        this.fragmentToMainMethod = fragmentToMainMethod;
    }

    protected void generateComponentLifecycle()
    {
        Set currentClassSet = Collections.singleton(component);
        Body body = mainMethod.getActiveBody();
        Set referenceClasses = new HashSet();
        if(applicationClass != null)
            referenceClasses.add(applicationClass);
        if(activityLifecycleCallbacks != null)
        {
            SootClass callbackClass;
            for(Iterator iterator = activityLifecycleCallbacks.keySet().iterator(); iterator.hasNext(); referenceClasses.add(callbackClass))
                callbackClass = (SootClass)iterator.next();

        }
        referenceClasses.add(component);
        Local applicationLocal = null;
        if(applicationClass != null)
        {
            applicationLocal = generator.generateLocal(RefType.v("android.app.Application"));
            SootClass scApplicationHolder = LibraryClassPatcher.createOrGetApplicationHolder();
            body.getUnits().add(Jimple.v().newAssignStmt(applicationLocal, Jimple.v().newStaticFieldRef(scApplicationHolder.getFieldByName("application").makeRef())));
            localVarsForClasses.put(applicationClass, applicationLocal);
        }
        SootClass sc;
        Local callbackLocal;
        for(Iterator iterator1 = callbackClassToField.keySet().iterator(); iterator1.hasNext(); localVarsForClasses.put(sc, callbackLocal))
        {
            sc = (SootClass)iterator1.next();
            callbackLocal = generator.generateLocal(RefType.v(sc));
            body.getUnits().add(Jimple.v().newAssignStmt(callbackLocal, Jimple.v().newStaticFieldRef(((SootField)callbackClassToField.get(sc)).makeRef())));
        }

        searchAndBuildMethod("void onCreate(android.os.Bundle)", component, thisLocal);
        SootClass callbackClass;
        for(Iterator iterator2 = activityLifecycleCallbacks.keySet().iterator(); iterator2.hasNext(); searchAndBuildMethod("void onActivityCreated(android.app.Activity,android.os.Bundle)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet))
            callbackClass = (SootClass)iterator2.next();

        if(fragmentToMainMethod != null && !fragmentToMainMethod.isEmpty())
        {
            SootMethod smFragment;
            List args;
            for(Iterator iterator3 = fragmentToMainMethod.keySet().iterator(); iterator3.hasNext(); body.getUnits().add(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(smFragment.makeRef(), args))))
            {
                SootClass scFragment = (SootClass)iterator3.next();
                smFragment = (SootMethod)fragmentToMainMethod.get(scFragment);
                args = new ArrayList();
                args.add(intentLocal);
                args.add(thisLocal);
            }

        }
        Stmt onStartStmt = searchAndBuildMethod("void onStart()", component, thisLocal);
        Stmt afterOnRestore = activityLifecycleCallbacks.keySet().iterator();
        do
        {
            if(!afterOnRestore.hasNext())
                break;
            SootClass callbackClass = (SootClass)afterOnRestore.next();
            Stmt s = searchAndBuildMethod("void onActivityStarted(android.app.Activity)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet);
            if(onStartStmt == null)
                onStartStmt = s;
        } while(true);
        if(onStartStmt == null)
            body.getUnits().add(onStartStmt = Jimple.v().newNopStmt());
        afterOnRestore = Jimple.v().newNopStmt();
        createIfStmt(afterOnRestore);
        searchAndBuildMethod("void onRestoreInstanceState(android.os.Bundle)", component, thisLocal, currentClassSet);
        body.getUnits().add(afterOnRestore);
        searchAndBuildMethod("void onPostCreate(android.os.Bundle)", component, thisLocal);
        Stmt onResumeStmt = Jimple.v().newNopStmt();
        body.getUnits().add(onResumeStmt);
        searchAndBuildMethod("void onResume()", component, thisLocal);
        SootClass callbackClass;
        for(Iterator iterator4 = activityLifecycleCallbacks.keySet().iterator(); iterator4.hasNext(); searchAndBuildMethod("void onActivityResumed(android.app.Activity)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet))
            callbackClass = (SootClass)iterator4.next();

        searchAndBuildMethod("void onPostResume()", component, thisLocal);
        if(callbacks != null && !callbacks.isEmpty())
        {
            NopStmt startWhileStmt = Jimple.v().newNopStmt();
            NopStmt endWhileStmt = Jimple.v().newNopStmt();
            body.getUnits().add(startWhileStmt);
            createIfStmt(endWhileStmt);
            addCallbackMethods();
            body.getUnits().add(endWhileStmt);
            createIfStmt(startWhileStmt);
        }
        searchAndBuildMethod("void onPause()", component, thisLocal);
        SootClass callbackClass;
        for(Iterator iterator5 = activityLifecycleCallbacks.keySet().iterator(); iterator5.hasNext(); searchAndBuildMethod("void onActivityPaused(android.app.Activity)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet))
            callbackClass = (SootClass)iterator5.next();

        searchAndBuildMethod("java.lang.CharSequence onCreateDescription()", component, thisLocal);
        searchAndBuildMethod("void onSaveInstanceState(android.os.Bundle)", component, thisLocal);
        SootClass callbackClass;
        for(Iterator iterator6 = activityLifecycleCallbacks.keySet().iterator(); iterator6.hasNext(); searchAndBuildMethod("void onActivitySaveInstanceState(android.app.Activity,android.os.Bundle)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet))
            callbackClass = (SootClass)iterator6.next();

        createIfStmt(onResumeStmt);
        Stmt onStop = searchAndBuildMethod("void onStop()", component, thisLocal);
        boolean hasAppOnStop = false;
        for(Iterator iterator7 = activityLifecycleCallbacks.keySet().iterator(); iterator7.hasNext();)
        {
            SootClass callbackClass = (SootClass)iterator7.next();
            Stmt onActStoppedStmt = searchAndBuildMethod("void onActivityStopped(android.app.Activity)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet);
            hasAppOnStop |= onActStoppedStmt != null;
        }

        if(hasAppOnStop && onStop != null)
            createIfStmt(onStop);
        NopStmt stopToDestroyStmt = Jimple.v().newNopStmt();
        createIfStmt(stopToDestroyStmt);
        searchAndBuildMethod("void onRestart()", component, thisLocal);
        body.getUnits().add(Jimple.v().newGotoStmt(onStartStmt));
        body.getUnits().add(stopToDestroyStmt);
        searchAndBuildMethod("void onDestroy()", component, thisLocal);
        SootClass callbackClass;
        for(Iterator iterator8 = activityLifecycleCallbacks.keySet().iterator(); iterator8.hasNext(); searchAndBuildMethod("void onActivityDestroyed(android.app.Activity)", callbackClass, (Local)localVarsForClasses.get(callbackClass), currentClassSet))
            callbackClass = (SootClass)iterator8.next();

    }

    protected void createAdditionalFields()
    {
        super.createAdditionalFields();
        String fieldName = "ipcResultIntent";
        int fieldIdx = 0;
        for(; component.declaresFieldByName(fieldName); fieldName = (new StringBuilder()).append("ipcResultIntent_").append(fieldIdx++).toString());
        resultIntentField = Scene.v().makeSootField(fieldName, RefType.v("android.content.Intent"), 1);
        resultIntentField.addTag(SimulatedCodeElementTag.TAG);
        component.addField(resultIntentField);
    }

    protected void createAdditionalMethods()
    {
        if(InfoflowAndroidConfiguration.getCreateActivityEntryMethods())
        {
            createGetIntentMethod();
            createSetIntentMethod();
            createSetResultMethod();
        }
    }

    private void createSetIntentMethod()
    {
        if(component.declaresMethod("void setIntent(android.content.Intent)"))
        {
            return;
        } else
        {
            Type intentType = RefType.v("android.content.Intent");
            SootMethod sm = Scene.v().makeSootMethod("setIntent", Collections.singletonList(intentType), VoidType.v(), 1);
            component.addMethod(sm);
            sm.addTag(SimulatedCodeElementTag.TAG);
            JimpleBody b = Jimple.v().newBody(sm);
            sm.setActiveBody(b);
            b.insertIdentityStmts();
            Local lcIntent = b.getParameterLocal(0);
            b.getUnits().add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(b.getThisLocal(), intentField.makeRef()), lcIntent));
            b.getUnits().add(Jimple.v().newReturnVoidStmt());
            return;
        }
    }

    private void createSetResultMethod()
    {
        if(component.declaresMethod("void setResult(int,android.content.Intent)"))
            return;
        Type intentType = RefType.v("android.content.Intent");
        List params = new ArrayList();
        params.add(IntType.v());
        params.add(intentType);
        SootMethod sm = Scene.v().makeSootMethod("setResult", params, VoidType.v(), 1);
        component.addMethod(sm);
        sm.addTag(SimulatedCodeElementTag.TAG);
        JimpleBody b = Jimple.v().newBody(sm);
        sm.setActiveBody(b);
        b.insertIdentityStmts();
        Local lcIntent = b.getParameterLocal(1);
        b.getUnits().add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(b.getThisLocal(), resultIntentField.makeRef()), lcIntent));
        b.getUnits().add(Jimple.v().newReturnVoidStmt());
        SootMethod smSetResult = Scene.v().grabMethod("<android.app.Activity: void setResult(int,android.content.Intent)>");
        if(smSetResult != null && smSetResult.getDeclaringClass().isApplicationClass())
            smSetResult.setModifiers(smSetResult.getModifiers() & 0xffffffef);
    }

    protected void reset()
    {
        super.reset();
        component.removeField(resultIntentField);
        resultIntentField = null;
    }

    public ComponentEntryPointInfo getComponentInfo()
    {
        ActivityEntryPointInfo activityInfo = new ActivityEntryPointInfo(mainMethod);
        activityInfo.setIntentField(intentField);
        activityInfo.setResultIntentField(resultIntentField);
        return activityInfo;
    }

    private final MultiMap activityLifecycleCallbacks;
    private final Map callbackClassToField;
    private final Map fragmentToMainMethod;
    protected SootField resultIntentField;
}

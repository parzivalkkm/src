// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ServiceEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.lang.reflect.Modifier;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils;
import soot.jimple.infoflow.android.manifest.IManifestHandler;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            AbstractComponentEntryPointCreator, ServiceEntryPointInfo, ComponentEntryPointInfo

public class ServiceEntryPointCreator extends AbstractComponentEntryPointCreator
{

    public ServiceEntryPointCreator(SootClass component, SootClass applicationClass, IManifestHandler manifest)
    {
        super(component, applicationClass, manifest);
        binderField = null;
    }

    protected void generateComponentLifecycle()
    {
        searchAndBuildMethod("void onCreate()", component, thisLocal);
        searchAndBuildMethod("void onStart(android.content.Intent,int)", component, thisLocal);
        NopStmt beforeStartCommand = Jimple.v().newNopStmt();
        NopStmt afterStartCommand = Jimple.v().newNopStmt();
        body.getUnits().add(beforeStartCommand);
        createIfStmt(afterStartCommand);
        searchAndBuildMethod("int onStartCommand(android.content.Intent,int,int)", component, thisLocal);
        createIfStmt(beforeStartCommand);
        body.getUnits().add(afterStartCommand);
        NopStmt startWhileStmt = Jimple.v().newNopStmt();
        NopStmt endWhileStmt = Jimple.v().newNopStmt();
        body.getUnits().add(startWhileStmt);
        createIfStmt(endWhileStmt);
        soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType componentType = entryPointUtils.getComponentType(component);
        boolean hasAdditionalMethods = false;
        if(componentType == soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType.GCMBaseIntentService)
            hasAdditionalMethods |= createSpecialServiceMethodCalls(AndroidEntryPointConstants.getGCMIntentServiceMethods(), "com.google.android.gcm.GCMBaseIntentService");
        else
        if(componentType == soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType.GCMListenerService)
            hasAdditionalMethods |= createSpecialServiceMethodCalls(AndroidEntryPointConstants.getGCMListenerServiceMethods(), "com.google.android.gms.gcm.GcmListenerService");
        else
        if(componentType == soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType.HostApduService)
            hasAdditionalMethods |= createSpecialServiceMethodCalls(AndroidEntryPointConstants.getHostApduServiceMethods(), "android.nfc.cardemulation.HostApduService");
        addCallbackMethods();
        body.getUnits().add(endWhileStmt);
        if(hasAdditionalMethods)
            createIfStmt(startWhileStmt);
        searchAndBuildMethod("android.os.IBinder onBind(android.content.Intent)", component, thisLocal);
        NopStmt beforemethodsStmt = Jimple.v().newNopStmt();
        body.getUnits().add(beforemethodsStmt);
        NopStmt startWhile2Stmt = Jimple.v().newNopStmt();
        NopStmt endWhile2Stmt = Jimple.v().newNopStmt();
        body.getUnits().add(startWhile2Stmt);
        hasAdditionalMethods = false;
        if(componentType == soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType.GCMBaseIntentService)
        {
            Iterator iterator = AndroidEntryPointConstants.getGCMIntentServiceMethods().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String sig = (String)iterator.next();
                SootMethod sm = findMethod(component, sig);
                if(sm != null && !sm.getName().equals("com.google.android.gcm.GCMBaseIntentService") && createPlainMethodCall(thisLocal, sm))
                    hasAdditionalMethods = true;
            } while(true);
        }
        addCallbackMethods();
        body.getUnits().add(endWhile2Stmt);
        if(hasAdditionalMethods)
            createIfStmt(startWhile2Stmt);
        soot.jimple.Stmt onDestroyStmt = Jimple.v().newNopStmt();
        searchAndBuildMethod("boolean onUnbind(android.content.Intent)", component, thisLocal);
        createIfStmt(onDestroyStmt);
        searchAndBuildMethod("void onRebind(android.content.Intent)", component, thisLocal);
        createIfStmt(beforemethodsStmt);
        body.getUnits().add(onDestroyStmt);
        searchAndBuildMethod("void onDestroy()", component, thisLocal);
    }

    protected boolean createSpecialServiceMethodCalls(List methodSigs, String parentClass)
    {
        boolean hasAdditionalMethods = false;
        Iterator iterator = methodSigs.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String sig = (String)iterator.next();
            SootMethod sm = findMethod(component, sig);
            if(sm != null && !sm.getDeclaringClass().getName().equals(parentClass) && createPlainMethodCall(thisLocal, sm))
                hasAdditionalMethods = true;
        } while(true);
        return hasAdditionalMethods;
    }

    protected void createAdditionalFields()
    {
        super.createAdditionalFields();
        String fieldName = "ipcIntent";
        int fieldIdx = 0;
        for(; component.declaresFieldByName(fieldName); fieldName = (new StringBuilder()).append("ipcBinder_").append(fieldIdx++).toString());
        binderField = Scene.v().makeSootField(fieldName, RefType.v("android.os.IBinder"), 1);
        component.addField(binderField);
    }

    protected void createAdditionalMethods()
    {
        super.createAdditionalMethods();
        instrumentOnBind();
        createGetIntentMethod();
    }

    private void instrumentOnBind()
    {
        SootMethod sm = component.getMethodUnsafe("android.os.IBinder onBind(android.content.Intent)");
        Type intentType = RefType.v("android.content.Intent");
        Type binderType = RefType.v("android.os.IBinder");
        if(sm == null || !sm.hasActiveBody())
        {
            if(sm == null)
            {
                sm = Scene.v().makeSootMethod("onBind", Collections.singletonList(intentType), binderType, 1);
                component.addMethod(sm);
                sm.addTag(SimulatedCodeElementTag.TAG);
            }
            JimpleBody b = Jimple.v().newBody(sm);
            sm.setActiveBody(b);
            b.insertIdentityStmts();
            soot.Local thisLocal = b.getThisLocal();
            soot.Local binderLocal = b.getParameterLocal(0);
            b.getUnits().add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(thisLocal, binderField.makeRef()), binderLocal));
            b.getUnits().add(Jimple.v().newReturnStmt(binderLocal));
        } else
        {
            JimpleBody b = (JimpleBody)sm.getActiveBody();
            soot.jimple.Stmt firstNonIdentityStmt = b.getFirstNonIdentityStmt();
            soot.Local thisLocal = b.getThisLocal();
            soot.Local binderLocal = b.getParameterLocal(0);
            Unit assignStmt = Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(thisLocal, binderField.makeRef()), binderLocal);
            assignStmt.addTag(SimulatedCodeElementTag.TAG);
            b.getUnits().insertAfter(assignStmt, firstNonIdentityStmt);
        }
    }

    protected void reset()
    {
        super.reset();
        component.removeField(binderField);
        binderField = null;
    }

    public ComponentEntryPointInfo getComponentInfo()
    {
        ServiceEntryPointInfo serviceInfo = new ServiceEntryPointInfo(mainMethod);
        serviceInfo.setIntentField(intentField);
        serviceInfo.setBinderField(binderField);
        return serviceInfo;
    }

    protected SootField binderField;
}

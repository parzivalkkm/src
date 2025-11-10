// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAndroidEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators;

import java.util.*;
import org.slf4j.Logger;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.manifest.IManifestHandler;
import soot.jimple.infoflow.entryPointCreators.BaseEntryPointCreator;
import soot.jimple.infoflow.util.SystemClassHandler;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators:
//            AndroidEntryPointUtils, AndroidEntryPointConstants

public abstract class AbstractAndroidEntryPointCreator extends BaseEntryPointCreator
{

    public AbstractAndroidEntryPointCreator(IManifestHandler manifest)
    {
        entryPointUtils = null;
        this.manifest = manifest;
    }

    public SootMethod createDummyMain()
    {
        entryPointUtils = new AndroidEntryPointUtils();
        return super.createDummyMain();
    }

    protected Stmt searchAndBuildMethod(String subsignature, SootClass currentClass, Local classLocal)
    {
        return searchAndBuildMethod(subsignature, currentClass, classLocal, Collections.emptySet());
    }

    protected Stmt searchAndBuildMethod(String subsignature, SootClass currentClass, Local classLocal, Set parentClasses)
    {
        if(currentClass == null || classLocal == null)
            return null;
        SootMethod method = findMethod(currentClass, subsignature);
        if(method == null)
        {
            logger.warn("Could not find Android entry point method: {}", subsignature);
            return null;
        }
        if(AndroidEntryPointConstants.isLifecycleClass(method.getDeclaringClass().getName()))
            return null;
        if(SystemClassHandler.v().isClassInSystemPackage(method.getDeclaringClass().getName()))
            return null;
        if(!$assertionsDisabled && !method.isStatic() && classLocal == null)
            throw new AssertionError((new StringBuilder()).append("Class local was null for non-static method ").append(method.getSignature()).toString());
        else
            return buildMethodCall(method, classLocal, parentClasses);
    }

    protected boolean createPlainMethodCall(Local classLocal, SootMethod currentMethod)
    {
        if(AndroidEntryPointConstants.getServiceLifecycleMethods().contains(currentMethod.getSubSignature()))
        {
            return false;
        } else
        {
            NopStmt beforeStmt = Jimple.v().newNopStmt();
            NopStmt thenStmt = Jimple.v().newNopStmt();
            body.getUnits().add(beforeStmt);
            createIfStmt(thenStmt);
            buildMethodCall(currentMethod, classLocal);
            body.getUnits().add(thenStmt);
            createIfStmt(beforeStmt);
            return true;
        }
    }

    public void setEntryPointUtils(AndroidEntryPointUtils entryPointUtils)
    {
        this.entryPointUtils = entryPointUtils;
    }

    protected void createClassInstances(Collection classes)
    {
        NopStmt thenStmt;
        for(Iterator iterator = classes.iterator(); iterator.hasNext(); body.getUnits().add(thenStmt))
        {
            SootClass callbackClass = (SootClass)iterator.next();
            thenStmt = Jimple.v().newNopStmt();
            createIfStmt(thenStmt);
            Local l = (Local)localVarsForClasses.get(callbackClass);
            if(l != null)
                continue;
            l = generateClassConstructor(callbackClass);
            if(l != null)
                localVarsForClasses.put(callbackClass, l);
        }

    }

    protected AndroidEntryPointUtils entryPointUtils;
    protected IManifestHandler manifest;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/android/entryPointCreators/AbstractAndroidEntryPointCreator.desiredAssertionStatus();

}

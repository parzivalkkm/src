// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ApplicationCallbackFilter.java

package soot.jimple.infoflow.android.callbacks.filters;

import java.util.*;
import soot.*;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;

// Referenced classes of package soot.jimple.infoflow.android.callbacks.filters:
//            AbstractCallbackFilter

public class ApplicationCallbackFilter extends AbstractCallbackFilter
{

    public ApplicationCallbackFilter(Set entrypoints)
    {
        this(getApplicationClass(entrypoints));
    }

    private static String getApplicationClass(Set entrypoints)
    {
        SootClass scApplication = Scene.v().getSootClassUnsafe("android.app.Application");
        for(Iterator iterator = entrypoints.iterator(); iterator.hasNext();)
        {
            SootClass sc = (SootClass)iterator.next();
            if(sc != null && scApplication != null && Scene.v().getOrMakeFastHierarchy().canStoreType(sc.getType(), scApplication.getType()))
                return sc.getName();
        }

        return null;
    }

    public ApplicationCallbackFilter(String applicationClass)
    {
        this.applicationClass = applicationClass;
        reset();
    }

    public boolean accepts(SootClass component, SootClass callbackHandler)
    {
        if(applicationClass != null && component.getName().equals(applicationClass) && !callbackHandler.getName().equals(applicationClass))
        {
            FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
            RefType callbackType = callbackHandler.getType();
            if(!fh.canStoreType(callbackType, activityLifecycleCallbacks) && !fh.canStoreType(callbackType, provideAssistDataListener) && !fh.canStoreType(callbackType, componentCallbacks))
                return false;
        }
        return true;
    }

    public void reset()
    {
        activityLifecycleCallbacks = RefType.v("android.app.Application$ActivityLifecycleCallbacks");
        provideAssistDataListener = RefType.v("android.app.Application$OnProvideAssistDataListener");
        componentCallbacks = RefType.v("android.content.ComponentCallbacks");
        componentCallbacks2 = RefType.v("android.content.ComponentCallbacks2");
    }

    public boolean accepts(SootClass component, SootMethod callback)
    {
        if(component.getName().equals(applicationClass))
            return true;
        String subSig = callback.getSubSignature();
        FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
        RefType callbackType = callback.getDeclaringClass().getType();
        if(AndroidEntryPointConstants.getActivityLifecycleCallbackMethods().contains(subSig))
            return fh.canStoreType(callbackType, activityLifecycleCallbacks);
        if(AndroidEntryPointConstants.getComponentCallbackMethods().contains(subSig))
            return fh.canStoreType(callbackType, componentCallbacks);
        if(AndroidEntryPointConstants.getComponentCallback2Methods().contains(subSig))
            return fh.canStoreType(callbackType, componentCallbacks2);
        else
            return true;
    }

    private final String applicationClass;
    private RefType activityLifecycleCallbacks;
    private RefType provideAssistDataListener;
    private RefType componentCallbacks;
    private RefType componentCallbacks2;
}

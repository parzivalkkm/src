// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlienFragmentFilter.java

package soot.jimple.infoflow.android.callbacks.filters;

import java.util.Set;
import soot.*;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.android.callbacks.filters:
//            AbstractCallbackFilter

public class AlienFragmentFilter extends AbstractCallbackFilter
{

    public AlienFragmentFilter(MultiMap fragmentToActivity)
    {
        this.fragmentToActivity = fragmentToActivity;
    }

    public boolean accepts(SootClass component, SootClass callbackHandler)
    {
        if(fragmentClass == null)
            return true;
        return !Scene.v().getOrMakeFastHierarchy().canStoreType(callbackHandler.getType(), fragmentClass.getType()) || fragmentToActivity.get(callbackHandler).contains(component);
    }

    public boolean accepts(SootClass component, SootMethod callback)
    {
        return true;
    }

    public void reset()
    {
        fragmentClass = Scene.v().getSootClassUnsafe("android.app.Fragment");
    }

    private SootClass fragmentClass;
    private final MultiMap fragmentToActivity;
}

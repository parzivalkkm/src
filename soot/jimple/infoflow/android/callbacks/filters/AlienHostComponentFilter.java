// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlienHostComponentFilter.java

package soot.jimple.infoflow.android.callbacks.filters;

import java.util.*;
import soot.*;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;

// Referenced classes of package soot.jimple.infoflow.android.callbacks.filters:
//            AbstractCallbackFilter

public class AlienHostComponentFilter extends AbstractCallbackFilter
{

    public AlienHostComponentFilter(Set components)
    {
        this.components = components;
    }

    public boolean accepts(SootClass component, SootClass callbackHandler)
    {
        if(callbackHandler == null || component == null)
            return false;
        if(activityClass == null || fragmentClass == null)
            reset();
        if(fragmentClass != null && activityClass != null && Scene.v().getOrMakeFastHierarchy().canStoreType(callbackHandler.getType(), fragmentClass.getType()) && !Scene.v().getOrMakeFastHierarchy().canStoreType(component.getType(), activityClass.getType()))
            return false;
        SootClass curHandler = callbackHandler;
        do
        {
            if(!curHandler.isInnerClass())
                break;
            SootClass outerClass = curHandler.getOuterClass();
            if(components.contains(outerClass) && !Scene.v().getOrMakeFastHierarchy().canStoreType(component.getType(), outerClass.getType()))
                return false;
            if(curHandler == outerClass)
                break;
            curHandler = outerClass;
        } while(true);
        if(components.contains(callbackHandler) && callbackHandler != component)
            return false;
        for(Iterator iterator = callbackHandler.getMethods().iterator(); iterator.hasNext();)
        {
            SootMethod cons = (SootMethod)iterator.next();
            if(cons.isConstructor() && !cons.isPrivate())
            {
                boolean isConstructorUsable = true;
                int i = 0;
                do
                {
                    if(i >= cons.getParameterCount())
                        break;
                    soot.Type paramType = cons.getParameterType(i);
                    if(paramType != component.getType() && (paramType instanceof RefType) && components.contains(((RefType)paramType).getSootClass()))
                    {
                        isConstructorUsable = false;
                        break;
                    }
                    i++;
                } while(true);
                if(!isConstructorUsable)
                    return false;
            }
        }

        return true;
    }

    public void reset()
    {
        activityClass = Scene.v().getSootClassUnsafe("android.app.Activity");
        fragmentClass = Scene.v().getSootClassUnsafe("android.app.Fragment");
    }

    public boolean accepts(SootClass component, SootMethod callback)
    {
        return true;
    }

    private SootClass activityClass;
    private SootClass fragmentClass;
    private final Set components;
}

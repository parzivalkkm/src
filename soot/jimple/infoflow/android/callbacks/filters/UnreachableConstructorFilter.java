// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableConstructorFilter.java

package soot.jimple.infoflow.android.callbacks.filters;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.infoflow.android.callbacks.ComponentReachableMethods;

// Referenced classes of package soot.jimple.infoflow.android.callbacks.filters:
//            AbstractCallbackFilter

public class UnreachableConstructorFilter extends AbstractCallbackFilter
{

    public UnreachableConstructorFilter()
    {
    }

    public boolean accepts(SootClass component, SootClass callbackHandler)
    {
        if(reachableMethods == null)
            return true;
        if(component == callbackHandler)
            return true;
        RefType fragmentType = RefType.v("android.app.Fragment");
        boolean isFragment = Scene.v().getFastHierarchy().canStoreType(callbackHandler.getType(), fragmentType);
        if(isFragment)
            return true;
        SootClass curHandler = callbackHandler;
        do
        {
            if(!curHandler.isInnerClass())
                break;
            SootClass outerClass = curHandler.getOuterClass();
            if(component == outerClass)
                return true;
            if(curHandler == outerClass)
                break;
            curHandler = outerClass;
        } while(true);
        boolean hasConstructor = false;
        Iterator iterator = callbackHandler.getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod sm = (SootMethod)iterator.next();
            if(!sm.isConstructor() || !reachableMethods.contains(sm))
                continue;
            hasConstructor = true;
            break;
        } while(true);
        return hasConstructor;
    }

    public boolean accepts(SootClass component, SootMethod callback)
    {
        return true;
    }

    public void reset()
    {
    }
}

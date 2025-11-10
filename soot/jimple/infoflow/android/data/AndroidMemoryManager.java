// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidMemoryManager.java

package soot.jimple.infoflow.android.data;

import java.util.Set;
import soot.*;
import soot.jimple.infoflow.data.*;

public class AndroidMemoryManager extends FlowDroidMemoryManager
{

    public AndroidMemoryManager(boolean tracingEnabled, soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode erasePathData, Set components)
    {
        super(tracingEnabled, erasePathData);
        componentFilterApplied = false;
        this.components = components;
    }

    public Abstraction handleMemoryObject(Abstraction obj)
    {
        obj = super.handleMemoryObject(obj);
        if(obj != null && obj.getAccessPath().getTaintSubFields())
        {
            if(obj.getAccessPath().isLocal())
            {
                Type tp = obj.getAccessPath().getPlainValue().getType();
                Type runtimeType = obj.getAccessPath().getBaseType();
                if(isComponentType(tp) || isComponentType(runtimeType) || isFilteredSystemType(tp) || isFilteredSystemType(runtimeType))
                {
                    componentFilterApplied = true;
                    return null;
                }
            }
            if(obj.getAccessPath().isInstanceFieldRef())
            {
                Type tp = obj.getAccessPath().getLastField().getType();
                Type runtimeType = obj.getAccessPath().getLastFieldType();
                if(isComponentType(tp) || isComponentType(runtimeType) || isFilteredSystemType(tp) || isFilteredSystemType(runtimeType))
                {
                    componentFilterApplied = true;
                    return null;
                }
            }
        }
        return obj;
    }

    private boolean isFilteredSystemType(Type tp)
    {
        return false;
    }

    private boolean isComponentType(Type tp)
    {
        if(tp != null && (tp instanceof RefType))
        {
            RefType rt = (RefType)tp;
            if(components.contains(rt.getSootClass()))
                return true;
        }
        return false;
    }

    public boolean getComponentFilterApplied()
    {
        return componentFilterApplied;
    }

    public volatile Object handleMemoryObject(Object obj)
    {
        return handleMemoryObject((Abstraction)obj);
    }

    private final Set components;
    private boolean componentFilterApplied;
}

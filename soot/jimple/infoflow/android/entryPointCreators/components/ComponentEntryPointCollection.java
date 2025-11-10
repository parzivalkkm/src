// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComponentEntryPointCollection.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.util.*;
import soot.SootClass;
import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            ComponentEntryPointInfo

public class ComponentEntryPointCollection
{

    public ComponentEntryPointCollection()
    {
        componentToEntryPointInfo = new HashMap();
    }

    public void put(SootClass component, ComponentEntryPointInfo info)
    {
        componentToEntryPointInfo.put(component, info);
    }

    public void put(SootClass component, SootMethod lifecycleMethod)
    {
        componentToEntryPointInfo.put(component, new ComponentEntryPointInfo(lifecycleMethod));
    }

    public ComponentEntryPointInfo get(SootClass component)
    {
        return (ComponentEntryPointInfo)componentToEntryPointInfo.get(component);
    }

    public Collection getLifecycleMethods()
    {
        List list = new ArrayList();
        ComponentEntryPointInfo info;
        for(Iterator iterator = componentToEntryPointInfo.values().iterator(); iterator.hasNext(); list.add(info.getEntryPoint()))
            info = (ComponentEntryPointInfo)iterator.next();

        return list;
    }

    public Collection getAdditionalFields()
    {
        List list = new ArrayList();
        ComponentEntryPointInfo info;
        for(Iterator iterator = componentToEntryPointInfo.values().iterator(); iterator.hasNext(); list.addAll(info.getAdditionalFields()))
            info = (ComponentEntryPointInfo)iterator.next();

        return list;
    }

    public SootMethod getEntryPoint(SootClass component)
    {
        ComponentEntryPointInfo info = (ComponentEntryPointInfo)componentToEntryPointInfo.get(component);
        return info != null ? info.getEntryPoint() : null;
    }

    public void clear()
    {
        componentToEntryPointInfo.clear();
    }

    public boolean hasEntryPointForComponent(SootClass component)
    {
        return componentToEntryPointInfo.containsKey(component);
    }

    protected Map componentToEntryPointInfo;
}

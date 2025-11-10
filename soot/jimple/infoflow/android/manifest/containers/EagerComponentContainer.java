// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EagerComponentContainer.java

package soot.jimple.infoflow.android.manifest.containers;

import java.util.*;
import soot.jimple.infoflow.android.manifest.IAndroidComponent;
import soot.jimple.infoflow.android.manifest.IComponentContainer;

public class EagerComponentContainer
    implements IComponentContainer
{

    public EagerComponentContainer(Collection innerCollection)
    {
        this.innerCollection = new HashMap(innerCollection.size());
        IAndroidComponent e;
        for(Iterator iterator1 = innerCollection.iterator(); iterator1.hasNext(); this.innerCollection.put(e.getNameString(), e))
            e = (IAndroidComponent)iterator1.next();

    }

    public List asList()
    {
        return new ArrayList(innerCollection.values());
    }

    public Iterator iterator()
    {
        return innerCollection.values().iterator();
    }

    public IAndroidComponent getComponentByName(String name)
    {
        return (IAndroidComponent)innerCollection.get(name);
    }

    public boolean isEmpty()
    {
        return innerCollection.isEmpty();
    }

    private final Map innerCollection;
}

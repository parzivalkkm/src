// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyComponentContainer.java

package soot.jimple.infoflow.android.manifest.containers;

import java.util.*;
import soot.jimple.infoflow.android.manifest.IAndroidComponent;
import soot.jimple.infoflow.android.manifest.IComponentContainer;

public class EmptyComponentContainer
    implements IComponentContainer
{

    private EmptyComponentContainer()
    {
    }

    public static EmptyComponentContainer get()
    {
        return INSTANCE;
    }

    public List asList()
    {
        return Collections.emptyList();
    }

    public Iterator iterator()
    {
        return Collections.emptyIterator();
    }

    public IAndroidComponent getComponentByName(String name)
    {
        return null;
    }

    public boolean isEmpty()
    {
        return true;
    }

    private static final EmptyComponentContainer INSTANCE = new EmptyComponentContainer();

}

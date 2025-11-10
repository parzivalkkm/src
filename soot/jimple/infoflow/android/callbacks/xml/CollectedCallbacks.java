// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectedCallbacks.java

package soot.jimple.infoflow.android.callbacks.xml;

import java.util.Set;
import soot.util.MultiMap;

public class CollectedCallbacks
{

    public CollectedCallbacks()
    {
    }

    public CollectedCallbacks(Set entryPoints, MultiMap callbackMethods, MultiMap fragmentClasses)
    {
        this.entryPoints = entryPoints;
        this.callbackMethods = callbackMethods;
        this.fragmentClasses = fragmentClasses;
    }

    public Set getEntryPoints()
    {
        return entryPoints;
    }

    public MultiMap getCallbackMethods()
    {
        return callbackMethods;
    }

    public MultiMap getFragmentClasses()
    {
        return fragmentClasses;
    }

    protected Set entryPoints;
    protected MultiMap callbackMethods;
    protected MultiMap fragmentClasses;
}

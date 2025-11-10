// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IComponentContainer.java

package soot.jimple.infoflow.android.manifest;

import java.util.List;

// Referenced classes of package soot.jimple.infoflow.android.manifest:
//            IAndroidComponent

public interface IComponentContainer
    extends Iterable
{

    public abstract List asList();

    public abstract IAndroidComponent getComponentByName(String s);

    public boolean hasComponentByName(String name)
    {
        return name != null && getComponentByName(name) != null;
    }

    public abstract boolean isEmpty();
}

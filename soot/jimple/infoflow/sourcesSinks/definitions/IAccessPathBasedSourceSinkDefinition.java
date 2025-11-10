// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IAccessPathBasedSourceSinkDefinition.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.Collection;
import java.util.Set;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            ISourceSinkDefinition

public interface IAccessPathBasedSourceSinkDefinition
    extends ISourceSinkDefinition
{

    public abstract Set getAllAccessPaths();

    public abstract IAccessPathBasedSourceSinkDefinition filter(Collection collection);

    public abstract boolean isEmpty();

    public abstract IAccessPathBasedSourceSinkDefinition getSourceOnlyDefinition();

    public abstract IAccessPathBasedSourceSinkDefinition getSinkOnlyDefinition();

    public volatile ISourceSinkDefinition getSinkOnlyDefinition()
    {
        return getSinkOnlyDefinition();
    }

    public volatile ISourceSinkDefinition getSourceOnlyDefinition()
    {
        return getSourceOnlyDefinition();
    }
}

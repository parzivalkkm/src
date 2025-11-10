// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceInfo.java

package soot.jimple.infoflow.sourcesSinks.manager;

import java.util.Collections;
import java.util.Set;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            AbstractSourceSinkInfo

public class SourceInfo extends AbstractSourceSinkInfo
{

    public SourceInfo(ISourceSinkDefinition definition, AccessPath ap)
    {
        this(definition, Collections.singleton(ap), null);
    }

    public SourceInfo(ISourceSinkDefinition definition, AccessPath ap, Object userData)
    {
        this(definition, Collections.singleton(ap), userData);
    }

    public SourceInfo(ISourceSinkDefinition definition, Set bundle)
    {
        this(definition, bundle, null);
    }

    public SourceInfo(ISourceSinkDefinition definition, Set bundle, Object userData)
    {
        super(definition, userData);
        accessPaths = bundle;
    }

    public Set getAccessPaths()
    {
        return accessPaths;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (accessPaths != null ? accessPaths.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        SourceInfo other = (SourceInfo)obj;
        if(accessPaths == null)
        {
            if(other.accessPaths != null)
                return false;
        } else
        if(!accessPaths.equals(other.accessPaths))
            return false;
        return true;
    }

    public volatile ISourceSinkDefinition getDefinition()
    {
        return super.getDefinition();
    }

    public volatile Object getUserData()
    {
        return super.getUserData();
    }

    protected final Set accessPaths;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSourceSinkInfo.java

package soot.jimple.infoflow.sourcesSinks.manager;

import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            SourceInfo

abstract class AbstractSourceSinkInfo
{

    public AbstractSourceSinkInfo(ISourceSinkDefinition definition)
    {
        this(definition, null);
    }

    public AbstractSourceSinkInfo(ISourceSinkDefinition definition, Object userData)
    {
        this.definition = definition;
        this.userData = userData;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (definition != null ? definition.hashCode() : 0);
        result = 31 * result + (userData != null ? userData.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        SourceInfo other = (SourceInfo)obj;
        if(definition == null)
        {
            if(other.definition != null)
                return false;
        } else
        if(!definition.equals(other.definition))
            return false;
        if(userData == null)
        {
            if(other.userData != null)
                return false;
        } else
        if(!userData.equals(other.userData))
            return false;
        return true;
    }

    public Object getUserData()
    {
        return userData;
    }

    public ISourceSinkDefinition getDefinition()
    {
        return definition;
    }

    protected final ISourceSinkDefinition definition;
    protected final Object userData;
}

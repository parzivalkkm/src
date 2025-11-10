// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractResultSourceSinkInfo.java

package soot.jimple.infoflow.results;

import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

public abstract class AbstractResultSourceSinkInfo
{

    public AbstractResultSourceSinkInfo()
    {
        stmt = null;
        definition = null;
        accessPath = null;
        userData = null;
    }

    public AbstractResultSourceSinkInfo(ISourceSinkDefinition definition, AccessPath accessPath, Stmt stmt)
    {
        this(definition, accessPath, stmt, null);
    }

    public AbstractResultSourceSinkInfo(ISourceSinkDefinition definition, AccessPath accessPath, Stmt stmt, Object userData)
    {
        if(!$assertionsDisabled && accessPath == null)
        {
            throw new AssertionError();
        } else
        {
            this.definition = definition;
            this.accessPath = accessPath;
            this.stmt = stmt;
            this.userData = userData;
            return;
        }
    }

    public ISourceSinkDefinition getDefinition()
    {
        return definition;
    }

    public AccessPath getAccessPath()
    {
        return accessPath;
    }

    public Stmt getStmt()
    {
        return stmt;
    }

    public Object getUserData()
    {
        return userData;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = InfoflowConfiguration.getOneResultPerAccessPath() ? 31 * accessPath.hashCode() : 0;
        result = 31 * result + (definition != null ? definition.hashCode() : 0);
        result = 31 * result + (stmt != null ? stmt.hashCode() : 0);
        result = 31 * result + (userData != null ? userData.hashCode() : 0);
        return result;
    }

    public boolean equals(Object o)
    {
        if(super.equals(o))
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        AbstractResultSourceSinkInfo si = (AbstractResultSourceSinkInfo)o;
        if(InfoflowConfiguration.getOneResultPerAccessPath() && !accessPath.equals(si.accessPath))
            return false;
        if(definition == null)
        {
            if(si.definition != null)
                return false;
        } else
        if(!definition.equals(si.definition))
            return false;
        if(stmt == null)
        {
            if(si.stmt != null)
                return false;
        } else
        if(!stmt.equals(si.stmt))
            return false;
        if(userData == null)
        {
            if(si.userData != null)
                return false;
        } else
        if(!userData.equals(si.userData))
            return false;
        return true;
    }

    protected final ISourceSinkDefinition definition;
    protected final AccessPath accessPath;
    protected final Stmt stmt;
    protected final Object userData;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/results/AbstractResultSourceSinkInfo.desiredAssertionStatus();

}

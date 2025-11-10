// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceContext.java

package soot.jimple.infoflow.data;

import soot.jimple.Stmt;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.data:
//            AccessPath

public class SourceContext
    implements Cloneable
{

    public SourceContext(ISourceSinkDefinition definition, AccessPath accessPath, Stmt stmt)
    {
        this(definition, accessPath, stmt, null);
    }

    public SourceContext(ISourceSinkDefinition definition, AccessPath accessPath, Stmt stmt, Object userData)
    {
        hashCode = 0;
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
        if(hashCode != 0)
        {
            return hashCode;
        } else
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (definition != null ? definition.hashCode() : 0);
            result = 31 * result + (stmt != null ? stmt.hashCode() : 0);
            result = 31 * result + (accessPath != null ? accessPath.hashCode() : 0);
            result = 31 * result + (userData != null ? userData.hashCode() : 0);
            hashCode = result;
            return hashCode;
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        SourceContext other = (SourceContext)obj;
        if(hashCode != 0 && other.hashCode != 0 && hashCode != other.hashCode)
            return false;
        if(definition == null)
        {
            if(other.definition != null)
                return false;
        } else
        if(!definition.equals(other.definition))
            return false;
        if(stmt == null)
        {
            if(other.stmt != null)
                return false;
        } else
        if(!stmt.equals(other.stmt))
            return false;
        if(accessPath == null)
        {
            if(other.accessPath != null)
                return false;
        } else
        if(!accessPath.equals(other.accessPath))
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

    public SourceContext clone()
    {
        SourceContext sc = new SourceContext(definition, accessPath, stmt, userData);
        if(!$assertionsDisabled && !sc.equals(this))
            throw new AssertionError();
        else
            return sc;
    }

    public String toString()
    {
        return (new StringBuilder()).append(accessPath.toString()).append(stmt != null ? (new StringBuilder()).append(" in ").append(stmt.toString()).toString() : "").toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected final ISourceSinkDefinition definition;
    protected final AccessPath accessPath;
    protected final Stmt stmt;
    protected final Object userData;
    private int hashCode;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/SourceContext.desiredAssertionStatus();

}

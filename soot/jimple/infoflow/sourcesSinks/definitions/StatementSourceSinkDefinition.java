// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatementSourceSinkDefinition.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.*;
import soot.Local;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            AbstractSourceSinkDefinition, AccessPathTuple, IAccessPathBasedSourceSinkDefinition, SourceSinkType, 
//            ISourceSinkDefinition

public class StatementSourceSinkDefinition extends AbstractSourceSinkDefinition
    implements IAccessPathBasedSourceSinkDefinition
{

    public StatementSourceSinkDefinition(Stmt stmt, Local local, Set accessPaths)
    {
        this.stmt = stmt;
        this.local = local;
        this.accessPaths = accessPaths;
    }

    public StatementSourceSinkDefinition getSourceOnlyDefinition()
    {
        Set newSet = null;
        if(accessPaths != null)
        {
            newSet = new HashSet(accessPaths.size());
            Iterator iterator = accessPaths.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                SourceSinkType ssType = apt.getSourceSinkType();
                if(ssType == SourceSinkType.Source)
                    newSet.add(apt);
                else
                if(ssType == SourceSinkType.Both)
                    newSet.add(new AccessPathTuple(apt.getBaseType(), apt.getFields(), apt.getFieldTypes(), SourceSinkType.Source));
            } while(true);
        }
        return buildNewDefinition(stmt, local, newSet);
    }

    public StatementSourceSinkDefinition getSinkOnlyDefinition()
    {
        Set newSet = null;
        if(accessPaths != null)
        {
            newSet = new HashSet(accessPaths.size());
            Iterator iterator = accessPaths.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                SourceSinkType ssType = apt.getSourceSinkType();
                if(ssType == SourceSinkType.Sink)
                    newSet.add(apt);
                else
                if(ssType == SourceSinkType.Both)
                    newSet.add(new AccessPathTuple(apt.getBaseType(), apt.getFields(), apt.getFieldTypes(), SourceSinkType.Sink));
            } while(true);
        }
        return buildNewDefinition(stmt, local, newSet);
    }

    public Stmt getStmt()
    {
        return stmt;
    }

    public Local getLocal()
    {
        return local;
    }

    public Set getAccessPaths()
    {
        return accessPaths;
    }

    public void merge(ISourceSinkDefinition other)
    {
        if(other instanceof StatementSourceSinkDefinition)
        {
            StatementSourceSinkDefinition otherStmt = (StatementSourceSinkDefinition)other;
            if(otherStmt.accessPaths != null && !otherStmt.accessPaths.isEmpty())
            {
                if(accessPaths == null)
                    accessPaths = new HashSet();
                AccessPathTuple apt;
                for(Iterator iterator = otherStmt.accessPaths.iterator(); iterator.hasNext(); accessPaths.add(apt))
                    apt = (AccessPathTuple)iterator.next();

            }
        }
    }

    public boolean isEmpty()
    {
        return false;
    }

    public String toString()
    {
        return String.format("Local %s at %s", new Object[] {
            local, stmt
        });
    }

    public Set getAllAccessPaths()
    {
        return accessPaths;
    }

    public IAccessPathBasedSourceSinkDefinition filter(Collection toFilter)
    {
        Set filteredAPs = null;
        if(accessPaths != null && !accessPaths.isEmpty())
        {
            filteredAPs = new HashSet(accessPaths.size());
            Iterator iterator = accessPaths.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple ap = (AccessPathTuple)iterator.next();
                if(toFilter.contains(ap))
                    filteredAPs.add(ap);
            } while(true);
        }
        StatementSourceSinkDefinition def = buildNewDefinition(stmt, local, filteredAPs);
        def.setCategory(category);
        return def;
    }

    protected StatementSourceSinkDefinition buildNewDefinition(Stmt stmt, Local local, Set accessPaths)
    {
        StatementSourceSinkDefinition sssd = new StatementSourceSinkDefinition(stmt, local, accessPaths);
        sssd.category = category;
        return sssd;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (accessPaths != null ? accessPaths.hashCode() : 0);
        result = 31 * result + (local != null ? local.hashCode() : 0);
        result = 31 * result + (stmt != null ? stmt.hashCode() : 0);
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
        StatementSourceSinkDefinition other = (StatementSourceSinkDefinition)obj;
        if(accessPaths == null)
        {
            if(other.accessPaths != null)
                return false;
        } else
        if(!accessPaths.equals(other.accessPaths))
            return false;
        if(local == null)
        {
            if(other.local != null)
                return false;
        } else
        if(!local.equals(other.local))
            return false;
        if(stmt == null)
        {
            if(other.stmt != null)
                return false;
        } else
        if(!stmt.equals(other.stmt))
            return false;
        return true;
    }

    public volatile ISourceSinkDefinition getSinkOnlyDefinition()
    {
        return getSinkOnlyDefinition();
    }

    public volatile ISourceSinkDefinition getSourceOnlyDefinition()
    {
        return getSourceOnlyDefinition();
    }

    public volatile IAccessPathBasedSourceSinkDefinition getSinkOnlyDefinition()
    {
        return getSinkOnlyDefinition();
    }

    public volatile IAccessPathBasedSourceSinkDefinition getSourceOnlyDefinition()
    {
        return getSourceOnlyDefinition();
    }

    private final Stmt stmt;
    private final Local local;
    private Set accessPaths;
}

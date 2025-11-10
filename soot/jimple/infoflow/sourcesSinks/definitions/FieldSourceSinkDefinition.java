// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldSourceSinkDefinition.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            AbstractSourceSinkDefinition, AccessPathTuple, IAccessPathBasedSourceSinkDefinition, SourceSinkType, 
//            ISourceSinkDefinition

public class FieldSourceSinkDefinition extends AbstractSourceSinkDefinition
    implements IAccessPathBasedSourceSinkDefinition
{

    public FieldSourceSinkDefinition(String fieldSignature)
    {
        this(fieldSignature, null);
    }

    public FieldSourceSinkDefinition(String fieldSignature, Set accessPaths)
    {
        this.fieldSignature = fieldSignature;
        this.accessPaths = accessPaths;
    }

    public String getFieldSignature()
    {
        return fieldSignature;
    }

    public Set getAccessPaths()
    {
        return accessPaths;
    }

    public FieldSourceSinkDefinition getSourceOnlyDefinition()
    {
        Set sources = null;
        if(accessPaths != null)
        {
            sources = new HashSet(accessPaths.size());
            Iterator iterator = accessPaths.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                if(apt.getSourceSinkType().isSource())
                    sources.add(apt);
            } while(true);
        }
        return buildNewDefinition(sources);
    }

    public FieldSourceSinkDefinition getSinkOnlyDefinition()
    {
        Set sinks = null;
        if(accessPaths != null)
        {
            sinks = new HashSet(accessPaths.size());
            Iterator iterator = accessPaths.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                if(apt.getSourceSinkType().isSink())
                    sinks.add(apt);
            } while(true);
        }
        return buildNewDefinition(sinks);
    }

    protected FieldSourceSinkDefinition buildNewDefinition(Set accessPaths)
    {
        return buildNewDefinition(fieldSignature, accessPaths);
    }

    protected FieldSourceSinkDefinition buildNewDefinition(String fieldSignature, Set accessPaths)
    {
        FieldSourceSinkDefinition fssd = new FieldSourceSinkDefinition(fieldSignature, accessPaths);
        fssd.setCategory(category);
        return fssd;
    }

    public void merge(ISourceSinkDefinition other)
    {
        if(other instanceof FieldSourceSinkDefinition)
        {
            FieldSourceSinkDefinition otherField = (FieldSourceSinkDefinition)other;
            if(otherField.accessPaths != null && !otherField.accessPaths.isEmpty())
            {
                if(accessPaths == null)
                    accessPaths = new HashSet();
                AccessPathTuple apt;
                for(Iterator iterator = otherField.accessPaths.iterator(); iterator.hasNext(); accessPaths.add(apt))
                    apt = (AccessPathTuple)iterator.next();

            }
        }
    }

    public boolean isEmpty()
    {
        return accessPaths == null || accessPaths.isEmpty();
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
        FieldSourceSinkDefinition def = buildNewDefinition(fieldSignature, filteredAPs);
        def.category = category;
        return def;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (accessPaths != null ? accessPaths.hashCode() : 0);
        result = 31 * result + (fieldSignature != null ? fieldSignature.hashCode() : 0);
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
        FieldSourceSinkDefinition other = (FieldSourceSinkDefinition)obj;
        if(accessPaths == null)
        {
            if(other.accessPaths != null)
                return false;
        } else
        if(!accessPaths.equals(other.accessPaths))
            return false;
        if(fieldSignature == null)
        {
            if(other.fieldSignature != null)
                return false;
        } else
        if(!fieldSignature.equals(other.fieldSignature))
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

    protected final String fieldSignature;
    protected Set accessPaths;
}

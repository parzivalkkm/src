// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryMetaData.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            ClassSummaries, ClassMethodSummaries

public class SummaryMetaData
{

    public SummaryMetaData()
    {
        exclusiveClasses = new HashSet();
        exclusivePackages = new HashSet();
        classToSuperclass = new HashMap();
    }

    public SummaryMetaData(SummaryMetaData metaData)
    {
        exclusiveClasses = new HashSet();
        exclusivePackages = new HashSet();
        classToSuperclass = new HashMap();
        if(metaData != null)
        {
            exclusiveClasses.addAll(metaData.exclusiveClasses);
            exclusivePackages.addAll(metaData.exclusivePackages);
        }
    }

    public Set getExclusiveClasses()
    {
        return exclusiveClasses;
    }

    public Set getExclusivePackages()
    {
        return exclusivePackages;
    }

    public void merge(SummaryMetaData original)
    {
        if(original != null)
        {
            exclusiveClasses.addAll(original.exclusiveClasses);
            exclusivePackages.addAll(original.exclusivePackages);
        }
    }

    public boolean isClassExclusive(String className)
    {
        if(exclusiveClasses.contains(className))
            return true;
        int idx;
        for(String tempName = className; !tempName.isEmpty() && (idx = tempName.lastIndexOf(".")) >= 0;)
        {
            tempName = tempName.substring(0, idx);
            if(exclusivePackages.contains(tempName))
                return true;
        }

        return false;
    }

    public void setSuperclass(String name, String superclass)
    {
        classToSuperclass.put(name, superclass);
    }

    public String getSuperclass(String name)
    {
        return (String)classToSuperclass.get(name);
    }

    public void mergeHierarchyData(ClassSummaries summaries)
    {
        Iterator iterator = classToSuperclass.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String className = (String)iterator.next();
            ClassMethodSummaries clazzSummaries = summaries.getOrCreateClassSummaries(className);
            if(!clazzSummaries.hasSuperclass())
                clazzSummaries.setSuperClass((String)classToSuperclass.get(className));
        } while(true);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (exclusiveClasses != null ? exclusiveClasses.hashCode() : 0);
        result = 31 * result + (exclusivePackages != null ? exclusivePackages.hashCode() : 0);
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
        SummaryMetaData other = (SummaryMetaData)obj;
        if(exclusiveClasses == null)
        {
            if(other.exclusiveClasses != null)
                return false;
        } else
        if(!exclusiveClasses.equals(other.exclusiveClasses))
            return false;
        if(exclusivePackages == null)
        {
            if(other.exclusivePackages != null)
                return false;
        } else
        if(!exclusivePackages.equals(other.exclusivePackages))
            return false;
        return true;
    }

    private final Set exclusiveClasses;
    private final Set exclusivePackages;
    private final Map classToSuperclass;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MergingSummaryProvider.java

package soot.jimple.infoflow.methodSummary.data.provider;

import java.util.*;
import soot.jimple.infoflow.methodSummary.data.summary.ClassMethodSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.provider:
//            IMethodSummaryProvider

public class MergingSummaryProvider
    implements IMethodSummaryProvider
{

    protected MergingSummaryProvider()
    {
        innerProviders = new HashSet();
    }

    public MergingSummaryProvider(Collection innerProviders)
    {
        this.innerProviders = innerProviders;
    }

    public Set getSupportedClasses()
    {
        Set supportedClasses = new HashSet();
        Iterator iterator = innerProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            Set curClasses = provider.getSupportedClasses();
            if(curClasses != null && !curClasses.isEmpty())
                supportedClasses.addAll(curClasses);
        } while(true);
        return supportedClasses;
    }

    public boolean supportsClass(String clazz)
    {
        for(Iterator iterator = innerProviders.iterator(); iterator.hasNext();)
        {
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            if(provider.supportsClass(clazz))
                return true;
        }

        return false;
    }

    public ClassMethodSummaries getMethodFlows(String className, String methodSignature)
    {
        ClassMethodSummaries summaries = null;
        Iterator iterator = innerProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            ClassMethodSummaries providerSummaries = provider.getMethodFlows(className, methodSignature);
            if(providerSummaries != null)
            {
                if(summaries == null)
                    summaries = new ClassMethodSummaries(className);
                summaries.merge(providerSummaries);
            }
        } while(true);
        return summaries;
    }

    public ClassSummaries getMethodFlows(Set classes, String methodSignature)
    {
        ClassSummaries summaries = null;
        Iterator iterator = innerProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            ClassSummaries providerSummaries = provider.getMethodFlows(classes, methodSignature);
            if(providerSummaries != null)
            {
                if(summaries == null)
                    summaries = createClassSummaries();
                summaries.merge(providerSummaries);
            }
        } while(true);
        return summaries;
    }

    public ClassMethodSummaries getClassFlows(String clazz)
    {
        ClassMethodSummaries summaries = null;
        Iterator iterator = innerProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            ClassMethodSummaries providerSummaries = provider.getClassFlows(clazz);
            if(providerSummaries != null)
            {
                if(summaries == null)
                    summaries = new ClassMethodSummaries(clazz);
                summaries.merge(providerSummaries);
            }
        } while(true);
        return summaries;
    }

    public boolean mayHaveSummaryForMethod(String subsig)
    {
        for(Iterator iterator = innerProviders.iterator(); iterator.hasNext();)
        {
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            if(provider.mayHaveSummaryForMethod(subsig))
                return true;
        }

        return false;
    }

    public Collection getInnerProviders()
    {
        return innerProviders;
    }

    public ClassSummaries getSummaries()
    {
        ClassSummaries summaries = null;
        Iterator iterator = innerProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            ClassSummaries providerSummaries = provider.getSummaries();
            if(providerSummaries != null)
            {
                if(summaries == null)
                    summaries = createClassSummaries();
                summaries.merge(providerSummaries);
            }
        } while(true);
        return summaries;
    }

    protected ClassSummaries createClassSummaries()
    {
        return new ClassSummaries();
    }

    public boolean isMethodExcluded(String className, String subSignature)
    {
        for(Iterator iterator = innerProviders.iterator(); iterator.hasNext();)
        {
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            if(provider.isMethodExcluded(className, subSignature))
                return true;
        }

        return false;
    }

    public Set getAllClassesWithSummaries()
    {
        Set classes = new HashSet();
        Iterator iterator = innerProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IMethodSummaryProvider provider = (IMethodSummaryProvider)iterator.next();
            Set curClasses = provider.getAllClassesWithSummaries();
            if(curClasses != null && !curClasses.isEmpty())
                classes.addAll(curClasses);
        } while(true);
        return classes;
    }

    protected final Collection innerProviders;
}

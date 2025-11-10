// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterFactories.java

package org.junit.runner;

import java.lang.reflect.Constructor;
import org.junit.internal.Classes;
import org.junit.runner.manipulation.Filter;

// Referenced classes of package org.junit.runner:
//            FilterFactoryParams, FilterFactory, Request, Runner

class FilterFactories
{

    FilterFactories()
    {
    }

    public static Filter createFilterFromFilterSpec(Request request, String filterSpec)
        throws FilterFactory.FilterNotCreatedException
    {
        Description topLevelDescription = request.getRunner().getDescription();
        String tuple[];
        if(filterSpec.contains("="))
            tuple = filterSpec.split("=", 2);
        else
            tuple = (new String[] {
                filterSpec, ""
            });
        return createFilter(tuple[0], new FilterFactoryParams(topLevelDescription, tuple[1]));
    }

    public static Filter createFilter(String filterFactoryFqcn, FilterFactoryParams params)
        throws FilterFactory.FilterNotCreatedException
    {
        FilterFactory filterFactory = createFilterFactory(filterFactoryFqcn);
        return filterFactory.createFilter(params);
    }

    public static Filter createFilter(Class filterFactoryClass, FilterFactoryParams params)
        throws FilterFactory.FilterNotCreatedException
    {
        FilterFactory filterFactory = createFilterFactory(filterFactoryClass);
        return filterFactory.createFilter(params);
    }

    static FilterFactory createFilterFactory(String filterFactoryFqcn)
        throws FilterFactory.FilterNotCreatedException
    {
        Class filterFactoryClass;
        try
        {
            filterFactoryClass = Classes.getClass(filterFactoryFqcn).asSubclass(org/junit/runner/FilterFactory);
        }
        catch(Exception e)
        {
            throw new FilterFactory.FilterNotCreatedException(e);
        }
        return createFilterFactory(filterFactoryClass);
    }

    static FilterFactory createFilterFactory(Class filterFactoryClass)
        throws FilterFactory.FilterNotCreatedException
    {
        try
        {
            return (FilterFactory)filterFactoryClass.getConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch(Exception e)
        {
            throw new FilterFactory.FilterNotCreatedException(e);
        }
    }
}

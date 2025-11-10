// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryFilterFactory.java

package org.junit.experimental.categories;

import java.util.ArrayList;
import java.util.List;
import org.junit.internal.Classes;
import org.junit.runner.FilterFactory;
import org.junit.runner.FilterFactoryParams;
import org.junit.runner.manipulation.Filter;

abstract class CategoryFilterFactory
    implements FilterFactory
{

    CategoryFilterFactory()
    {
    }

    public Filter createFilter(FilterFactoryParams params)
        throws org.junit.runner.FilterFactory.FilterNotCreatedException
    {
        try
        {
            return createFilter(parseCategories(params.getArgs()));
        }
        catch(ClassNotFoundException e)
        {
            throw new org.junit.runner.FilterFactory.FilterNotCreatedException(e);
        }
    }

    protected abstract Filter createFilter(List list);

    private List parseCategories(String categories)
        throws ClassNotFoundException
    {
        List categoryClasses = new ArrayList();
        String arr$[] = categories.split(",");
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String category = arr$[i$];
            Class categoryClass = Classes.getClass(category);
            categoryClasses.add(categoryClass);
        }

        return categoryClasses;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExcludeCategories.java

package org.junit.experimental.categories;

import java.util.*;
import org.junit.runner.manipulation.Filter;

// Referenced classes of package org.junit.experimental.categories:
//            CategoryFilterFactory, Categories

public final class ExcludeCategories extends CategoryFilterFactory
{
    private static class ExcludesAny extends Categories.CategoryFilter
    {

        public String describe()
        {
            return (new StringBuilder()).append("excludes ").append(super.describe()).toString();
        }

        public ExcludesAny(List categories)
        {
            this(((Set) (new HashSet(categories))));
        }

        public ExcludesAny(Set categories)
        {
            super(true, null, true, categories);
        }
    }


    public ExcludeCategories()
    {
    }

    protected Filter createFilter(List categories)
    {
        return new ExcludesAny(categories);
    }
}

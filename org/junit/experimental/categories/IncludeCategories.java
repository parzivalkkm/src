// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncludeCategories.java

package org.junit.experimental.categories;

import java.util.*;
import org.junit.runner.manipulation.Filter;

// Referenced classes of package org.junit.experimental.categories:
//            CategoryFilterFactory, Categories

public final class IncludeCategories extends CategoryFilterFactory
{
    private static class IncludesAny extends Categories.CategoryFilter
    {

        public String describe()
        {
            return (new StringBuilder()).append("includes ").append(super.describe()).toString();
        }

        public IncludesAny(List categories)
        {
            this(((Set) (new HashSet(categories))));
        }

        public IncludesAny(Set categories)
        {
            super(true, categories, true, null);
        }
    }


    public IncludeCategories()
    {
    }

    protected Filter createFilter(List categories)
    {
        return new IncludesAny(categories);
    }
}

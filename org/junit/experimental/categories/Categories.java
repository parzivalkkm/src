// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Categories.java

package org.junit.experimental.categories;

import java.lang.annotation.Annotation;
import java.util.*;
import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runners.Suite;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.RunnerBuilder;

// Referenced classes of package org.junit.experimental.categories:
//            Category

public class Categories extends Suite
{
    public static class CategoryFilter extends Filter
    {

        public static transient CategoryFilter include(boolean matchAny, Class categories[])
        {
            if(hasNull(categories))
                throw new NullPointerException("has null category");
            else
                return categoryFilter(matchAny, Categories.createSet(categories), true, null);
        }

        public static CategoryFilter include(Class category)
        {
            return include(true, new Class[] {
                category
            });
        }

        public static transient CategoryFilter include(Class categories[])
        {
            return include(true, categories);
        }

        public static transient CategoryFilter exclude(boolean matchAny, Class categories[])
        {
            if(hasNull(categories))
                throw new NullPointerException("has null category");
            else
                return categoryFilter(true, null, matchAny, Categories.createSet(categories));
        }

        public static CategoryFilter exclude(Class category)
        {
            return exclude(true, new Class[] {
                category
            });
        }

        public static transient CategoryFilter exclude(Class categories[])
        {
            return exclude(true, categories);
        }

        public static CategoryFilter categoryFilter(boolean matchAnyInclusions, Set inclusions, boolean matchAnyExclusions, Set exclusions)
        {
            return new CategoryFilter(matchAnyInclusions, inclusions, matchAnyExclusions, exclusions);
        }

        public String describe()
        {
            return toString();
        }

        public String toString()
        {
            StringBuilder description = (new StringBuilder("categories ")).append(included.isEmpty() ? "[all]" : ((Object) (included)));
            if(!excluded.isEmpty())
                description.append(" - ").append(excluded);
            return description.toString();
        }

        public boolean shouldRun(Description description)
        {
            if(hasCorrectCategoryAnnotation(description))
                return true;
            for(Iterator i$ = description.getChildren().iterator(); i$.hasNext();)
            {
                Description each = (Description)i$.next();
                if(shouldRun(each))
                    return true;
            }

            return false;
        }

        private boolean hasCorrectCategoryAnnotation(Description description)
        {
            Set childCategories = categories(description);
            if(childCategories.isEmpty())
                return included.isEmpty();
            if(!excluded.isEmpty())
                if(excludedAny)
                {
                    if(matchesAnyParentCategories(childCategories, excluded))
                        return false;
                } else
                if(matchesAllParentCategories(childCategories, excluded))
                    return false;
            if(included.isEmpty())
                return true;
            if(includedAny)
                return matchesAnyParentCategories(childCategories, included);
            else
                return matchesAllParentCategories(childCategories, included);
        }

        private boolean matchesAnyParentCategories(Set childCategories, Set parentCategories)
        {
            for(Iterator i$ = parentCategories.iterator(); i$.hasNext();)
            {
                Class parentCategory = (Class)i$.next();
                if(Categories.hasAssignableTo(childCategories, parentCategory))
                    return true;
            }

            return false;
        }

        private boolean matchesAllParentCategories(Set childCategories, Set parentCategories)
        {
            for(Iterator i$ = parentCategories.iterator(); i$.hasNext();)
            {
                Class parentCategory = (Class)i$.next();
                if(!Categories.hasAssignableTo(childCategories, parentCategory))
                    return false;
            }

            return true;
        }

        private static Set categories(Description description)
        {
            Set categories = new HashSet();
            Collections.addAll(categories, directCategories(description));
            Collections.addAll(categories, directCategories(parentDescription(description)));
            return categories;
        }

        private static Description parentDescription(Description description)
        {
            Class testClass = description.getTestClass();
            return testClass != null ? Description.createSuiteDescription(testClass) : null;
        }

        private static Class[] directCategories(Description description)
        {
            if(description == null)
            {
                return new Class[0];
            } else
            {
                Category annotation = (Category)description.getAnnotation(org/junit/experimental/categories/Category);
                return annotation != null ? annotation.value() : new Class[0];
            }
        }

        private static Set copyAndRefine(Set classes)
        {
            HashSet c = new HashSet();
            if(classes != null)
                c.addAll(classes);
            c.remove(null);
            return c;
        }

        private static transient boolean hasNull(Class classes[])
        {
            if(classes == null)
                return false;
            Class arr$[] = classes;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Class clazz = arr$[i$];
                if(clazz == null)
                    return true;
            }

            return false;
        }

        private final Set included;
        private final Set excluded;
        private final boolean includedAny;
        private final boolean excludedAny;

        protected CategoryFilter(boolean matchAnyIncludes, Set includes, boolean matchAnyExcludes, Set excludes)
        {
            includedAny = matchAnyIncludes;
            excludedAny = matchAnyExcludes;
            included = copyAndRefine(includes);
            excluded = copyAndRefine(excludes);
        }
    }

    public static interface ExcludeCategory
        extends Annotation
    {

        public abstract Class[] value();

        public abstract boolean matchAny();
    }

    public static interface IncludeCategory
        extends Annotation
    {

        public abstract Class[] value();

        public abstract boolean matchAny();
    }


    public Categories(Class klass, RunnerBuilder builder)
        throws InitializationError
    {
        super(klass, builder);
        try
        {
            Set included = getIncludedCategory(klass);
            Set excluded = getExcludedCategory(klass);
            boolean isAnyIncluded = isAnyIncluded(klass);
            boolean isAnyExcluded = isAnyExcluded(klass);
            filter(CategoryFilter.categoryFilter(isAnyIncluded, included, isAnyExcluded, excluded));
        }
        catch(NoTestsRemainException e)
        {
            throw new InitializationError(e);
        }
        assertNoCategorizedDescendentsOfUncategorizeableParents(getDescription());
    }

    private static Set getIncludedCategory(Class klass)
    {
        IncludeCategory annotation = (IncludeCategory)klass.getAnnotation(org/junit/experimental/categories/Categories$IncludeCategory);
        return createSet(annotation != null ? annotation.value() : null);
    }

    private static boolean isAnyIncluded(Class klass)
    {
        IncludeCategory annotation = (IncludeCategory)klass.getAnnotation(org/junit/experimental/categories/Categories$IncludeCategory);
        return annotation == null || annotation.matchAny();
    }

    private static Set getExcludedCategory(Class klass)
    {
        ExcludeCategory annotation = (ExcludeCategory)klass.getAnnotation(org/junit/experimental/categories/Categories$ExcludeCategory);
        return createSet(annotation != null ? annotation.value() : null);
    }

    private static boolean isAnyExcluded(Class klass)
    {
        ExcludeCategory annotation = (ExcludeCategory)klass.getAnnotation(org/junit/experimental/categories/Categories$ExcludeCategory);
        return annotation == null || annotation.matchAny();
    }

    private static void assertNoCategorizedDescendentsOfUncategorizeableParents(Description description)
        throws InitializationError
    {
        if(!canHaveCategorizedChildren(description))
            assertNoDescendantsHaveCategoryAnnotations(description);
        Description each;
        for(Iterator i$ = description.getChildren().iterator(); i$.hasNext(); assertNoCategorizedDescendentsOfUncategorizeableParents(each))
            each = (Description)i$.next();

    }

    private static void assertNoDescendantsHaveCategoryAnnotations(Description description)
        throws InitializationError
    {
        Description each;
        for(Iterator i$ = description.getChildren().iterator(); i$.hasNext(); assertNoDescendantsHaveCategoryAnnotations(each))
        {
            each = (Description)i$.next();
            if(each.getAnnotation(org/junit/experimental/categories/Category) != null)
                throw new InitializationError("Category annotations on Parameterized classes are not supported on individual methods.");
        }

    }

    private static boolean canHaveCategorizedChildren(Description description)
    {
        for(Iterator i$ = description.getChildren().iterator(); i$.hasNext();)
        {
            Description each = (Description)i$.next();
            if(each.getTestClass() == null)
                return false;
        }

        return true;
    }

    private static boolean hasAssignableTo(Set assigns, Class to)
    {
        for(Iterator i$ = assigns.iterator(); i$.hasNext();)
        {
            Class from = (Class)i$.next();
            if(to.isAssignableFrom(from))
                return true;
        }

        return false;
    }

    private static transient Set createSet(Class t[])
    {
        Set set = new HashSet();
        if(t != null)
            Collections.addAll(set, t);
        return set;
    }


}

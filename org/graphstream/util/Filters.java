// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Filters.java

package org.graphstream.util;

import java.util.Collection;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.util:
//            Filter

public class Filters
{
    static class NotFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            return !f.isAvailable(e);
        }

        Filter f;

        NotFilter(Filter f)
        {
            this.f = f;
        }
    }

    static class XorFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            return f1.isAvailable(e) ^ f2.isAvailable(e);
        }

        Filter f1;
        Filter f2;

        XorFilter(Filter f1, Filter f2)
        {
            this.f1 = f1;
            this.f2 = f2;
        }
    }

    static class OrFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            return f1.isAvailable(e) || f2.isAvailable(e);
        }

        Filter f1;
        Filter f2;

        OrFilter(Filter f1, Filter f2)
        {
            this.f1 = f1;
            this.f2 = f2;
        }
    }

    static class AndFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            return f1.isAvailable(e) && f2.isAvailable(e);
        }

        Filter f1;
        Filter f2;

        AndFilter(Filter f1, Filter f2)
        {
            this.f1 = f1;
            this.f2 = f2;
        }
    }

    static class ExtremitiesFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            if(e instanceof Node)
                return true;
            else
                return f.isAvailable(((Edge)e).getNode0()) && f.isAvailable(((Edge)e).getNode1());
        }

        Filter f;

        ExtremitiesFilter(Filter f)
        {
            this.f = f;
        }
    }

    static class SeparateNodeEdgeFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            if(e instanceof Edge)
                return edgeFilter.isAvailable(e);
            else
                return nodeFilter.isAvailable(e);
        }

        Filter nodeFilter;
        Filter edgeFilter;

        SeparateNodeEdgeFilter(Filter nodeFilter, Filter edgeFilter)
        {
            this.nodeFilter = nodeFilter;
            this.edgeFilter = edgeFilter;
        }
    }

    static class ByIdFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            if(e instanceof Edge)
                return e.getId().matches(edgePattern);
            else
                return e.getId().matches(nodePattern);
        }

        String nodePattern;
        String edgePattern;

        ByIdFilter(String pattern)
        {
            this(pattern, pattern);
        }

        ByIdFilter(String nodePattern, String edgePattern)
        {
            this.nodePattern = nodePattern;
            this.edgePattern = edgePattern;
        }
    }

    static class ByAttributeFilter
        implements Filter
    {

        public boolean isAvailable(Element e)
        {
            return e.hasAttribute(key) && (value != null ? value.equals(e.getAttribute(key)) : e.getAttribute(key) == null);
        }

        protected String key;
        protected Object value;

        ByAttributeFilter(String key, Object value)
        {
            this.key = key;
            this.value = value;
        }
    }


    public Filters()
    {
    }

    public static Filter falseFilter()
    {
        return new Filter() {

            public boolean isAvailable(Element e)
            {
                return false;
            }

        }
;
    }

    public static Filter trueFilter()
    {
        return new Filter() {

            public boolean isAvailable(Element e)
            {
                return true;
            }

        }
;
    }

    public static Filter byAttributeFilter(String key, Object expectedValue)
    {
        return new ByAttributeFilter(key, expectedValue);
    }

    public static Filter separateNodeAndEdgeFilter(Filter nodeFilter, Filter edgeFilter)
    {
        return new SeparateNodeEdgeFilter(nodeFilter, edgeFilter);
    }

    public static Filter byExtremitiesFilter(Filter f)
    {
        return new ExtremitiesFilter(f);
    }

    public static Filter byIdFilter(String idPattern)
    {
        return new ByIdFilter(idPattern);
    }

    public static Filter isContained(Collection set)
    {
        return new Filter(set) {

            public boolean isAvailable(Element e)
            {
                return set.contains(e);
            }

            final Collection val$set;

            
            {
                set = collection;
                super();
            }
        }
;
    }

    public static Filter isIdContained(Collection set)
    {
        return new Filter(set) {

            public boolean isAvailable(Element e)
            {
                return set.contains(e.getId());
            }

            final Collection val$set;

            
            {
                set = collection;
                super();
            }
        }
;
    }

    public static Filter and(Filter f1, Filter f2)
    {
        return new AndFilter(f1, f2);
    }

    public static Filter or(Filter f1, Filter f2)
    {
        return new OrFilter(f1, f2);
    }

    public static Filter xor(Filter f1, Filter f2)
    {
        return new XorFilter(f1, f2);
    }

    public static Filter not(Filter f)
    {
        return new NotFilter(f);
    }
}

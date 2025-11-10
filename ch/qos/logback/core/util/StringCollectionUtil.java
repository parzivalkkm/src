// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringCollectionUtil.java

package ch.qos.logback.core.util;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCollectionUtil
{

    public StringCollectionUtil()
    {
    }

    public static transient void retainMatching(Collection values, String patterns[])
    {
        retainMatching(values, ((Collection) (Arrays.asList(patterns))));
    }

    public static void retainMatching(Collection values, Collection patterns)
    {
        if(patterns.isEmpty())
            return;
        List matches = new ArrayList(values.size());
        for(Iterator iterator = patterns.iterator(); iterator.hasNext();)
        {
            String p = (String)iterator.next();
            Pattern pattern = Pattern.compile(p);
            Iterator iterator1 = values.iterator();
            while(iterator1.hasNext()) 
            {
                String value = (String)iterator1.next();
                if(pattern.matcher(value).matches())
                    matches.add(value);
            }
        }

        values.retainAll(matches);
    }

    public static transient void removeMatching(Collection values, String patterns[])
    {
        removeMatching(values, ((Collection) (Arrays.asList(patterns))));
    }

    public static void removeMatching(Collection values, Collection patterns)
    {
        List matches = new ArrayList(values.size());
        for(Iterator iterator = patterns.iterator(); iterator.hasNext();)
        {
            String p = (String)iterator.next();
            Pattern pattern = Pattern.compile(p);
            Iterator iterator1 = values.iterator();
            while(iterator1.hasNext()) 
            {
                String value = (String)iterator1.next();
                if(pattern.matcher(value).matches())
                    matches.add(value);
            }
        }

        values.removeAll(matches);
    }
}

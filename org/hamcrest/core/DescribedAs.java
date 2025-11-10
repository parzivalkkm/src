// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescribedAs.java

package org.hamcrest.core;

import java.util.regex.Pattern;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

public class DescribedAs extends BaseMatcher
{

    public DescribedAs(String descriptionTemplate, Matcher matcher, Object values[])
    {
        this.descriptionTemplate = descriptionTemplate;
        this.matcher = matcher;
        this.values = (Object[])((Object []) (values)).clone();
    }

    public boolean matches(Object o)
    {
        return matcher.matches(o);
    }

    public void describeTo(Description description)
    {
        java.util.regex.Matcher arg = ARG_PATTERN.matcher(descriptionTemplate);
        int textStart;
        for(textStart = 0; arg.find(); textStart = arg.end())
        {
            description.appendText(descriptionTemplate.substring(textStart, arg.start()));
            description.appendValue(values[Integer.parseInt(arg.group(1))]);
        }

        if(textStart < descriptionTemplate.length())
            description.appendText(descriptionTemplate.substring(textStart));
    }

    public void describeMismatch(Object item, Description description)
    {
        matcher.describeMismatch(item, description);
    }

    public static transient Matcher describedAs(String description, Matcher matcher, Object values[])
    {
        return new DescribedAs(description, matcher, values);
    }

    private final String descriptionTemplate;
    private final Matcher matcher;
    private final Object values[];
    private static final Pattern ARG_PATTERN = Pattern.compile("%([0-9]+)");

}

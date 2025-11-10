// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomMatcher.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            BaseMatcher, Description

public abstract class CustomMatcher extends BaseMatcher
{

    public CustomMatcher(String description)
    {
        if(description == null)
        {
            throw new IllegalArgumentException("Description should be non null!");
        } else
        {
            fixedDescription = description;
            return;
        }
    }

    public final void describeTo(Description description)
    {
        description.appendText(fixedDescription);
    }

    private final String fixedDescription;
}

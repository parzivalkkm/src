// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexpClassNameMatcher.java

package org.apache.commons.io.serialization;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package org.apache.commons.io.serialization:
//            ClassNameMatcher

final class RegexpClassNameMatcher
    implements ClassNameMatcher
{

    public RegexpClassNameMatcher(String regex)
    {
        this(Pattern.compile(regex));
    }

    public RegexpClassNameMatcher(Pattern pattern)
    {
        if(pattern == null)
        {
            throw new IllegalArgumentException("Null pattern");
        } else
        {
            this.pattern = pattern;
            return;
        }
    }

    public boolean matches(String className)
    {
        return pattern.matcher(className).matches();
    }

    private final Pattern pattern;
}

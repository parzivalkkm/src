// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JdkPattern.java

package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package com.google.common.base:
//            CommonPattern, Preconditions, CommonMatcher

final class JdkPattern extends CommonPattern
    implements Serializable
{
    private static final class JdkMatcher extends CommonMatcher
    {

        public boolean matches()
        {
            return matcher.matches();
        }

        public boolean find()
        {
            return matcher.find();
        }

        public boolean find(int index)
        {
            return matcher.find(index);
        }

        public String replaceAll(String replacement)
        {
            return matcher.replaceAll(replacement);
        }

        public int end()
        {
            return matcher.end();
        }

        public int start()
        {
            return matcher.start();
        }

        final Matcher matcher;

        JdkMatcher(Matcher matcher)
        {
            this.matcher = (Matcher)Preconditions.checkNotNull(matcher);
        }
    }


    JdkPattern(Pattern pattern)
    {
        this.pattern = (Pattern)Preconditions.checkNotNull(pattern);
    }

    public CommonMatcher matcher(CharSequence t)
    {
        return new JdkMatcher(pattern.matcher(t));
    }

    public String pattern()
    {
        return pattern.pattern();
    }

    public int flags()
    {
        return pattern.flags();
    }

    public String toString()
    {
        return pattern.toString();
    }

    private final Pattern pattern;
    private static final long serialVersionUID = 0L;
}

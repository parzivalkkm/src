// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardClassNameMatcher.java

package org.apache.commons.io.serialization;

import org.apache.commons.io.FilenameUtils;

// Referenced classes of package org.apache.commons.io.serialization:
//            ClassNameMatcher

final class WildcardClassNameMatcher
    implements ClassNameMatcher
{

    public WildcardClassNameMatcher(String pattern)
    {
        this.pattern = pattern;
    }

    public boolean matches(String className)
    {
        return FilenameUtils.wildcardMatch(className, pattern);
    }

    private final String pattern;
}

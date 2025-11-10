// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PatternFilenameFilter.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PatternFilenameFilter
    implements FilenameFilter
{

    public PatternFilenameFilter(String patternStr)
    {
        this(Pattern.compile(patternStr));
    }

    public PatternFilenameFilter(Pattern pattern)
    {
        this.pattern = (Pattern)Preconditions.checkNotNull(pattern);
    }

    public boolean accept(File dir, String fileName)
    {
        return pattern.matcher(fileName).matches();
    }

    private final Pattern pattern;
}

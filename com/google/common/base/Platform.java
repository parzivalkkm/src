// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Platform.java

package com.google.common.base;

import java.lang.ref.WeakReference;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

// Referenced classes of package com.google.common.base:
//            Optional, CharMatcher, Enums, Preconditions, 
//            PatternCompiler, CommonPattern, JdkPattern

final class Platform
{
    private static final class JdkPatternCompiler
        implements PatternCompiler
    {

        public CommonPattern compile(String pattern)
        {
            return new JdkPattern(Pattern.compile(pattern));
        }

        public boolean isPcreLike()
        {
            return true;
        }

        private JdkPatternCompiler()
        {
        }

    }


    private Platform()
    {
    }

    static long systemNanoTime()
    {
        return System.nanoTime();
    }

    static CharMatcher precomputeCharMatcher(CharMatcher matcher)
    {
        return matcher.precomputedInternal();
    }

    static Optional getEnumIfPresent(Class enumClass, String value)
    {
        WeakReference ref = (WeakReference)Enums.getEnumConstants(enumClass).get(value);
        return ref != null ? Optional.of(enumClass.cast(ref.get())) : Optional.absent();
    }

    static String formatCompact4Digits(double value)
    {
        return String.format(Locale.ROOT, "%.4g", new Object[] {
            Double.valueOf(value)
        });
    }

    static boolean stringIsNullOrEmpty(String string)
    {
        return string == null || string.isEmpty();
    }

    static String nullToEmpty(String string)
    {
        return string != null ? string : "";
    }

    static String emptyToNull(String string)
    {
        return stringIsNullOrEmpty(string) ? null : string;
    }

    static CommonPattern compilePattern(String pattern)
    {
        Preconditions.checkNotNull(pattern);
        return patternCompiler.compile(pattern);
    }

    static boolean patternCompilerIsPcreLike()
    {
        return patternCompiler.isPcreLike();
    }

    private static PatternCompiler loadPatternCompiler()
    {
        return new JdkPatternCompiler();
    }

    private static void logPatternCompilerError(ServiceConfigurationError e)
    {
        logger.log(Level.WARNING, "Error loading regex compiler, falling back to next option", e);
    }

    private static final Logger logger = Logger.getLogger(com/google/common/base/Platform.getName());
    private static final PatternCompiler patternCompiler = loadPatternCompiler();

}

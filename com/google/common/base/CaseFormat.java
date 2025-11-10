// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CaseFormat.java

package com.google.common.base;

import java.io.Serializable;

// Referenced classes of package com.google.common.base:
//            Preconditions, CharMatcher, Ascii, Converter

public abstract class CaseFormat extends Enum
{
    private static final class StringConverter extends Converter
        implements Serializable
    {

        protected String doForward(String s)
        {
            return sourceFormat.to(targetFormat, s);
        }

        protected String doBackward(String s)
        {
            return targetFormat.to(sourceFormat, s);
        }

        public boolean equals(Object object)
        {
            if(object instanceof StringConverter)
            {
                StringConverter that = (StringConverter)object;
                return sourceFormat.equals(that.sourceFormat) && targetFormat.equals(that.targetFormat);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return sourceFormat.hashCode() ^ targetFormat.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(sourceFormat).append(".converterTo(").append(targetFormat).append(")").toString();
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((String)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;
        private static final long serialVersionUID = 0L;

        StringConverter(CaseFormat sourceFormat, CaseFormat targetFormat)
        {
            this.sourceFormat = (CaseFormat)Preconditions.checkNotNull(sourceFormat);
            this.targetFormat = (CaseFormat)Preconditions.checkNotNull(targetFormat);
        }
    }


    public static CaseFormat[] values()
    {
        return (CaseFormat[])$VALUES.clone();
    }

    public static CaseFormat valueOf(String name)
    {
        return (CaseFormat)Enum.valueOf(com/google/common/base/CaseFormat, name);
    }

    private CaseFormat(String s, int i, CharMatcher wordBoundary, String wordSeparator)
    {
        super(s, i);
        this.wordBoundary = wordBoundary;
        this.wordSeparator = wordSeparator;
    }

    public final String to(CaseFormat format, String str)
    {
        Preconditions.checkNotNull(format);
        Preconditions.checkNotNull(str);
        return format != this ? convert(format, str) : str;
    }

    String convert(CaseFormat format, String s)
    {
        StringBuilder out = null;
        int i = 0;
        for(int j = -1; (j = wordBoundary.indexIn(s, ++j)) != -1;)
        {
            if(i == 0)
            {
                out = new StringBuilder(s.length() + 4 * wordSeparator.length());
                out.append(format.normalizeFirstWord(s.substring(i, j)));
            } else
            {
                out.append(format.normalizeWord(s.substring(i, j)));
            }
            out.append(format.wordSeparator);
            i = j + wordSeparator.length();
        }

        return i != 0 ? out.append(format.normalizeWord(s.substring(i))).toString() : format.normalizeFirstWord(s);
    }

    public Converter converterTo(CaseFormat targetFormat)
    {
        return new StringConverter(this, targetFormat);
    }

    abstract String normalizeWord(String s);

    private String normalizeFirstWord(String word)
    {
        return this != LOWER_CAMEL ? normalizeWord(word) : Ascii.toLowerCase(word);
    }

    private static String firstCharOnlyToUpper(String word)
    {
        return word.isEmpty() ? word : (new StringBuilder()).append(Ascii.toUpperCase(word.charAt(0))).append(Ascii.toLowerCase(word.substring(1))).toString();
    }


    public static final CaseFormat LOWER_HYPHEN;
    public static final CaseFormat LOWER_UNDERSCORE;
    public static final CaseFormat LOWER_CAMEL;
    public static final CaseFormat UPPER_CAMEL;
    public static final CaseFormat UPPER_UNDERSCORE;
    private final CharMatcher wordBoundary;
    private final String wordSeparator;
    private static final CaseFormat $VALUES[];

    static 
    {
        LOWER_HYPHEN = new CaseFormat("LOWER_HYPHEN", 0, CharMatcher.is('-'), "-") {

            String normalizeWord(String word)
            {
                return Ascii.toLowerCase(word);
            }

            String convert(CaseFormat format, String s)
            {
                if(format == LOWER_UNDERSCORE)
                    return s.replace('-', '_');
                if(format == UPPER_UNDERSCORE)
                    return Ascii.toUpperCase(s.replace('-', '_'));
                else
                    return convert(format, s);
            }

        }
;
        LOWER_UNDERSCORE = new CaseFormat("LOWER_UNDERSCORE", 1, CharMatcher.is('_'), "_") {

            String normalizeWord(String word)
            {
                return Ascii.toLowerCase(word);
            }

            String convert(CaseFormat format, String s)
            {
                if(format == LOWER_HYPHEN)
                    return s.replace('_', '-');
                if(format == UPPER_UNDERSCORE)
                    return Ascii.toUpperCase(s);
                else
                    return convert(format, s);
            }

        }
;
        LOWER_CAMEL = new CaseFormat("LOWER_CAMEL", 2, CharMatcher.inRange('A', 'Z'), "") {

            String normalizeWord(String word)
            {
                return CaseFormat.firstCharOnlyToUpper(word);
            }

        }
;
        UPPER_CAMEL = new CaseFormat("UPPER_CAMEL", 3, CharMatcher.inRange('A', 'Z'), "") {

            String normalizeWord(String word)
            {
                return CaseFormat.firstCharOnlyToUpper(word);
            }

        }
;
        UPPER_UNDERSCORE = new CaseFormat("UPPER_UNDERSCORE", 4, CharMatcher.is('_'), "_") {

            String normalizeWord(String word)
            {
                return Ascii.toUpperCase(word);
            }

            String convert(CaseFormat format, String s)
            {
                if(format == LOWER_HYPHEN)
                    return Ascii.toLowerCase(s.replace('_', '-'));
                if(format == LOWER_UNDERSCORE)
                    return Ascii.toLowerCase(s);
                else
                    return convert(format, s);
            }

        }
;
        $VALUES = (new CaseFormat[] {
            LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE
        });
    }

}

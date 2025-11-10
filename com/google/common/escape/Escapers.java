// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Escapers.java

package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package com.google.common.escape:
//            UnicodeEscaper, CharEscaper, Escaper, ArrayBasedCharEscaper

public final class Escapers
{
    public static final class Builder
    {

        public Builder setSafeRange(char safeMin, char safeMax)
        {
            this.safeMin = safeMin;
            this.safeMax = safeMax;
            return this;
        }

        public Builder setUnsafeReplacement(String unsafeReplacement)
        {
            this.unsafeReplacement = unsafeReplacement;
            return this;
        }

        public Builder addEscape(char c, String replacement)
        {
            Preconditions.checkNotNull(replacement);
            replacementMap.put(Character.valueOf(c), replacement);
            return this;
        }

        public Escaper build()
        {
            return new ArrayBasedCharEscaper(replacementMap, safeMin, safeMax) {

                protected char[] escapeUnsafe(char c)
                {
                    return replacementChars;
                }

                private final char replacementChars[];
                final Builder this$0;

                
                {
                    this.this$0 = Builder.this;
                    super(replacementMap, safeMin, safeMax);
                    replacementChars = unsafeReplacement == null ? null : unsafeReplacement.toCharArray();
                }
            }
;
        }

        private final Map replacementMap;
        private char safeMin;
        private char safeMax;
        private String unsafeReplacement;


        private Builder()
        {
            replacementMap = new HashMap();
            safeMin = '\0';
            safeMax = '\uFFFF';
            unsafeReplacement = null;
        }

    }


    private Escapers()
    {
    }

    public static Escaper nullEscaper()
    {
        return NULL_ESCAPER;
    }

    public static Builder builder()
    {
        return new Builder();
    }

    static UnicodeEscaper asUnicodeEscaper(Escaper escaper)
    {
        Preconditions.checkNotNull(escaper);
        if(escaper instanceof UnicodeEscaper)
            return (UnicodeEscaper)escaper;
        if(escaper instanceof CharEscaper)
            return wrap((CharEscaper)escaper);
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Cannot create a UnicodeEscaper from: ").append(escaper.getClass().getName()).toString());
    }

    public static String computeReplacement(CharEscaper escaper, char c)
    {
        return stringOrNull(escaper.escape(c));
    }

    public static String computeReplacement(UnicodeEscaper escaper, int cp)
    {
        return stringOrNull(escaper.escape(cp));
    }

    private static String stringOrNull(char in[])
    {
        return in != null ? new String(in) : null;
    }

    private static UnicodeEscaper wrap(CharEscaper escaper)
    {
        return new UnicodeEscaper(escaper) {

            protected char[] escape(int cp)
            {
                if(cp < 0x10000)
                    return escaper.escape((char)cp);
                char surrogateChars[] = new char[2];
                Character.toChars(cp, surrogateChars, 0);
                char hiChars[] = escaper.escape(surrogateChars[0]);
                char loChars[] = escaper.escape(surrogateChars[1]);
                if(hiChars == null && loChars == null)
                    return null;
                int hiCount = hiChars == null ? 1 : hiChars.length;
                int loCount = loChars == null ? 1 : loChars.length;
                char output[] = new char[hiCount + loCount];
                if(hiChars != null)
                {
                    for(int n = 0; n < hiChars.length; n++)
                        output[n] = hiChars[n];

                } else
                {
                    output[0] = surrogateChars[0];
                }
                if(loChars != null)
                {
                    for(int n = 0; n < loChars.length; n++)
                        output[hiCount + n] = loChars[n];

                } else
                {
                    output[hiCount] = surrogateChars[1];
                }
                return output;
            }

            final CharEscaper val$escaper;

            
            {
                escaper = charescaper;
                super();
            }
        }
;
    }

    private static final Escaper NULL_ESCAPER = new CharEscaper() {

        public String escape(String string)
        {
            return (String)Preconditions.checkNotNull(string);
        }

        protected char[] escape(char c)
        {
            return null;
        }

    }
;

}

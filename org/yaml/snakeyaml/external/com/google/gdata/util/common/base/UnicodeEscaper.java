// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnicodeEscaper.java

package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

import java.io.IOException;

// Referenced classes of package org.yaml.snakeyaml.external.com.google.gdata.util.common.base:
//            Escaper

public abstract class UnicodeEscaper
    implements Escaper
{

    public UnicodeEscaper()
    {
    }

    protected abstract char[] escape(int i);

    protected int nextEscapeIndex(CharSequence csq, int start, int end)
    {
        int index = start;
        do
        {
            if(index >= end)
                break;
            int cp = codePointAt(csq, index, end);
            if(cp < 0 || escape(cp) != null)
                break;
            index += Character.isSupplementaryCodePoint(cp) ? 2 : 1;
        } while(true);
        return index;
    }

    public String escape(String string)
    {
        int end = string.length();
        int index = nextEscapeIndex(string, 0, end);
        return index != end ? escapeSlow(string, index) : string;
    }

    protected final String escapeSlow(String s, int index)
    {
        int end = s.length();
        char dest[] = (char[])DEST_TL.get();
        int destIndex = 0;
        int unescapedChunkStart = 0;
        for(; index < end; index = nextEscapeIndex(s, unescapedChunkStart, end))
        {
            int cp = codePointAt(s, index, end);
            if(cp < 0)
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            char escaped[] = escape(cp);
            if(escaped != null)
            {
                int charsSkipped = index - unescapedChunkStart;
                int sizeNeeded = destIndex + charsSkipped + escaped.length;
                if(dest.length < sizeNeeded)
                {
                    int destLength = sizeNeeded + (end - index) + 32;
                    dest = growBuffer(dest, destIndex, destLength);
                }
                if(charsSkipped > 0)
                {
                    s.getChars(unescapedChunkStart, index, dest, destIndex);
                    destIndex += charsSkipped;
                }
                if(escaped.length > 0)
                {
                    System.arraycopy(escaped, 0, dest, destIndex, escaped.length);
                    destIndex += escaped.length;
                }
            }
            unescapedChunkStart = index + (Character.isSupplementaryCodePoint(cp) ? 2 : 1);
        }

        int charsSkipped = end - unescapedChunkStart;
        if(charsSkipped > 0)
        {
            int endIndex = destIndex + charsSkipped;
            if(dest.length < endIndex)
                dest = growBuffer(dest, destIndex, endIndex);
            s.getChars(unescapedChunkStart, end, dest, destIndex);
            destIndex = endIndex;
        }
        return new String(dest, 0, destIndex);
    }

    public Appendable escape(final Appendable out)
    {
        if(!$assertionsDisabled && out == null)
            throw new AssertionError();
        else
            return new Appendable() {

                public Appendable append(CharSequence csq)
                    throws IOException
                {
                    return append(csq, 0, csq.length());
                }

                public Appendable append(CharSequence csq, int start, int end)
                    throws IOException
                {
                    int index = start;
                    if(index < end)
                    {
                        int unescapedChunkStart = index;
                        if(pendingHighSurrogate != -1)
                        {
                            char c = csq.charAt(index++);
                            if(!Character.isLowSurrogate(c))
                                throw new IllegalArgumentException((new StringBuilder()).append("Expected low surrogate character but got ").append(c).toString());
                            char escaped[] = escape(Character.toCodePoint((char)pendingHighSurrogate, c));
                            if(escaped != null)
                            {
                                outputChars(escaped, escaped.length);
                                unescapedChunkStart++;
                            } else
                            {
                                out.append((char)pendingHighSurrogate);
                            }
                            pendingHighSurrogate = -1;
                        }
                        do
                        {
                            index = nextEscapeIndex(csq, index, end);
                            if(index > unescapedChunkStart)
                                out.append(csq, unescapedChunkStart, index);
                            if(index == end)
                                break;
                            int cp = UnicodeEscaper.codePointAt(csq, index, end);
                            if(cp < 0)
                            {
                                pendingHighSurrogate = -cp;
                                break;
                            }
                            char escaped[] = escape(cp);
                            if(escaped != null)
                            {
                                outputChars(escaped, escaped.length);
                            } else
                            {
                                int len = Character.toChars(cp, decodedChars, 0);
                                outputChars(decodedChars, len);
                            }
                            index += Character.isSupplementaryCodePoint(cp) ? 2 : 1;
                            unescapedChunkStart = index;
                        } while(true);
                    }
                    return this;
                }

                public Appendable append(char c)
                    throws IOException
                {
                    if(pendingHighSurrogate != -1)
                    {
                        if(!Character.isLowSurrogate(c))
                            throw new IllegalArgumentException((new StringBuilder()).append("Expected low surrogate character but got '").append(c).append("' with value ").append(c).toString());
                        char escaped[] = escape(Character.toCodePoint((char)pendingHighSurrogate, c));
                        if(escaped != null)
                        {
                            outputChars(escaped, escaped.length);
                        } else
                        {
                            out.append((char)pendingHighSurrogate);
                            out.append(c);
                        }
                        pendingHighSurrogate = -1;
                    } else
                    if(Character.isHighSurrogate(c))
                    {
                        pendingHighSurrogate = c;
                    } else
                    {
                        if(Character.isLowSurrogate(c))
                            throw new IllegalArgumentException((new StringBuilder()).append("Unexpected low surrogate character '").append(c).append("' with value ").append(c).toString());
                        char escaped[] = escape(c);
                        if(escaped != null)
                            outputChars(escaped, escaped.length);
                        else
                            out.append(c);
                    }
                    return this;
                }

                private void outputChars(char chars[], int len)
                    throws IOException
                {
                    for(int n = 0; n < len; n++)
                        out.append(chars[n]);

                }

                int pendingHighSurrogate;
                final char decodedChars[] = new char[2];
                final Appendable val$out;
                final UnicodeEscaper this$0;

            
            {
                this.this$0 = UnicodeEscaper.this;
                out = appendable;
                super();
                pendingHighSurrogate = -1;
            }
            }
;
    }

    protected static final int codePointAt(CharSequence seq, int index, int end)
    {
        if(index < end)
        {
            char c1 = seq.charAt(index++);
            if(c1 < '\uD800' || c1 > '\uDFFF')
                return c1;
            if(c1 <= '\uDBFF')
            {
                if(index == end)
                    return -c1;
                char c2 = seq.charAt(index);
                if(Character.isLowSurrogate(c2))
                    return Character.toCodePoint(c1, c2);
                else
                    throw new IllegalArgumentException((new StringBuilder()).append("Expected low surrogate but got char '").append(c2).append("' with value ").append(c2).append(" at index ").append(index).toString());
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Unexpected low surrogate character '").append(c1).append("' with value ").append(c1).append(" at index ").append(index - 1).toString());
            }
        } else
        {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
    }

    private static final char[] growBuffer(char dest[], int index, int size)
    {
        char copy[] = new char[size];
        if(index > 0)
            System.arraycopy(dest, 0, copy, 0, index);
        return copy;
    }

    private static final int DEST_PAD = 32;
    private static final ThreadLocal DEST_TL = new ThreadLocal() {

        protected char[] initialValue()
        {
            return new char[1024];
        }

        protected volatile Object initialValue()
        {
            return initialValue();
        }

    }
;
    static final boolean $assertionsDisabled = !org/yaml/snakeyaml/external/com/google/gdata/util/common/base/UnicodeEscaper.desiredAssertionStatus();

}

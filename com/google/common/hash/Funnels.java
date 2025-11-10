// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Funnels.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

// Referenced classes of package com.google.common.hash:
//            Funnel, PrimitiveSink

public final class Funnels
{
    private static class SinkAsStream extends OutputStream
    {

        public void write(int b)
        {
            sink.putByte((byte)b);
        }

        public void write(byte bytes[])
        {
            sink.putBytes(bytes);
        }

        public void write(byte bytes[], int off, int len)
        {
            sink.putBytes(bytes, off, len);
        }

        public String toString()
        {
            return (new StringBuilder()).append("Funnels.asOutputStream(").append(sink).append(")").toString();
        }

        final PrimitiveSink sink;

        SinkAsStream(PrimitiveSink sink)
        {
            this.sink = (PrimitiveSink)Preconditions.checkNotNull(sink);
        }
    }

    private static final class LongFunnel extends Enum
        implements Funnel
    {

        public static LongFunnel[] values()
        {
            return (LongFunnel[])$VALUES.clone();
        }

        public static LongFunnel valueOf(String name)
        {
            return (LongFunnel)Enum.valueOf(com/google/common/hash/Funnels$LongFunnel, name);
        }

        public void funnel(Long from, PrimitiveSink into)
        {
            into.putLong(from.longValue());
        }

        public String toString()
        {
            return "Funnels.longFunnel()";
        }

        public volatile void funnel(Object obj, PrimitiveSink primitivesink)
        {
            funnel((Long)obj, primitivesink);
        }

        public static final LongFunnel INSTANCE;
        private static final LongFunnel $VALUES[];

        static 
        {
            INSTANCE = new LongFunnel("INSTANCE", 0);
            $VALUES = (new LongFunnel[] {
                INSTANCE
            });
        }

        private LongFunnel(String s, int i)
        {
            super(s, i);
        }
    }

    private static class SequentialFunnel
        implements Funnel, Serializable
    {

        public void funnel(Iterable from, PrimitiveSink into)
        {
            Object e;
            for(Iterator iterator = from.iterator(); iterator.hasNext(); elementFunnel.funnel(e, into))
                e = iterator.next();

        }

        public String toString()
        {
            return (new StringBuilder()).append("Funnels.sequentialFunnel(").append(elementFunnel).append(")").toString();
        }

        public boolean equals(Object o)
        {
            if(o instanceof SequentialFunnel)
            {
                SequentialFunnel funnel = (SequentialFunnel)o;
                return elementFunnel.equals(funnel.elementFunnel);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return com/google/common/hash/Funnels$SequentialFunnel.hashCode() ^ elementFunnel.hashCode();
        }

        public volatile void funnel(Object obj, PrimitiveSink primitivesink)
        {
            funnel((Iterable)obj, primitivesink);
        }

        private final Funnel elementFunnel;

        SequentialFunnel(Funnel elementFunnel)
        {
            this.elementFunnel = (Funnel)Preconditions.checkNotNull(elementFunnel);
        }
    }

    private static final class IntegerFunnel extends Enum
        implements Funnel
    {

        public static IntegerFunnel[] values()
        {
            return (IntegerFunnel[])$VALUES.clone();
        }

        public static IntegerFunnel valueOf(String name)
        {
            return (IntegerFunnel)Enum.valueOf(com/google/common/hash/Funnels$IntegerFunnel, name);
        }

        public void funnel(Integer from, PrimitiveSink into)
        {
            into.putInt(from.intValue());
        }

        public String toString()
        {
            return "Funnels.integerFunnel()";
        }

        public volatile void funnel(Object obj, PrimitiveSink primitivesink)
        {
            funnel((Integer)obj, primitivesink);
        }

        public static final IntegerFunnel INSTANCE;
        private static final IntegerFunnel $VALUES[];

        static 
        {
            INSTANCE = new IntegerFunnel("INSTANCE", 0);
            $VALUES = (new IntegerFunnel[] {
                INSTANCE
            });
        }

        private IntegerFunnel(String s, int i)
        {
            super(s, i);
        }
    }

    private static class StringCharsetFunnel
        implements Funnel, Serializable
    {
        private static class SerializedForm
            implements Serializable
        {

            private Object readResolve()
            {
                return Funnels.stringFunnel(Charset.forName(charsetCanonicalName));
            }

            private final String charsetCanonicalName;
            private static final long serialVersionUID = 0L;

            SerializedForm(Charset charset)
            {
                charsetCanonicalName = charset.name();
            }
        }


        public void funnel(CharSequence from, PrimitiveSink into)
        {
            into.putString(from, charset);
        }

        public String toString()
        {
            return (new StringBuilder()).append("Funnels.stringFunnel(").append(charset.name()).append(")").toString();
        }

        public boolean equals(Object o)
        {
            if(o instanceof StringCharsetFunnel)
            {
                StringCharsetFunnel funnel = (StringCharsetFunnel)o;
                return charset.equals(funnel.charset);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return com/google/common/hash/Funnels$StringCharsetFunnel.hashCode() ^ charset.hashCode();
        }

        Object writeReplace()
        {
            return new SerializedForm(charset);
        }

        public volatile void funnel(Object obj, PrimitiveSink primitivesink)
        {
            funnel((CharSequence)obj, primitivesink);
        }

        private final Charset charset;

        StringCharsetFunnel(Charset charset)
        {
            this.charset = (Charset)Preconditions.checkNotNull(charset);
        }
    }

    private static final class UnencodedCharsFunnel extends Enum
        implements Funnel
    {

        public static UnencodedCharsFunnel[] values()
        {
            return (UnencodedCharsFunnel[])$VALUES.clone();
        }

        public static UnencodedCharsFunnel valueOf(String name)
        {
            return (UnencodedCharsFunnel)Enum.valueOf(com/google/common/hash/Funnels$UnencodedCharsFunnel, name);
        }

        public void funnel(CharSequence from, PrimitiveSink into)
        {
            into.putUnencodedChars(from);
        }

        public String toString()
        {
            return "Funnels.unencodedCharsFunnel()";
        }

        public volatile void funnel(Object obj, PrimitiveSink primitivesink)
        {
            funnel((CharSequence)obj, primitivesink);
        }

        public static final UnencodedCharsFunnel INSTANCE;
        private static final UnencodedCharsFunnel $VALUES[];

        static 
        {
            INSTANCE = new UnencodedCharsFunnel("INSTANCE", 0);
            $VALUES = (new UnencodedCharsFunnel[] {
                INSTANCE
            });
        }

        private UnencodedCharsFunnel(String s, int i)
        {
            super(s, i);
        }
    }

    private static final class ByteArrayFunnel extends Enum
        implements Funnel
    {

        public static ByteArrayFunnel[] values()
        {
            return (ByteArrayFunnel[])$VALUES.clone();
        }

        public static ByteArrayFunnel valueOf(String name)
        {
            return (ByteArrayFunnel)Enum.valueOf(com/google/common/hash/Funnels$ByteArrayFunnel, name);
        }

        public void funnel(byte from[], PrimitiveSink into)
        {
            into.putBytes(from);
        }

        public String toString()
        {
            return "Funnels.byteArrayFunnel()";
        }

        public volatile void funnel(Object obj, PrimitiveSink primitivesink)
        {
            funnel((byte[])obj, primitivesink);
        }

        public static final ByteArrayFunnel INSTANCE;
        private static final ByteArrayFunnel $VALUES[];

        static 
        {
            INSTANCE = new ByteArrayFunnel("INSTANCE", 0);
            $VALUES = (new ByteArrayFunnel[] {
                INSTANCE
            });
        }

        private ByteArrayFunnel(String s, int i)
        {
            super(s, i);
        }
    }


    private Funnels()
    {
    }

    public static Funnel byteArrayFunnel()
    {
        return ByteArrayFunnel.INSTANCE;
    }

    public static Funnel unencodedCharsFunnel()
    {
        return UnencodedCharsFunnel.INSTANCE;
    }

    public static Funnel stringFunnel(Charset charset)
    {
        return new StringCharsetFunnel(charset);
    }

    public static Funnel integerFunnel()
    {
        return IntegerFunnel.INSTANCE;
    }

    public static Funnel sequentialFunnel(Funnel elementFunnel)
    {
        return new SequentialFunnel(elementFunnel);
    }

    public static Funnel longFunnel()
    {
        return LongFunnel.INSTANCE;
    }

    public static OutputStream asOutputStream(PrimitiveSink sink)
    {
        return new SinkAsStream(sink);
    }
}

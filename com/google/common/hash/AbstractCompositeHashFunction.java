// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCompositeHashFunction.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.hash:
//            AbstractHashFunction, Hasher, HashFunction, HashCode, 
//            Funnel, PrimitiveSink

abstract class AbstractCompositeHashFunction extends AbstractHashFunction
{

    transient AbstractCompositeHashFunction(HashFunction functions[])
    {
        HashFunction ahashfunction[] = functions;
        int i = ahashfunction.length;
        for(int j = 0; j < i; j++)
        {
            HashFunction function = ahashfunction[j];
            Preconditions.checkNotNull(function);
        }

        this.functions = functions;
    }

    abstract HashCode makeHash(Hasher ahasher[]);

    public Hasher newHasher()
    {
        Hasher hashers[] = new Hasher[functions.length];
        for(int i = 0; i < hashers.length; i++)
            hashers[i] = functions[i].newHasher();

        return fromHashers(hashers);
    }

    public Hasher newHasher(int expectedInputSize)
    {
        Preconditions.checkArgument(expectedInputSize >= 0);
        Hasher hashers[] = new Hasher[functions.length];
        for(int i = 0; i < hashers.length; i++)
            hashers[i] = functions[i].newHasher(expectedInputSize);

        return fromHashers(hashers);
    }

    private Hasher fromHashers(final Hasher hashers[])
    {
        return new Hasher() {

            public Hasher putByte(byte b)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putByte(b);
                }

                return this;
            }

            public Hasher putBytes(byte bytes[])
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putBytes(bytes);
                }

                return this;
            }

            public Hasher putBytes(byte bytes[], int off, int len)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putBytes(bytes, off, len);
                }

                return this;
            }

            public Hasher putBytes(ByteBuffer bytes)
            {
                int pos = bytes.position();
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    bytes.position(pos);
                    hasher.putBytes(bytes);
                }

                return this;
            }

            public Hasher putShort(short s)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putShort(s);
                }

                return this;
            }

            public Hasher putInt(int i)
            {
                Hasher ahasher[] = hashers;
                int j = ahasher.length;
                for(int k = 0; k < j; k++)
                {
                    Hasher hasher = ahasher[k];
                    hasher.putInt(i);
                }

                return this;
            }

            public Hasher putLong(long l)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putLong(l);
                }

                return this;
            }

            public Hasher putFloat(float f)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putFloat(f);
                }

                return this;
            }

            public Hasher putDouble(double d)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putDouble(d);
                }

                return this;
            }

            public Hasher putBoolean(boolean b)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putBoolean(b);
                }

                return this;
            }

            public Hasher putChar(char c)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putChar(c);
                }

                return this;
            }

            public Hasher putUnencodedChars(CharSequence chars)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putUnencodedChars(chars);
                }

                return this;
            }

            public Hasher putString(CharSequence chars, Charset charset)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putString(chars, charset);
                }

                return this;
            }

            public Hasher putObject(Object instance, Funnel funnel)
            {
                Hasher ahasher[] = hashers;
                int i = ahasher.length;
                for(int j = 0; j < i; j++)
                {
                    Hasher hasher = ahasher[j];
                    hasher.putObject(instance, funnel);
                }

                return this;
            }

            public HashCode hash()
            {
                return makeHash(hashers);
            }

            public volatile PrimitiveSink putString(CharSequence charsequence, Charset charset)
            {
                return putString(charsequence, charset);
            }

            public volatile PrimitiveSink putUnencodedChars(CharSequence charsequence)
            {
                return putUnencodedChars(charsequence);
            }

            public volatile PrimitiveSink putChar(char c)
            {
                return putChar(c);
            }

            public volatile PrimitiveSink putBoolean(boolean flag)
            {
                return putBoolean(flag);
            }

            public volatile PrimitiveSink putDouble(double d)
            {
                return putDouble(d);
            }

            public volatile PrimitiveSink putFloat(float f)
            {
                return putFloat(f);
            }

            public volatile PrimitiveSink putLong(long l)
            {
                return putLong(l);
            }

            public volatile PrimitiveSink putInt(int i)
            {
                return putInt(i);
            }

            public volatile PrimitiveSink putShort(short word0)
            {
                return putShort(word0);
            }

            public volatile PrimitiveSink putBytes(ByteBuffer bytebuffer)
            {
                return putBytes(bytebuffer);
            }

            public volatile PrimitiveSink putBytes(byte abyte0[], int i, int j)
            {
                return putBytes(abyte0, i, j);
            }

            public volatile PrimitiveSink putBytes(byte abyte0[])
            {
                return putBytes(abyte0);
            }

            public volatile PrimitiveSink putByte(byte byte0)
            {
                return putByte(byte0);
            }

            final Hasher val$hashers[];
            final AbstractCompositeHashFunction this$0;

            
            {
                this.this$0 = AbstractCompositeHashFunction.this;
                hashers = ahasher;
                super();
            }
        }
;
    }

    final HashFunction functions[];
    private static final long serialVersionUID = 0L;
}

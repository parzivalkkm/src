// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChecksumHashFunction.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.zip.Checksum;

// Referenced classes of package com.google.common.hash:
//            AbstractHashFunction, ImmutableSupplier, Hasher, AbstractByteHasher, 
//            HashCode

final class ChecksumHashFunction extends AbstractHashFunction
    implements Serializable
{
    private final class ChecksumHasher extends AbstractByteHasher
    {

        protected void update(byte b)
        {
            checksum.update(b);
        }

        protected void update(byte bytes[], int off, int len)
        {
            checksum.update(bytes, off, len);
        }

        public HashCode hash()
        {
            long value = checksum.getValue();
            if(bits == 32)
                return HashCode.fromInt((int)value);
            else
                return HashCode.fromLong(value);
        }

        private final Checksum checksum;
        final ChecksumHashFunction this$0;

        private ChecksumHasher(Checksum checksum)
        {
            this$0 = ChecksumHashFunction.this;
            super();
            this.checksum = (Checksum)Preconditions.checkNotNull(checksum);
        }

    }


    ChecksumHashFunction(ImmutableSupplier checksumSupplier, int bits, String toString)
    {
        this.checksumSupplier = (ImmutableSupplier)Preconditions.checkNotNull(checksumSupplier);
        Preconditions.checkArgument(bits == 32 || bits == 64, "bits (%s) must be either 32 or 64", bits);
        this.bits = bits;
        this.toString = (String)Preconditions.checkNotNull(toString);
    }

    public int bits()
    {
        return bits;
    }

    public Hasher newHasher()
    {
        return new ChecksumHasher((Checksum)checksumSupplier.get());
    }

    public String toString()
    {
        return toString;
    }

    private final ImmutableSupplier checksumSupplier;
    private final int bits;
    private final String toString;
    private static final long serialVersionUID = 0L;

}

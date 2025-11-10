// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Counters.java

package org.apache.commons.io.file;

import java.math.BigInteger;
import java.util.Objects;

public class Counters
{
    public static interface PathCounters
    {

        public abstract Counter getByteCounter();

        public abstract Counter getDirectoryCounter();

        public abstract Counter getFileCounter();
    }

    private static class LongPathCounters extends AbstractPathCounters
    {

        protected LongPathCounters()
        {
            super(Counters.longCounter(), Counters.longCounter(), Counters.longCounter());
        }
    }

    private static class LongCounter
        implements Counter
    {

        public void add(long add)
        {
            value += add;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!(obj instanceof Counter))
            {
                return false;
            } else
            {
                Counter other = (Counter)obj;
                return value == other.get();
            }
        }

        public long get()
        {
            return value;
        }

        public BigInteger getBigInteger()
        {
            return BigInteger.valueOf(value);
        }

        public Long getLong()
        {
            return Long.valueOf(value);
        }

        public int hashCode()
        {
            return Objects.hash(new Object[] {
                Long.valueOf(value)
            });
        }

        public void increment()
        {
            value++;
        }

        public String toString()
        {
            return Long.toString(value);
        }

        private long value;

        private LongCounter()
        {
        }

    }

    public static interface Counter
    {

        public abstract void add(long l);

        public abstract long get();

        public abstract BigInteger getBigInteger();

        public abstract Long getLong();

        public abstract void increment();
    }

    private static class BigIntegerPathCounters extends AbstractPathCounters
    {

        protected BigIntegerPathCounters()
        {
            super(Counters.bigIntegerCounter(), Counters.bigIntegerCounter(), Counters.bigIntegerCounter());
        }
    }

    private static class BigIntegerCounter
        implements Counter
    {

        public void add(long val)
        {
            value = value.add(BigInteger.valueOf(val));
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!(obj instanceof Counter))
            {
                return false;
            } else
            {
                Counter other = (Counter)obj;
                return Objects.equals(value, other.getBigInteger());
            }
        }

        public long get()
        {
            return value.longValueExact();
        }

        public BigInteger getBigInteger()
        {
            return value;
        }

        public Long getLong()
        {
            return Long.valueOf(value.longValueExact());
        }

        public int hashCode()
        {
            return Objects.hash(new Object[] {
                value
            });
        }

        public void increment()
        {
            value = value.add(BigInteger.ONE);
        }

        public String toString()
        {
            return value.toString();
        }

        private BigInteger value;

        private BigIntegerCounter()
        {
            value = BigInteger.ZERO;
        }

    }

    private static class AbstractPathCounters
        implements PathCounters
    {

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!(obj instanceof AbstractPathCounters))
            {
                return false;
            } else
            {
                AbstractPathCounters other = (AbstractPathCounters)obj;
                return Objects.equals(byteCounter, other.byteCounter) && Objects.equals(directoryCounter, other.directoryCounter) && Objects.equals(fileCounter, other.fileCounter);
            }
        }

        public Counter getByteCounter()
        {
            return byteCounter;
        }

        public Counter getDirectoryCounter()
        {
            return directoryCounter;
        }

        public Counter getFileCounter()
        {
            return fileCounter;
        }

        public int hashCode()
        {
            return Objects.hash(new Object[] {
                byteCounter, directoryCounter, fileCounter
            });
        }

        public String toString()
        {
            return String.format("%,d files, %,d directories, %,d bytes", new Object[] {
                Long.valueOf(fileCounter.get()), Long.valueOf(directoryCounter.get()), Long.valueOf(byteCounter.get())
            });
        }

        private final Counter byteCounter;
        private final Counter directoryCounter;
        private final Counter fileCounter;

        protected AbstractPathCounters(Counter byteCounter, Counter directoryCounter, Counter fileCounter)
        {
            this.byteCounter = byteCounter;
            this.directoryCounter = directoryCounter;
            this.fileCounter = fileCounter;
        }
    }


    public Counters()
    {
    }

    public static Counter bigIntegerCounter()
    {
        return new BigIntegerCounter();
    }

    public static PathCounters bigIntegerPathCounters()
    {
        return new BigIntegerPathCounters();
    }

    public static Counter longCounter()
    {
        return new LongCounter();
    }

    public static PathCounters longPathCounters()
    {
        return new LongPathCounters();
    }
}

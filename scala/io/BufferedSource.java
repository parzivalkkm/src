// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BufferedSource.scala

package scala.io;

import java.io.*;
import scala.Serializable;
import scala.collection.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.io:
//            Source, Codec, Source$

public class BufferedSource extends Source
{
    public class BufferedLineIterator extends AbstractIterator
    {

        private BufferedReader lineReader()
        {
            return lineReader;
        }

        public String nextLine()
        {
            return nextLine;
        }

        public void nextLine_$eq(String x$1)
        {
            nextLine = x$1;
        }

        public boolean hasNext()
        {
            if(nextLine() == null)
                nextLine_$eq(lineReader().readLine());
            return nextLine() != null;
        }

        public String next()
        {
            if(nextLine() != null)
                break MISSING_BLOCK_LABEL_17;
            lineReader().readLine();
            break MISSING_BLOCK_LABEL_26;
            nextLine();
            nextLine_$eq(null);
            String result;
            result;
            return result != null ? result : (String)Iterator$.MODULE$.empty().next();
            Exception exception;
            exception;
            nextLine_$eq(null);
            throw exception;
        }

        public BufferedSource scala$io$BufferedSource$BufferedLineIterator$$$outer()
        {
            return $outer;
        }

        public volatile Object next()
        {
            return next();
        }

        private final BufferedReader lineReader;
        private String nextLine;
        public final BufferedSource $outer;

        public BufferedLineIterator()
        {
            if(BufferedSource.this == null)
                throw new NullPointerException();
            this.$outer = BufferedSource.this;
            super();
            this;
            if(!scala$io$BufferedSource$$charReaderCreated() || !iter().hasNext()) goto _L2; else goto _L1
_L1:
            PushbackReader pb;
            pb = new PushbackReader(scala$io$BufferedSource$$charReader());
            pb.unread(BoxesRunTime.unboxToChar(iter().next()));
            new BufferedReader(pb, scala$io$BufferedSource$$bufferSize);
              goto _L3
_L2:
            scala$io$BufferedSource$$charReader();
_L3:
            lineReader;
            nextLine = null;
            return;
        }
    }


    private BufferedReader scala$io$BufferedSource$$charReader$lzycompute()
    {
        BufferedSource bufferedsource = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 1) == 0)
        {
            scala$io$BufferedSource$$charReaderCreated_$eq(true);
            scala$io$BufferedSource$$charReader = bufferedReader();
            bitmap$0 = (byte)(bitmap$0 | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return scala$io$BufferedSource$$charReader;
        bufferedsource;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Iterator iter$lzycompute()
    {
        BufferedSource bufferedsource = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 2) == 0)
        {
            Serializable serializable = new Serializable() {

                public final int apply()
                {
                    return $outer.codec().wrap(new Serializable() {

                        public final int apply()
                        {
                            return $outer.outer.scala$io$BufferedSource$$charReader().read();
                        }

                        public int apply$mcI$sp()
                        {
                            return $outer.outer.scala$io$BufferedSource$$charReader().read();
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToInteger(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        public final .anonfun.iter._cls1 $outer;

                    public 
                    {
                        if(.anonfun.iter._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.iter._cls1.this;
                            super();
                            return;
                        }
                    }
                    }
);
                }

                public int apply$mcI$sp()
                {
                    return $outer.codec().wrap(new .anonfun.apply.mcI.sp._cls1());
                }

                public BufferedSource scala$io$BufferedSource$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return BoxesRunTime.boxToInteger(apply());
                }

                public static final long serialVersionUID = 0L;
                public final BufferedSource $outer;

            public 
            {
                if(BufferedSource.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BufferedSource.this;
                    super();
                    return;
                }
            }
            }
;
            Iterator$ iterator$ = Iterator$.MODULE$;
            iter = (new scala.collection.Iterator..anon._cls9(serializable)).takeWhile(new Serializable() {

                public final boolean apply(int x$1)
                {
                    return apply$mcZI$sp(x$1);
                }

                public boolean apply$mcZI$sp(int x$1)
                {
                    return x$1 != -1;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
                }

                public static final long serialVersionUID = 0L;

            }
).map(new Serializable() {

                public final char apply(int x$2)
                {
                    return (char)x$2;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToCharacter(apply(BoxesRunTime.unboxToInt(v1)));
                }

                public static final long serialVersionUID = 0L;

            }
);
            bitmap$0 = (byte)(bitmap$0 | 2);
        }
        this;
        JVM INSTR monitorexit ;
        return iter;
        bufferedsource;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Codec codec()
    {
        return codec;
    }

    public InputStreamReader reader()
    {
        return new InputStreamReader(inputStream, codec().decoder());
    }

    public BufferedReader bufferedReader()
    {
        return new BufferedReader(reader(), scala$io$BufferedSource$$bufferSize);
    }

    public boolean scala$io$BufferedSource$$charReaderCreated()
    {
        return scala$io$BufferedSource$$charReaderCreated;
    }

    private void scala$io$BufferedSource$$charReaderCreated_$eq(boolean x$1)
    {
        scala$io$BufferedSource$$charReaderCreated = x$1;
    }

    public BufferedReader scala$io$BufferedSource$$charReader()
    {
        return (byte)(bitmap$0 & 1) != 0 ? scala$io$BufferedSource$$charReader : scala$io$BufferedSource$$charReader$lzycompute();
    }

    public Iterator iter()
    {
        return (byte)(bitmap$0 & 2) != 0 ? iter : iter$lzycompute();
    }

    public Iterator getLines()
    {
        return new BufferedLineIterator();
    }

    public BufferedSource(InputStream inputStream, int bufferSize, Codec codec)
    {
        this.inputStream = inputStream;
        scala$io$BufferedSource$$bufferSize = bufferSize;
        this.codec = codec;
        super();
        scala$io$BufferedSource$$charReaderCreated = false;
    }

    public BufferedSource(InputStream inputStream, Codec codec)
    {
        this(inputStream, Source$.MODULE$.DefaultBufSize(), codec);
    }

    private final InputStream inputStream;
    public final int scala$io$BufferedSource$$bufferSize;
    private final Codec codec;
    private boolean scala$io$BufferedSource$$charReaderCreated;
    private BufferedReader scala$io$BufferedSource$$charReader;
    private Iterator iter;
    private volatile byte bitmap$0;
}

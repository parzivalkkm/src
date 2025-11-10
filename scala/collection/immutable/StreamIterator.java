// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stream.scala

package scala.collection.immutable;

import scala.Function0;
import scala.Serializable;
import scala.collection.*;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.immutable:
//            Stream, List, Stream$

public final class StreamIterator extends AbstractIterator
{
    public class LazyCell
    {

        private Stream v$lzycompute()
        {
            LazyCell lazycell = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                v = (Stream)st.apply();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            st = null;
            return v;
            lazycell;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Stream v()
        {
            return bitmap$0 ? v : v$lzycompute();
        }

        public StreamIterator scala$collection$immutable$StreamIterator$LazyCell$$$outer()
        {
            return $outer;
        }

        private final Function0 st;
        private Stream v;
        public final StreamIterator $outer;
        private volatile boolean bitmap$0;

        public LazyCell(Function0 st)
        {
            this.st = st;
            if(StreamIterator.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = StreamIterator.this;
                super();
                return;
            }
        }
    }


    private LazyCell these()
    {
        return these;
    }

    private void these_$eq(LazyCell x$1)
    {
        these = x$1;
    }

    public boolean hasNext()
    {
        return these().v().nonEmpty();
    }

    public Object next()
    {
        if(!isEmpty()) goto _L2; else goto _L1
_L1:
        Iterator$.MODULE$.empty().next();
          goto _L3
_L2:
        Object result;
        Stream cur = these().v();
        result = cur.head();
        these_$eq(new LazyCell(new Serializable(cur) {

            public final Stream apply()
            {
                return (Stream)cur$1.tail();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream cur$1;

            public 
            {
                this.cur$1 = cur$1;
                super();
            }
        }
));
        result;
_L3:
        return;
    }

    public Stream toStream()
    {
        Stream result = these().v();
        these_$eq(new LazyCell(new Serializable() {

            public final Stream apply()
            {
                return Stream$.MODULE$.empty();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
));
        return result;
    }

    public List toList()
    {
        return toStream().toList();
    }

    private StreamIterator()
    {
    }

    public StreamIterator(Stream self)
    {
        this();
        these_$eq(new LazyCell(new Serializable(self) {

            public final Stream apply()
            {
                return self$1;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream self$1;

            public 
            {
                this.self$1 = self$1;
                super();
            }
        }
));
    }

    private LazyCell these;
}

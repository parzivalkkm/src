// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringLike.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.Predef$;
import scala.Serializable;
import scala.collection.AbstractIterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            StringLike, WrappedString

public final class StringLike$
{

    public final char scala$collection$immutable$StringLike$$LF()
    {
        return scala$collection$immutable$StringLike$$LF;
    }

    public final char scala$collection$immutable$StringLike$$FF()
    {
        return scala$collection$immutable$StringLike$$FF;
    }

    public final char scala$collection$immutable$StringLike$$CR()
    {
        return scala$collection$immutable$StringLike$$CR;
    }

    private final char SU()
    {
        return SU;
    }

    private StringLike$()
    {
    }

    public static final StringLike$ MODULE$ = this;
    private final char scala$collection$immutable$StringLike$$LF = '\n';
    private final char scala$collection$immutable$StringLike$$FF = '\f';
    private final char scala$collection$immutable$StringLike$$CR = '\r';
    private final char SU = '\032';

    static 
    {
        new StringLike$();
    }

    // Unreferenced inner class scala/collection/immutable/StringLike$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private String str()
        {
            return str;
        }

        private int len()
        {
            return len;
        }

        private int index()
        {
            return index;
        }

        private void index_$eq(int x$1)
        {
            index = x$1;
        }

        public boolean hasNext()
        {
            return index() < len();
        }

        public String next()
        {
            if(index() >= len())
                throw new NoSuchElementException("next on empty iterator");
            int start = index();
            for(; index() < len() && !StringLike.class.scala$collection$immutable$StringLike$$isLineBreak($outer, $outer.apply(index())); index_$eq(index() + 1));
            index_$eq(index() + 1);
            int i = index();
            Predef$ predef$ = Predef$.MODULE$;
            return str().substring(start, RichInt$.MODULE$.min$extension(i, len()));
        }

        public volatile Object next()
        {
            return next();
        }

        private final String str;
        private final int len;
        private int index;
        private final StringLike $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    str = $outer.toString();
                    len = str().length();
                    index = 0;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final String apply(String x$1, char x$2)
        {
            return (new StringBuilder()).append(x$1).append(StringLike.class.scala$collection$immutable$StringLike$$escape($outer, x$2)).toString();
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((String)v1, BoxesRunTime.unboxToChar(v2));
        }

        public static final long serialVersionUID = 0L;
        private final StringLike $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$lines$1

/* anonymous class */
    public class anonfun.lines._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String line)
        {
            return (new WrappedString(line)).stripLineEnd();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$$times$1

/* anonymous class */
    public class anonfun..times._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final StringBuilder apply(int i)
        {
            return buf$1.append($outer.toString());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        public final StringLike $outer;
        public final StringBuilder buf$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.buf$1 = buf$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$format$1

/* anonymous class */
    public class anonfun.format._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object arg)
        {
            return StringLike.class.scala$collection$immutable$StringLike$$unwrapArg($outer, arg);
        }

        public static final long serialVersionUID = 0L;
        private final StringLike $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$stripMargin$1

/* anonymous class */
    public class anonfun.stripMargin._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final StringBuilder apply(String line)
        {
            int len = line.length();
            int index;
            for(index = 0; index < len && line.charAt(index) <= ' '; index++);
            return buf$2.append(index >= len || line.charAt(index) != marginChar$1 ? line : line.substring(index + 1));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;
        private final StringBuilder buf$2;
        private final char marginChar$1;

            public 
            {
                this.buf$2 = buf$2;
                this.marginChar$1 = marginChar$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$formatLocal$1

/* anonymous class */
    public class anonfun.formatLocal._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object arg)
        {
            return StringLike.class.scala$collection$immutable$StringLike$$unwrapArg($outer, arg);
        }

        public static final long serialVersionUID = 0L;
        private final StringLike $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/StringLike$$anonfun$linesIterator$1

/* anonymous class */
    public class anonfun.linesIterator._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String line)
        {
            return (new WrappedString(line)).stripLineEnd();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Prop.scala

package scala.sys;

import java.io.File;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.sys:
//            CreatorImpl

public interface Prop
{
    public static interface Creator
    {

        public abstract Prop apply(String s);
    }

    public static class IntProp. extends CreatorImpl
    {

        public static final IntProp. MODULE$ = this;

        static 
        {
            new IntProp.();
        }

        public IntProp.()
        {
            super(new Serializable() {

                public final int apply(String x$1)
                {
                    Predef$ predef$ = Predef$.MODULE$;
                    return (new StringOps(x$1)).toInt();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((String)v1));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public static class FileProp. extends CreatorImpl
    {

        public static final FileProp. MODULE$ = this;

        static 
        {
            new FileProp.();
        }

        public FileProp.()
        {
            super(new Serializable() {

                public final File apply(String s)
                {
                    return new File(s);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((String)v1);
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public static class StringProp. extends CreatorImpl
    {

        public static final StringProp. MODULE$ = this;

        static 
        {
            new StringProp.();
        }

        public StringProp.()
        {
            super(new Serializable() {

                public final String apply(String s)
                {
                    return s;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((String)v1);
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public static class DoubleProp. extends CreatorImpl
    {

        public static final DoubleProp. MODULE$ = this;

        static 
        {
            new DoubleProp.();
        }

        public DoubleProp.()
        {
            super(new Serializable() {

                public final double apply(String x$2)
                {
                    Predef$ predef$ = Predef$.MODULE$;
                    return (new StringOps(x$2)).toDouble();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToDouble(apply((String)v1));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }


    public abstract String key();

    public abstract Object value();

    public abstract boolean isSet();

    public abstract String set(String s);

    public abstract Object setValue(Object obj);

    public abstract String get();

    public abstract Option option();

    public abstract void clear();

    public abstract Object zero();
}

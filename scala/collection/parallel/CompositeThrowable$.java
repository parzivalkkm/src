// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.Set;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.StringAdd$;

// Referenced classes of package scala.collection.parallel:
//            CompositeThrowable

public final class CompositeThrowable$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "CompositeThrowable";
    }

    public CompositeThrowable apply(Set throwables)
    {
        return new CompositeThrowable(throwables);
    }

    public Option unapply(CompositeThrowable x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.throwables()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((Set)v1);
    }

    private CompositeThrowable$()
    {
    }

    public static final CompositeThrowable$ MODULE$ = this;

    static 
    {
        new CompositeThrowable$();
    }

    // Unreferenced inner class scala/collection/parallel/CompositeThrowable$$anonfun$$init$$1

/* anonymous class */
    public class anonfun..init.._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Throwable t)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringBuilder()).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(t), "\n")).append(Predef$.MODULE$.genericArrayOps(Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])t.getStackTrace()).take(10)).$plus$plus(new StringOps("..."), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.Any()))).mkString("\n")).toString();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Throwable)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}

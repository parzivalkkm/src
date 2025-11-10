// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Exception.scala

package scala.util.control;

import scala.*;
import scala.collection.*;
import scala.reflect.*;
import scala.runtime.*;

// Referenced classes of package scala.util.control:
//            ControlThrowable, Exception, NonFatal$

public final class Exception$
{

    public PartialFunction mkCatcher(Function1 isDef, Function1 f, ClassTag evidence$1)
    {
        return new PartialFunction(isDef, f, evidence$1) {

            public PartialFunction orElse(PartialFunction that)
            {
                return scala.PartialFunction.class.orElse(this, that);
            }

            public PartialFunction andThen(Function1 k)
            {
                return scala.PartialFunction.class.andThen(this, k);
            }

            public Function1 lift()
            {
                return scala.PartialFunction.class.lift(this);
            }

            public Object applyOrElse(Object x, Function1 default)
            {
                return scala.PartialFunction.class.applyOrElse(this, x, default);
            }

            public Function1 runWith(Function1 action)
            {
                return scala.PartialFunction.class.runWith(this, action);
            }

            public boolean apply$mcZD$sp(double v1)
            {
                return scala.Function1.class.apply$mcZD$sp(this, v1);
            }

            public double apply$mcDD$sp(double v1)
            {
                return scala.Function1.class.apply$mcDD$sp(this, v1);
            }

            public float apply$mcFD$sp(double v1)
            {
                return scala.Function1.class.apply$mcFD$sp(this, v1);
            }

            public int apply$mcID$sp(double v1)
            {
                return scala.Function1.class.apply$mcID$sp(this, v1);
            }

            public long apply$mcJD$sp(double v1)
            {
                return scala.Function1.class.apply$mcJD$sp(this, v1);
            }

            public void apply$mcVD$sp(double v1)
            {
                scala.Function1.class.apply$mcVD$sp(this, v1);
            }

            public boolean apply$mcZF$sp(float v1)
            {
                return scala.Function1.class.apply$mcZF$sp(this, v1);
            }

            public double apply$mcDF$sp(float v1)
            {
                return scala.Function1.class.apply$mcDF$sp(this, v1);
            }

            public float apply$mcFF$sp(float v1)
            {
                return scala.Function1.class.apply$mcFF$sp(this, v1);
            }

            public int apply$mcIF$sp(float v1)
            {
                return scala.Function1.class.apply$mcIF$sp(this, v1);
            }

            public long apply$mcJF$sp(float v1)
            {
                return scala.Function1.class.apply$mcJF$sp(this, v1);
            }

            public void apply$mcVF$sp(float v1)
            {
                scala.Function1.class.apply$mcVF$sp(this, v1);
            }

            public boolean apply$mcZI$sp(int v1)
            {
                return scala.Function1.class.apply$mcZI$sp(this, v1);
            }

            public double apply$mcDI$sp(int v1)
            {
                return scala.Function1.class.apply$mcDI$sp(this, v1);
            }

            public float apply$mcFI$sp(int v1)
            {
                return scala.Function1.class.apply$mcFI$sp(this, v1);
            }

            public int apply$mcII$sp(int v1)
            {
                return scala.Function1.class.apply$mcII$sp(this, v1);
            }

            public long apply$mcJI$sp(int v1)
            {
                return scala.Function1.class.apply$mcJI$sp(this, v1);
            }

            public void apply$mcVI$sp(int v1)
            {
                scala.Function1.class.apply$mcVI$sp(this, v1);
            }

            public boolean apply$mcZJ$sp(long v1)
            {
                return scala.Function1.class.apply$mcZJ$sp(this, v1);
            }

            public double apply$mcDJ$sp(long v1)
            {
                return scala.Function1.class.apply$mcDJ$sp(this, v1);
            }

            public float apply$mcFJ$sp(long v1)
            {
                return scala.Function1.class.apply$mcFJ$sp(this, v1);
            }

            public int apply$mcIJ$sp(long v1)
            {
                return scala.Function1.class.apply$mcIJ$sp(this, v1);
            }

            public long apply$mcJJ$sp(long v1)
            {
                return scala.Function1.class.apply$mcJJ$sp(this, v1);
            }

            public void apply$mcVJ$sp(long v1)
            {
                scala.Function1.class.apply$mcVJ$sp(this, v1);
            }

            public Function1 compose(Function1 g)
            {
                return scala.Function1.class.compose(this, g);
            }

            public Function1 compose$mcZD$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcZD$sp(this, g);
            }

            public Function1 compose$mcDD$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcDD$sp(this, g);
            }

            public Function1 compose$mcFD$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcFD$sp(this, g);
            }

            public Function1 compose$mcID$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcID$sp(this, g);
            }

            public Function1 compose$mcJD$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcJD$sp(this, g);
            }

            public Function1 compose$mcVD$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcVD$sp(this, g);
            }

            public Function1 compose$mcZF$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcZF$sp(this, g);
            }

            public Function1 compose$mcDF$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcDF$sp(this, g);
            }

            public Function1 compose$mcFF$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcFF$sp(this, g);
            }

            public Function1 compose$mcIF$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcIF$sp(this, g);
            }

            public Function1 compose$mcJF$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcJF$sp(this, g);
            }

            public Function1 compose$mcVF$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcVF$sp(this, g);
            }

            public Function1 compose$mcZI$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcZI$sp(this, g);
            }

            public Function1 compose$mcDI$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcDI$sp(this, g);
            }

            public Function1 compose$mcFI$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcFI$sp(this, g);
            }

            public Function1 compose$mcII$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcII$sp(this, g);
            }

            public Function1 compose$mcJI$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcJI$sp(this, g);
            }

            public Function1 compose$mcVI$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcVI$sp(this, g);
            }

            public Function1 compose$mcZJ$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcZJ$sp(this, g);
            }

            public Function1 compose$mcDJ$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcDJ$sp(this, g);
            }

            public Function1 compose$mcFJ$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcFJ$sp(this, g);
            }

            public Function1 compose$mcIJ$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcIJ$sp(this, g);
            }

            public Function1 compose$mcJJ$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcJJ$sp(this, g);
            }

            public Function1 compose$mcVJ$sp(Function1 g)
            {
                return scala.Function1.class.compose$mcVJ$sp(this, g);
            }

            public Function1 andThen$mcZD$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcZD$sp(this, g);
            }

            public Function1 andThen$mcDD$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcDD$sp(this, g);
            }

            public Function1 andThen$mcFD$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcFD$sp(this, g);
            }

            public Function1 andThen$mcID$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcID$sp(this, g);
            }

            public Function1 andThen$mcJD$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcJD$sp(this, g);
            }

            public Function1 andThen$mcVD$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcVD$sp(this, g);
            }

            public Function1 andThen$mcZF$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcZF$sp(this, g);
            }

            public Function1 andThen$mcDF$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcDF$sp(this, g);
            }

            public Function1 andThen$mcFF$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcFF$sp(this, g);
            }

            public Function1 andThen$mcIF$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcIF$sp(this, g);
            }

            public Function1 andThen$mcJF$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcJF$sp(this, g);
            }

            public Function1 andThen$mcVF$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcVF$sp(this, g);
            }

            public Function1 andThen$mcZI$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcZI$sp(this, g);
            }

            public Function1 andThen$mcDI$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcDI$sp(this, g);
            }

            public Function1 andThen$mcFI$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcFI$sp(this, g);
            }

            public Function1 andThen$mcII$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcII$sp(this, g);
            }

            public Function1 andThen$mcJI$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcJI$sp(this, g);
            }

            public Function1 andThen$mcVI$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcVI$sp(this, g);
            }

            public Function1 andThen$mcZJ$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcZJ$sp(this, g);
            }

            public Function1 andThen$mcDJ$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcDJ$sp(this, g);
            }

            public Function1 andThen$mcFJ$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcFJ$sp(this, g);
            }

            public Function1 andThen$mcIJ$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcIJ$sp(this, g);
            }

            public Function1 andThen$mcJJ$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcJJ$sp(this, g);
            }

            public Function1 andThen$mcVJ$sp(Function1 g)
            {
                return scala.Function1.class.andThen$mcVJ$sp(this, g);
            }

            public String toString()
            {
                return scala.Function1.class.toString(this);
            }

            private Option downcast(Throwable x)
            {
                return ((Option) (package$.MODULE$.classTag(evidence$1$1).runtimeClass().isAssignableFrom(x.getClass()) ? new Some(x) : None$.MODULE$));
            }

            public boolean isDefinedAt(Throwable x)
            {
                Function1 function1;
                Option option;
                Option option1 = downcast(x);
                function1 = isDef$1;
                option = option1;
                return !option1.isEmpty() && BoxesRunTime.unboxToBoolean(function1.apply(option.get()));
            }

            public Object apply(Throwable x)
            {
                return f$1.apply(downcast(x).get());
            }

            public volatile Function1 andThen(Function1 g)
            {
                return andThen(g);
            }

            public volatile Object apply(Object v1)
            {
                return apply((Throwable)v1);
            }

            public volatile boolean isDefinedAt(Object x)
            {
                return isDefinedAt((Throwable)x);
            }

            private final Function1 isDef$1;
            private final Function1 f$1;
            private final ClassTag evidence$1$1;

            public 
            {
                this.isDef$1 = isDef$1;
                this.f$1 = f$1;
                this.evidence$1$1 = evidence$1$1;
                super();
                scala.Function1.class.$init$(this);
                scala.PartialFunction.class.$init$(this);
            }
        }
;
    }

    public PartialFunction mkThrowableCatcher(Function1 isDef, Function1 f)
    {
        ClassTag classtag = ClassTag$.MODULE$.apply(java/lang/Throwable);
        return new anon._cls1(isDef, f, classtag);
    }

    public PartialFunction throwableSubtypeToCatcher(PartialFunction pf, ClassTag evidence$2)
    {
        Serializable serializable1 = new Serializable(pf) {

            public final Object apply(Throwable v1)
            {
                return pf$1.apply(v1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;
            private final PartialFunction pf$1;

            public 
            {
                this.pf$1 = pf$1;
                super();
            }
        }
;
        Serializable serializable = new anonfun.throwableSubtypeToCatcher._cls1(pf);
        return new anon._cls1(serializable, serializable1, evidence$2);
    }

    public boolean shouldRethrow(Throwable x)
    {
        boolean flag;
        if(x instanceof ControlThrowable)
            flag = true;
        else
        if(x instanceof InterruptedException)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public final PartialFunction nothingCatcher()
    {
        return nothingCatcher;
    }

    public final PartialFunction nonFatalCatcher()
    {
        return mkThrowableCatcher(new Serializable() {

            public final boolean apply(Throwable x0$1)
            {
                Option option = NonFatal$.MODULE$.unapply(x0$1);
                boolean flag;
                if(option.isEmpty())
                    flag = false;
                else
                    flag = true;
                return flag;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Throwable)v1));
            }

            public static final long serialVersionUID = 0L;

        }
, new Serializable() {

            public final Nothing$ apply(Throwable x$6)
            {
                throw x$6;
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public final PartialFunction allCatcher()
    {
        Serializable serializable1 = new Serializable() {

            public final Nothing$ apply(Throwable x$8)
            {
                throw x$8;
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;

        }
;
        Serializable serializable = new anonfun.allCatcher._cls1();
        ClassTag classtag = ClassTag$.MODULE$.apply(java/lang/Throwable);
        return new anon._cls1(serializable, serializable1, classtag);
    }

    public final Exception.Catch noCatch()
    {
        return noCatch;
    }

    public final Exception.Catch allCatch()
    {
        return (Exception.Catch)(new Exception.Catch(allCatcher(), Exception.Catch..MODULE$.$lessinit$greater$default$2(), Exception.Catch..MODULE$.$lessinit$greater$default$3())).withDesc("<everything>");
    }

    public final Exception.Catch nonFatalCatch()
    {
        return (Exception.Catch)(new Exception.Catch(nonFatalCatcher(), Exception.Catch..MODULE$.$lessinit$greater$default$2(), Exception.Catch..MODULE$.$lessinit$greater$default$3())).withDesc("<non-fatal>");
    }

    public Exception.Catch catching(Seq exceptions)
    {
        return (Exception.Catch)(new Exception.Catch(pfFromExceptions(exceptions), Exception.Catch..MODULE$.$lessinit$greater$default$2(), Exception.Catch..MODULE$.$lessinit$greater$default$3())).withDesc(((TraversableOnce)exceptions.map(new Serializable() {

            public final String apply(Class x$9)
            {
                return x$9.getName();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Class)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Seq$.MODULE$.canBuildFrom())).mkString(", "));
    }

    public Exception.Catch catching(PartialFunction c)
    {
        return new Exception.Catch(c, Exception.Catch..MODULE$.$lessinit$greater$default$2(), Exception.Catch..MODULE$.$lessinit$greater$default$3());
    }

    public Exception.Catch catchingPromiscuously(Seq exceptions)
    {
        return catchingPromiscuously(pfFromExceptions(exceptions));
    }

    public Exception.Catch catchingPromiscuously(PartialFunction c)
    {
        return new Exception.Catch(c, None$.MODULE$, new Serializable() {

            public final boolean apply(Throwable x$10)
            {
                return false;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Throwable)v1));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Exception.Catch ignoring(Seq exceptions)
    {
        return catching(exceptions).withApply(new Serializable() {

            public final void apply(Throwable throwable)
            {
            }

            public final volatile Object apply(Object v1)
            {
                apply((Throwable)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Exception.Catch failing(Seq exceptions)
    {
        return catching(exceptions).withApply(new Serializable() {

            public final None$ apply(Throwable x$12)
            {
                return None$.MODULE$;
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Exception.Catch failAsValue(Seq exceptions, Function0 value)
    {
        return catching(exceptions).withApply(new Serializable(value) {

            public final Object apply(Throwable x$13)
            {
                return value$1.apply();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function0 value$1;

            public 
            {
                this.value$1 = value$1;
                super();
            }
        }
);
    }

    public Exception.By handling(Seq exceptions)
    {
        return new Exception.By(new Serializable(exceptions) {

            public final Exception.Catch apply(Function1 f)
            {
                return Exception$.MODULE$.scala$util$control$Exception$$fun$1(f, exceptions$2);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Function1)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Seq exceptions$2;

            public 
            {
                this.exceptions$2 = exceptions$2;
                super();
            }
        }
);
    }

    public Exception.Catch ultimately(Function0 body)
    {
        return noCatch().andFinally(body);
    }

    public Exception.Catch unwrapping(Seq exceptions)
    {
        return catching(exceptions).withApply(new Serializable(exceptions) {

            public final Nothing$ apply(Throwable x)
            {
                throw Exception$.MODULE$.scala$util$control$Exception$$unwrap$1(x, exceptions$3);
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Seq exceptions$3;

            public 
            {
                this.exceptions$3 = exceptions$3;
                super();
            }
        }
);
    }

    public boolean scala$util$control$Exception$$wouldMatch(Throwable x, Seq classes)
    {
        return classes.exists(new Serializable(x) {

            public final boolean apply(Class x$14)
            {
                return x$14.isAssignableFrom(x$15.getClass());
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Class)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Throwable x$15;

            public 
            {
                this.x$15 = x$15;
                super();
            }
        }
);
    }

    private PartialFunction pfFromExceptions(Seq exceptions)
    {
        return new Serializable(exceptions) {

            public final Object applyOrElse(Throwable x1, Function1 default)
            {
                if(Exception$.MODULE$.scala$util$control$Exception$$wouldMatch(x1, exceptions$1))
                    throw x1;
                else
                    return default.apply(x1);
            }

            public final boolean isDefinedAt(Throwable x1)
            {
                boolean flag;
                if(Exception$.MODULE$.scala$util$control$Exception$$wouldMatch(x1, exceptions$1))
                    flag = true;
                else
                    flag = false;
                return flag;
            }

            public final volatile boolean isDefinedAt(Object x)
            {
                return isDefinedAt((Throwable)x);
            }

            public final volatile Object applyOrElse(Object x, Function1 default)
            {
                return applyOrElse((Throwable)x, default);
            }

            public static final long serialVersionUID = 0L;
            private final Seq exceptions$1;

            public 
            {
                this.exceptions$1 = exceptions$1;
                super();
            }
        }
;
    }

    public final Exception.Catch scala$util$control$Exception$$fun$1(Function1 f, Seq exceptions$2)
    {
        return catching(exceptions$2).withApply(f);
    }

    public final Throwable scala$util$control$Exception$$unwrap$1(Throwable x, Seq exceptions$3)
    {
        for(; scala$util$control$Exception$$wouldMatch(x, exceptions$3) && x.getCause() != null; x = x.getCause());
        return x;
    }

    private Exception$()
    {
        anonfun._cls2 _lcls2 = new anonfun._cls2();
        anonfun._cls1 _lcls1;
        ClassTag classtag;
        nothingCatcher = new anon._cls1(_lcls1 = new anonfun._cls1(), _lcls2, classtag = ClassTag$.MODULE$.apply(java/lang/Throwable));
        Exception.Catch. 1 = Exception.Catch..MODULE$;
        Exception.Catch. 2 = Exception.Catch..MODULE$;
        noCatch = (Exception.Catch)(new Exception.Catch(nothingCatcher(), None$.MODULE$, new Exception.Catch..anonfun..lessinit.greater.default._cls3._cls1())).withDesc("<nothing>");
    }

    public static final Exception$ MODULE$ = this;
    private final PartialFunction nothingCatcher;
    private final Exception.Catch noCatch;

    static 
    {
        new Exception$();
    }

    // Unreferenced inner class scala/util/control/Exception$$anonfun$allCatcher$1

/* anonymous class */
    public static class anonfun.allCatcher._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Throwable x$7)
        {
            return true;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Throwable)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/control/Exception$$anonfun$throwableSubtypeToCatcher$1

/* anonymous class */
    public static class anonfun.throwableSubtypeToCatcher._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Throwable x)
        {
            return pf$1.isDefinedAt(x);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Throwable)v1));
        }

        public static final long serialVersionUID = 0L;
        private final PartialFunction pf$1;

            public 
            {
                this.pf$1 = pf$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/control/Exception$Catch$$anonfun$$lessinit$greater$default$3$1

/* anonymous class */
    public static class Exception.Catch..anonfun..lessinit.greater.default._cls3._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Throwable x)
        {
            return Exception$.MODULE$.shouldRethrow(x);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Throwable)v1));
        }

        public static final long serialVersionUID = 0L;

    }

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Exception.scala

package scala.util.control;

import scala.*;
import scala.collection.Seq;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag;
import scala.reflect.package$;
import scala.runtime.*;
import scala.util.*;

// Referenced classes of package scala.util.control:
//            Exception$, NonFatal$

public final class Exception
{
    public static class By
    {

        public Object by(Object x)
        {
            return f.apply(x);
        }

        private final Function1 f;

        public By(Function1 f)
        {
            this.f = f;
            super();
        }
    }

    public static class Catch
        implements Described
    {

        public String scala$util$control$Exception$Described$$_desc()
        {
            return scala$util$control$Exception$Described$$_desc;
        }

        public void scala$util$control$Exception$Described$$_desc_$eq(String x$1)
        {
            scala$util$control$Exception$Described$$_desc = x$1;
        }

        public String desc()
        {
            return Described.class.desc(this);
        }

        public Described withDesc(String s)
        {
            return Described.class.withDesc(this, s);
        }

        public String toString()
        {
            return Described.class.toString(this);
        }

        public PartialFunction pf()
        {
            return pf;
        }

        public Option fin()
        {
            return fin;
        }

        public Function1 rethrow()
        {
            return rethrow;
        }

        public String name()
        {
            return name;
        }

        public Catch or(PartialFunction pf2)
        {
            return new Catch(pf().orElse(pf2), fin(), rethrow());
        }

        public Catch or(Catch other)
        {
            return or(other.pf());
        }

        public Object apply(Function0 body)
        {
            body.apply();
            Option option;
            if(!(option = fin()).isEmpty()) goto _L2; else goto _L1
_L1:
            None$.MODULE$;
              goto _L3
_L2:
            ((Finally)option.get()).invoke();
            new Some(BoxedUnit.UNIT);
_L3:
            JVM INSTR pop ;
              goto _L4
            Exception exception;
            exception;
            if(!BoxesRunTime.unboxToBoolean(rethrow().apply(exception))) goto _L6; else goto _L5
_L5:
            Exception exception1 = exception;
              goto _L7
_L6:
            if(!pf().isDefinedAt(exception)) goto _L9; else goto _L8
_L8:
            pf().apply(exception);
            Option option1;
            if(!(option1 = fin()).isEmpty()) goto _L11; else goto _L10
_L10:
            None$.MODULE$;
              goto _L12
_L11:
            ((Finally)option1.get()).invoke();
            new Some(BoxedUnit.UNIT);
_L12:
            JVM INSTR pop ;
_L4:
            return;
_L9:
            exception1 = exception;
              goto _L7
            exception1;
            Option option2;
            if((option2 = fin()).isEmpty()) goto _L14; else goto _L13
_L7:
            if(!(option2 = fin()).isEmpty()) goto _L13; else goto _L14
_L14:
            None$.MODULE$;
              goto _L15
_L13:
            ((Finally)option2.get()).invoke();
            new Some(BoxedUnit.UNIT);
_L15:
            JVM INSTR pop ;
            throw exception1;
        }

        public Catch andFinally(Function0 body)
        {
            Option option = fin();
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_22;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_64;
            break MISSING_BLOCK_LABEL_30;
            option;
            equals();
            JVM INSTR ifeq 64;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_30;
_L2:
            break MISSING_BLOCK_LABEL_64;
            Catch catch1;
            catch1 = new Catch(pf(), new Some(new Finally(body)), rethrow());
            break MISSING_BLOCK_LABEL_112;
            if(!(option instanceof Some))
                break MISSING_BLOCK_LABEL_114;
            Some some = (Some)option;
            catch1 = new Catch(pf(), new Some(((Finally)some.x()).and(body)), rethrow());
            return catch1;
            throw new MatchError(option);
        }

        public Option opt(Function0 body)
        {
            return (Option)toOption().apply(new Serializable(body) {

                public final Some apply()
                {
                    return new Some(body$2.apply());
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Function0 body$2;

                public 
                {
                    this.body$2 = body$2;
                    super();
                }
            }
);
        }

        public Either either(Function0 body)
        {
            return (Either)toEither().apply(new Serializable(body) {

                public final Right apply()
                {
                    return new Right(body$1.apply());
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Function0 body$1;

                public 
                {
                    this.body$1 = body$1;
                    super();
                }
            }
);
        }

        public Try withTry(Function0 body)
        {
            return (Try)toTry().apply(new Serializable(body) {

                public final Success apply()
                {
                    return new Success(body$3.apply());
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Function0 body$3;

                public 
                {
                    this.body$3 = body$3;
                    super();
                }
            }
);
        }

        public Catch withApply(Function1 f)
        {
            PartialFunction pf2 = new PartialFunction(f) {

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

                public boolean isDefinedAt(Throwable x)
                {
                    return $outer.pf().isDefinedAt(x);
                }

                public Object apply(Throwable x)
                {
                    return f$2.apply(x);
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

                private final Catch $outer;
                private final Function1 f$2;

                public 
                {
                    if(Catch.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Catch.this;
                        this.f$2 = f$2;
                        super();
                        scala.Function1.class.$init$(this);
                        scala.PartialFunction.class.$init$(this);
                        return;
                    }
                }
            }
;
            return new Catch(pf2, fin(), rethrow());
        }

        public Catch toOption()
        {
            return withApply(new Serializable() {

                public final None$ apply(Throwable x$2)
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

        public Catch toEither()
        {
            return withApply(new Serializable() {

                public final Left apply(Throwable x$3)
                {
                    return new Left(x$3);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Throwable)v1);
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public Catch toTry()
        {
            return withApply(new Serializable() {

                public final Failure apply(Throwable x)
                {
                    return new Failure(x);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Throwable)v1);
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        private final PartialFunction pf;
        private final Option fin;
        private final Function1 rethrow;
        private final String name = "Catch";
        private String scala$util$control$Exception$Described$$_desc;

        public Catch(PartialFunction pf, Option fin, Function1 rethrow)
        {
            this.pf = pf;
            this.fin = fin;
            this.rethrow = rethrow;
            super();
            Described.class..init.(this);
        }

        // Unreferenced inner class scala/util/control/Exception$Catch$$anonfun$$lessinit$greater$default$3$1

/* anonymous class */
        public static class .anonfun..lessinit.greater.default._cls3._cls1 extends AbstractFunction1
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

    public static class Catch.
    {

        public Option $lessinit$greater$default$2()
        {
            return None$.MODULE$;
        }

        public Function1 $lessinit$greater$default$3()
        {
            return new Serializable()         public static class .anonfun..lessinit.greater.default._cls3._cls1 extends AbstractFunction1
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
;
        }

        public static final Catch. MODULE$ = this;

        static 
        {
            new Catch.();
        }

        public Catch.()
        {
        }
    }

    public static class Finally
        implements Described
    {

        public String scala$util$control$Exception$Described$$_desc()
        {
            return scala$util$control$Exception$Described$$_desc;
        }

        public void scala$util$control$Exception$Described$$_desc_$eq(String x$1)
        {
            scala$util$control$Exception$Described$$_desc = x$1;
        }

        public String desc()
        {
            return Described.class.desc(this);
        }

        public Described withDesc(String s)
        {
            return Described.class.withDesc(this, s);
        }

        public String toString()
        {
            return Described.class.toString(this);
        }

        public String name()
        {
            return name;
        }

        public Finally and(Function0 other)
        {
            return new Finally(new Serializable(other) {

                public final void apply()
                {
                    $outer.body.apply$mcV$sp();
                    other$1.apply$mcV$sp();
                }

                public void apply$mcV$sp()
                {
                    $outer.body.apply$mcV$sp();
                    other$1.apply$mcV$sp();
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final Finally $outer;
                public final Function0 other$1;

                public 
                {
                    if(Finally.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Finally.this;
                        this.other$1 = other$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void invoke()
        {
            scala$util$control$Exception$Finally$$body.apply$mcV$sp();
        }

        public final Function0 scala$util$control$Exception$Finally$$body;
        private final String name = "Finally";
        private String scala$util$control$Exception$Described$$_desc;

        public Finally(Function0 body)
        {
            scala$util$control$Exception$Finally$$body = body;
            super();
            Described.class..init.(this);
        }
    }

    public static interface Described
    {

        public abstract String name();

        public abstract String scala$util$control$Exception$Described$$_desc();

        public abstract void scala$util$control$Exception$Described$$_desc_$eq(String s);

        public abstract String desc();

        public abstract Described withDesc(String s);

        public abstract String toString();
    }

    public static abstract class Described.class
    {

        public static String desc(Described $this)
        {
            return $this._desc();
        }

        public static Described withDesc(Described $this, String s)
        {
            $this.eq(s);
            return $this;
        }

        public static String toString(Described $this)
        {
            return (new StringBuilder()).append($this.name()).append("(").append($this.desc()).append(")").toString();
        }

        public static void $init$(Described $this)
        {
            $this.eq("");
        }
    }


    public static Catch unwrapping(Seq seq)
    {
        return Exception$.MODULE$.unwrapping(seq);
    }

    public static Catch ultimately(Function0 function0)
    {
        return Exception$.MODULE$.ultimately(function0);
    }

    public static By handling(Seq seq)
    {
        return Exception$.MODULE$.handling(seq);
    }

    public static Catch failAsValue(Seq seq, Function0 function0)
    {
        return Exception$.MODULE$.failAsValue(seq, function0);
    }

    public static Catch failing(Seq seq)
    {
        return Exception$.MODULE$.failing(seq);
    }

    public static Catch ignoring(Seq seq)
    {
        return Exception$.MODULE$.ignoring(seq);
    }

    public static Catch catchingPromiscuously(PartialFunction partialfunction)
    {
        return Exception$.MODULE$.catchingPromiscuously(partialfunction);
    }

    public static Catch catchingPromiscuously(Seq seq)
    {
        return Exception$.MODULE$.catchingPromiscuously(seq);
    }

    public static Catch catching(PartialFunction partialfunction)
    {
        return Exception$.MODULE$.catching(partialfunction);
    }

    public static Catch catching(Seq seq)
    {
        return Exception$.MODULE$.catching(seq);
    }

    public static Catch nonFatalCatch()
    {
        return Exception$.MODULE$.nonFatalCatch();
    }

    public static Catch allCatch()
    {
        return Exception$.MODULE$.allCatch();
    }

    public static Catch noCatch()
    {
        return Exception$.MODULE$.noCatch();
    }

    public static PartialFunction allCatcher()
    {
        return Exception$.MODULE$.allCatcher();
    }

    public static PartialFunction nonFatalCatcher()
    {
        return Exception$.MODULE$.nonFatalCatcher();
    }

    public static PartialFunction nothingCatcher()
    {
        return Exception$.MODULE$.nothingCatcher();
    }

    public static boolean shouldRethrow(Throwable throwable)
    {
        return Exception$.MODULE$.shouldRethrow(throwable);
    }

    public static PartialFunction throwableSubtypeToCatcher(PartialFunction partialfunction, ClassTag classtag)
    {
        return Exception$.MODULE$.throwableSubtypeToCatcher(partialfunction, classtag);
    }

    public static PartialFunction mkThrowableCatcher(Function1 function1, Function1 function1_1)
    {
        return Exception$.MODULE$.mkThrowableCatcher(function1, function1_1);
    }

    public static PartialFunction mkCatcher(Function1 function1, Function1 function1_1, ClassTag classtag)
    {
        return Exception$.MODULE$.mkCatcher(function1, function1_1, classtag);
    }

    // Unreferenced inner class scala/util/control/Exception$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements PartialFunction
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Throwable x$4)
        {
            return false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Throwable)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/control/Exception$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Nothing$ apply(Throwable x$5)
        {
            throw x$5;
        }

        public final volatile Object apply(Object v1)
        {
            throw apply((Throwable)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/control/Exception$$anonfun$failing$1

/* anonymous class */
    public static class .anonfun.failing._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$catching$1

/* anonymous class */
    public static class .anonfun.catching._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$ignoring$1

/* anonymous class */
    public static class .anonfun.ignoring._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$handling$1

/* anonymous class */
    public static class .anonfun.handling._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Catch apply(Function1 f)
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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$allCatcher$1

/* anonymous class */
    public static class .anonfun.allCatcher._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$allCatcher$2

/* anonymous class */
    public static class .anonfun.allCatcher._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$unwrapping$1

/* anonymous class */
    public static class .anonfun.unwrapping._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$failAsValue$1

/* anonymous class */
    public static class .anonfun.failAsValue._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$nonFatalCatcher$1

/* anonymous class */
    public static class .anonfun.nonFatalCatcher._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$nonFatalCatcher$2

/* anonymous class */
    public static class .anonfun.nonFatalCatcher._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$pfFromExceptions$1

/* anonymous class */
    public static class .anonfun.pfFromExceptions._cls1 extends AbstractPartialFunction
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$catchingPromiscuously$1

/* anonymous class */
    public static class .anonfun.catchingPromiscuously._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$throwableSubtypeToCatcher$1

/* anonymous class */
    public static class .anonfun.throwableSubtypeToCatcher._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$throwableSubtypeToCatcher$2

/* anonymous class */
    public static class .anonfun.throwableSubtypeToCatcher._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/control/Exception$$anonfun$scala$util$control$Exception$$wouldMatch$1

/* anonymous class */
    public static class .anonfun.scala.util.control.Exception..wouldMatch._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}

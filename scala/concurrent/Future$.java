// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Future.scala

package scala.concurrent;

import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.TraversableOnce;
import scala.collection.TraversableOnce$;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.Map;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.runtime.AbstractPartialFunction;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.util.Failure;
import scala.util.Success;
import scala.util.Try;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.concurrent:
//            Promise$, Promise, Future, ExecutionContext

public final class Future$
{

    public Map toBoxed()
    {
        return toBoxed;
    }

    public Future failed(Throwable exception)
    {
        return Promise$.MODULE$.failed(exception).future();
    }

    public Future successful(Object result)
    {
        return Promise$.MODULE$.successful(result).future();
    }

    public Future apply(Function0 body, ExecutionContext execctx)
    {
        return scala.concurrent.impl.Future$.MODULE$.apply(body, execctx);
    }

    public Future sequence(TraversableOnce in, CanBuildFrom cbf, ExecutionContext executor)
    {
        return ((Future)in.foldLeft(Promise$.MODULE$.successful(cbf.apply(in)).future(), new Serializable(executor) {

            public final Future apply(Future fr, Object fa)
            {
                return fr.flatMap(new Serializable(fa) {

                    public final Future apply(Builder r)
                    {
                        return ((Future)fa$1).map(new Serializable(r) {

                            public final Builder apply(Object a)
                            {
                                return r$1.$plus$eq(a);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return apply(v1);
                            }

                            public static final long serialVersionUID = 0L;
                            private final Builder r$1;

                        public 
                        {
                            this.r$1 = r$1;
                            super();
                        }
                        }
, $outer._fld1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Builder)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.sequence._cls1 $outer;
                    private final Object fa$1;

                    public 
                    {
                        if(anonfun.sequence._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.sequence._cls1.this;
                            this.fa$1 = fa$1;
                            super();
                            return;
                        }
                    }
                }
, executor$1);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Future)v1, v2);
            }

            public static final long serialVersionUID = 0L;
            public final ExecutionContext executor$1;

            public 
            {
                this.executor$1 = executor$1;
                super();
            }
        }
)).map(new Serializable() {

            public final TraversableOnce apply(Builder x$1)
            {
                return (TraversableOnce)x$1.result();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Builder)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, executor);
    }

    public Future firstCompletedOf(TraversableOnce futures, ExecutionContext executor)
    {
        Promise p = Promise$.MODULE$.apply();
        Function1 completeFirst = new Serializable(p) {

            public final void apply(Try x$2)
            {
                p$13.tryComplete(x$2);
            }

            public final volatile Object apply(Object v1)
            {
                apply((Try)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Promise p$13;

            public 
            {
                this.p$13 = p$13;
                super();
            }
        }
;
        futures.foreach(new Serializable(executor, completeFirst) {

            public final void apply(Future x$3)
            {
                x$3.onComplete(completeFirst$1, executor$2);
            }

            public final volatile Object apply(Object v1)
            {
                apply((Future)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ExecutionContext executor$2;
            private final Function1 completeFirst$1;

            public 
            {
                this.executor$2 = executor$2;
                this.completeFirst$1 = completeFirst$1;
                super();
            }
        }
);
        return p.future();
    }

    public Future find(TraversableOnce futurestravonce, Function1 predicate, ExecutionContext executor)
    {
        Buffer futures = futurestravonce.toBuffer();
        if(!futures.isEmpty()) goto _L2; else goto _L1
_L1:
        Promise$.MODULE$.successful(None$.MODULE$).future();
          goto _L3
_L2:
        Promise result;
        result = Promise$.MODULE$.apply();
        AtomicInteger ref = new AtomicInteger(futures.size());
        Function1 search = new Serializable(predicate, result, ref) {

            public final void apply(Try v)
            {
                if(v instanceof Success)
                {
                    Success success = (Success)v;
                    if(BoxesRunTime.unboxToBoolean(predicate$1.apply(success.value())))
                        result$1.tryComplete(new Success(new Some(success.value())));
                }
                if(ref$1.decrementAndGet() == 0)
                    result$1.tryComplete(new Success(None$.MODULE$));
                return;
                Exception exception;
                exception;
                if(ref$1.decrementAndGet() == 0)
                    result$1.tryComplete(new Success(None$.MODULE$));
                throw exception;
            }

            public final volatile Object apply(Object v1)
            {
                apply((Try)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Function1 predicate$1;
            private final Promise result$1;
            private final AtomicInteger ref$1;

            public 
            {
                this.predicate$1 = predicate$1;
                this.result$1 = result$1;
                this.ref$1 = ref$1;
                super();
            }
        }
;
        futures.foreach(new Serializable(executor, search) {

            public final void apply(Future x$4)
            {
                x$4.onComplete(search$1, executor$3);
            }

            public final volatile Object apply(Object v1)
            {
                apply((Future)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ExecutionContext executor$3;
            private final Function1 search$1;

            public 
            {
                this.executor$3 = executor$3;
                this.search$1 = search$1;
                super();
            }
        }
);
        result.future();
_L3:
        return;
    }

    public Future fold(TraversableOnce futures, Object zero, Function2 foldFun, ExecutionContext executor)
    {
        return futures.isEmpty() ? Promise$.MODULE$.successful(zero).future() : sequence(futures, TraversableOnce$.MODULE$.OnceCanBuildFrom(), executor).map(new Serializable(zero, foldFun) {

            public final Object apply(TraversableOnce x$5)
            {
                return x$5.foldLeft(zero$1, foldFun$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((TraversableOnce)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Object zero$1;
            private final Function2 foldFun$1;

            public 
            {
                this.zero$1 = zero$1;
                this.foldFun$1 = foldFun$1;
                super();
            }
        }
, executor);
    }

    public Future reduce(TraversableOnce futures, Function2 op, ExecutionContext executor)
    {
        return futures.isEmpty() ? Promise$.MODULE$.apply().failure(new NoSuchElementException("reduce attempted on empty collection")).future() : sequence(futures, TraversableOnce$.MODULE$.OnceCanBuildFrom(), executor).map(new Serializable(op) {

            public final Object apply(TraversableOnce x$6)
            {
                return x$6.reduceLeft(op$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((TraversableOnce)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function2 op$1;

            public 
            {
                this.op$1 = op$1;
                super();
            }
        }
, executor);
    }

    public Future traverse(TraversableOnce in, Function1 fn, CanBuildFrom cbf, ExecutionContext executor)
    {
        return ((Future)in.foldLeft(Promise$.MODULE$.successful(cbf.apply(in)).future(), new Serializable(fn, executor) {

            public final Future apply(Future fr, Object a)
            {
                Future fb = (Future)fn$1.apply(a);
                return fr.flatMap(new Serializable(fb) {

                    public final Future apply(Builder r)
                    {
                        return fb$1.map(new Serializable(r) {

                            public final Builder apply(Object b)
                            {
                                return r$2.$plus$eq(b);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return apply(v1);
                            }

                            public static final long serialVersionUID = 0L;
                            private final Builder r$2;

                        public 
                        {
                            this.r$2 = r$2;
                            super();
                        }
                        }
, $outer._fld4);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Builder)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.traverse._cls1 $outer;
                    private final Future fb$1;

                    public 
                    {
                        if(anonfun.traverse._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.traverse._cls1.this;
                            this.fb$1 = fb$1;
                            super();
                            return;
                        }
                    }
                }
, executor$4);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Future)v1, v2);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 fn$1;
            public final ExecutionContext executor$4;

            public 
            {
                this.fn$1 = fn$1;
                this.executor$4 = executor$4;
                super();
            }
        }
)).map(new Serializable() {

            public final TraversableOnce apply(Builder x$7)
            {
                return (TraversableOnce)x$7.result();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Builder)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, executor);
    }

    private Future$()
    {
        MODULE$ = this;
        this;
        Predef$.MODULE$.Map();
        Predef$.MODULE$;
        Tuple2 atuple2[] = new Tuple2[9];
        atuple2;
        Class class1 = Boolean.TYPE;
        Predef$ predef$ = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2(class1, java/lang/Boolean);
        atuple2;
_L3:
        1;
        if(false) goto _L2; else goto _L1
_L1:
        break MISSING_BLOCK_LABEL_65;
_L2:
        Class class2;
        class2 = Byte.TYPE;
        Predef$ predef$1 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 2 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L3
        new Tuple2(class2, java/lang/Byte);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_79;
_L4:
        2;
        break MISSING_BLOCK_LABEL_94;
        Class class3;
        class3 = Character.TYPE;
        Predef$ predef$2 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 3 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L4
        new Tuple2(class3, java/lang/Character);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_108;
_L5:
        3;
        break MISSING_BLOCK_LABEL_123;
        Class class4;
        class4 = Short.TYPE;
        Predef$ predef$3 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 4 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L5
        new Tuple2(class4, java/lang/Short);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_137;
_L6:
        4;
        break MISSING_BLOCK_LABEL_152;
        Class class5;
        class5 = Integer.TYPE;
        Predef$ predef$4 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 5 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L6
        new Tuple2(class5, java/lang/Integer);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_166;
_L7:
        5;
        break MISSING_BLOCK_LABEL_181;
        Class class6;
        class6 = Long.TYPE;
        Predef$ predef$5 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 6 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L7
        new Tuple2(class6, java/lang/Long);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_196;
_L8:
        6;
        break MISSING_BLOCK_LABEL_211;
        Class class7;
        class7 = Float.TYPE;
        Predef$ predef$6 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 7 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L8
        new Tuple2(class7, java/lang/Float);
        JVM INSTR aastore ;
        JVM INSTR dup ;
          goto _L9
_L11:
        7;
          goto _L10
_L9:
        Class class8;
        class8 = Double.TYPE;
        Predef$ predef$7 = Predef$.MODULE$;
          goto _L11
_L10:
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(class8, java/lang/Double);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        8;
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(Predef$.MODULE$.any2ArrowAssoc(BoxedUnit.TYPE), scala/runtime/BoxedUnit);
        JVM INSTR aastore ;
        (Object[]);
        wrapRefArray();
        apply();
        (Map);
        toBoxed;
    }

    public static final Future$ MODULE$;
    private final Map toBoxed;

    static 
    {
        new Future$();
    }

    // Unreferenced inner class scala/concurrent/Future$$anonfun$map$1

/* anonymous class */
    public class anonfun.map._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$6)
        {
            if(!(x0$6 instanceof Success)) goto _L2; else goto _L1
_L1:
            Promise promise;
            Success success = (Success)x0$6;
            promise = p$3.success(f$3.apply(success.value()));
              goto _L3
_L2:
            if(!(x0$6 instanceof Failure)) goto _L5; else goto _L4
_L4:
            Failure failure = (Failure)x0$6;
            promise = p$3.complete(failure);
_L3:
            promise;
              goto _L6
_L5:
            Object obj = new MatchError(x0$6);
            Option option;
            option = NonFatal$.MODULE$.unapply(((Throwable) (obj)));
            if(!option.isEmpty())
                break MISSING_BLOCK_LABEL_123;
            break MISSING_BLOCK_LABEL_120;
            obj;
            option = NonFatal$.MODULE$.unapply(((Throwable) (obj)));
            if(!option.isEmpty())
                break MISSING_BLOCK_LABEL_123;
            throw obj;
            p$3.failure((Throwable)option.get());
_L6:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$3;
        private final Function1 f$3;

            public 
            {
                this.p$3 = p$3;
                this.f$3 = f$3;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$zip$1

/* anonymous class */
    public class anonfun.zip._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$13)
        {
label0:
            {
                Object obj;
                if(x0$13 instanceof Failure)
                {
                    Failure failure = (Failure)x0$13;
                    obj = p$9.complete(failure);
                } else
                {
                    if(!(x0$13 instanceof Success))
                        break label0;
                    Success success = (Success)x0$13;
                    that$1.onSuccess(new Serializable(success) {

                        public final Object applyOrElse(Object x1, Function1 default)
                        {
    public class anonfun.zip._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$13)
        {
label0:
            {
                Object obj;
                if(x0$13 instanceof Failure)
                {
                    Failure failure = (Failure)x0$13;
                    obj = p$9.complete(failure);
                } else
                {
                    if(!(x0$13 instanceof Success))
                        break label0;
                    Success success = (Success)x0$13;
                    that$1.onSuccess(new Serializable(success)                             return $outer._fld9.success(new Tuple2(x2$1.value(), x1));
                        }

                        public final boolean isDefinedAt(Object x1)
                        {
                            return true;
                        }

                        public static final long serialVersionUID = 0L;
                        private final anonfun.zip._cls1 $outer;
                        private final Success x2$1;

                    public 
                    {
                        if(anonfun.zip._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.zip._cls1.this;
                            this.x2$1 = x2$1;
                            super();
                            return;
                        }
                    }
                    }
, Future.class.scala$concurrent$Future$$internalExecutor($outer));
                    that$1.onFailure(new Serializable() {

                        public final Object applyOrElse(Throwable x2, Function1 default)
                        {
                            return $outer._fld9.failure(x2);
                        }

                        public final boolean isDefinedAt(Throwable x2)
                        {
                            return true;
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
                        private final anonfun.zip._cls1 $outer;

                    public 
                    {
                        if(anonfun.zip._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.zip._cls1.this;
                            super();
                            return;
                        }
                    }
                    }
, Future.class.scala$concurrent$Future$$internalExecutor($outer));
                    obj = BoxedUnit.UNIT;
                }
                return obj;
            }
            throw new MatchError(x0$13);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Future $outer;
        public final Promise p$9;
        private final Future that$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$9 = p$9;
                    this.that$1 = that$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$mapTo$1

/* anonymous class */
    public class anonfun.mapTo._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$15)
        {
label0:
            {
                Promise promise;
                if(x0$15 instanceof Failure)
                {
                    Failure failure = (Failure)x0$15;
                    promise = p$11.complete(failure);
                } else
                {
                    if(!(x0$15 instanceof Success))
                        break label0;
                    Success success = (Success)x0$15;
                    promise = p$11.complete(liftedTree1$1(success));
                }
                return promise;
            }
            throw new MatchError(x0$15);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        private final Try liftedTree1$1(Success x2$2)
        {
            new Success(Future.class.boxedType$1($outer, tag$1.runtimeClass()).cast(x2$2.value()));
              goto _L1
            ClassCastException classcastexception;
            classcastexception;
            new Failure(classcastexception);
_L1:
            return;
        }

        public static final long serialVersionUID = 0L;
        private final Future $outer;
        private final Promise p$11;
        private final ClassTag tag$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$11 = p$11;
                    this.tag$1 = tag$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$failed$1

/* anonymous class */
    public class anonfun.failed._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$3)
        {
label0:
            {
                Promise promise;
                if(x0$3 instanceof Failure)
                {
                    Failure failure = (Failure)x0$3;
                    promise = p$1.success(failure.exception());
                } else
                {
                    if(!(x0$3 instanceof Success))
                        break label0;
                    promise = p$1.failure(new NoSuchElementException("Future.failed not completed with a throwable."));
                }
                return promise;
            }
            throw new MatchError(x0$3);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$1;

            public 
            {
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$filter$1

/* anonymous class */
    public class anonfun.filter._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$9)
        {
            Success success;
            Promise promise;
            if(x0$9 instanceof Failure)
            {
                Failure failure = (Failure)x0$9;
                promise = p$5.complete(failure);
                break MISSING_BLOCK_LABEL_146;
            }
            if(!(x0$9 instanceof Success))
                break MISSING_BLOCK_LABEL_95;
            success = (Success)x0$9;
            promise = BoxesRunTime.unboxToBoolean(pred$1.apply(success.value())) ? p$5.success(success.value()) : p$5.failure(new NoSuchElementException("Future.filter predicate is not satisfied"));
            break MISSING_BLOCK_LABEL_146;
            throw new MatchError(x0$9);
            Exception exception;
            exception;
            Option option = NonFatal$.MODULE$.unapply(exception);
            if(option.isEmpty())
                throw exception;
            promise = p$5.failure((Throwable)option.get());
            return promise;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$5;
        private final Function1 pred$1;

            public 
            {
                this.p$5 = p$5;
                this.pred$1 = pred$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$foreach$1

/* anonymous class */
    public class anonfun.foreach._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$4)
        {
            Object obj;
            if(x0$4 instanceof Success)
            {
                Success success = (Success)x0$4;
                obj = f$1.apply(success.value());
            } else
            {
                obj = BoxedUnit.UNIT;
            }
            return obj;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$flatMap$1

/* anonymous class */
    public class anonfun.flatMap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$7)
        {
            Success success;
            Object obj;
            if(x0$7 instanceof Failure)
            {
                Failure failure = (Failure)x0$7;
                obj = p$4.complete(failure);
                break MISSING_BLOCK_LABEL_132;
            }
            if(!(x0$7 instanceof Success))
                break MISSING_BLOCK_LABEL_81;
            success = (Success)x0$7;
            ((Future)f$4.apply(success.value())).onComplete(new Serializable() {

                public final Promise apply(Try x0$8)
                {
label0:
                    {
    public class anonfun.flatMap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$7)
        {
            Success success;
            Object obj;
            if(x0$7 instanceof Failure)
            {
                Failure failure = (Failure)x0$7;
                obj = p$4.complete(failure);
                break MISSING_BLOCK_LABEL_132;
            }
            if(!(x0$7 instanceof Success))
                break MISSING_BLOCK_LABEL_81;
            success = (Success)x0$7;
            ((Future)f$4.apply(success.value())).onComplete(new Serializable()                         Promise promise;
                        if(x0$8 instanceof Failure)
                        {
                            Failure failure1 = (Failure)x0$8;
                            promise = $outer._fld4.complete(failure1);
                        } else
                        {
                            if(!(x0$8 instanceof Success))
                                break label0;
                            Success success1 = (Success)x0$8;
                            promise = $outer._fld4.success(success1.value());
                        }
                        return promise;
                    }
                    throw new MatchError(x0$8);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Try)v1);
                }

                public static final long serialVersionUID = 0L;
                private final anonfun.flatMap._cls1 $outer;

                    public 
                    {
                        if(anonfun.flatMap._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.flatMap._cls1.this;
                            super();
                            return;
                        }
                    }
            }
, Future.class.scala$concurrent$Future$$internalExecutor($outer));
            obj = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_132;
            throw new MatchError(x0$7);
            Exception exception;
            exception;
            Option option = NonFatal$.MODULE$.unapply(exception);
            if(option.isEmpty())
                throw exception;
            obj = p$4.failure((Throwable)option.get());
            return obj;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Future $outer;
        public final Promise p$4;
        private final Function1 f$4;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$4 = p$4;
                    this.f$4 = f$4;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$collect$1

/* anonymous class */
    public class anonfun.collect._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$10)
        {
            Success success;
            Promise promise;
            if(x0$10 instanceof Failure)
            {
                Failure failure = (Failure)x0$10;
                promise = p$6.complete(failure);
                break MISSING_BLOCK_LABEL_172;
            }
            if(!(x0$10 instanceof Success))
                break MISSING_BLOCK_LABEL_121;
            success = (Success)x0$10;
            promise = pf$2.isDefinedAt(success.value()) ? p$6.success(pf$2.apply(success.value())) : p$6.failure(new NoSuchElementException((new StringBuilder()).append("Future.collect partial function is not defined at: ").append(success.value()).toString()));
            break MISSING_BLOCK_LABEL_172;
            throw new MatchError(x0$10);
            Exception exception;
            exception;
            Option option = NonFatal$.MODULE$.unapply(exception);
            if(option.isEmpty())
                throw exception;
            promise = p$6.failure((Throwable)option.get());
            return promise;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$6;
        private final PartialFunction pf$2;

            public 
            {
                this.p$6 = p$6;
                this.pf$2 = pf$2;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$recover$1

/* anonymous class */
    public class anonfun.recover._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$11)
        {
            return p$7.complete(x0$11.recover(pf$3));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$7;
        private final PartialFunction pf$3;

            public 
            {
                this.p$7 = p$7;
                this.pf$3 = pf$3;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$andThen$1

/* anonymous class */
    public class anonfun.andThen._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$16)
        {
            Try try1 = x0$16;
            p$12.complete(x0$16);
            return pf$5.isDefinedAt(x0$16) ? pf$5.apply(x0$16) : BoxedUnit.UNIT;
            Exception exception;
            exception;
            p$12.complete(try1);
            throw exception;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$12;
        private final PartialFunction pf$5;

            public 
            {
                this.p$12 = p$12;
                this.pf$5 = pf$5;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$onSuccess$1

/* anonymous class */
    public class anonfun.onSuccess._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$1)
        {
            Object obj;
label0:
            {
                if(x0$1 instanceof Success)
                {
                    Success success = (Success)x0$1;
                    if(pf$1.isDefinedAt(success.value()))
                    {
                        obj = pf$1.apply(success.value());
                        break label0;
                    }
                }
                obj = BoxedUnit.UNIT;
            }
            return obj;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final PartialFunction pf$1;

            public 
            {
                this.pf$1 = pf$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$onFailure$1

/* anonymous class */
    public class anonfun.onFailure._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Try x0$2)
        {
            Object obj;
label0:
            {
                if(x0$2 instanceof Failure)
                {
                    Failure failure = (Failure)x0$2;
                    if(NonFatal$.MODULE$.apply(failure.exception()) && callback$1.isDefinedAt(failure.exception()))
                    {
                        obj = callback$1.apply(failure.exception());
                        break label0;
                    }
                }
                obj = BoxedUnit.UNIT;
            }
            return obj;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final PartialFunction callback$1;

            public 
            {
                this.callback$1 = callback$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$transform$1

/* anonymous class */
    public class anonfun.transform._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$5)
        {
            if(!(x0$5 instanceof Failure)) goto _L2; else goto _L1
_L1:
            Promise promise;
            Failure failure = (Failure)x0$5;
            promise = p$2.failure((Throwable)f$2.apply(failure.exception()));
              goto _L3
_L2:
            if(!(x0$5 instanceof Success)) goto _L5; else goto _L4
_L4:
            Success success = (Success)x0$5;
            promise = p$2.success(s$1.apply(success.value()));
_L3:
            promise;
              goto _L6
_L5:
            Object obj = new MatchError(x0$5);
            Option option;
            option = NonFatal$.MODULE$.unapply(((Throwable) (obj)));
            if(!option.isEmpty())
                break MISSING_BLOCK_LABEL_138;
            break MISSING_BLOCK_LABEL_135;
            obj;
            option = NonFatal$.MODULE$.unapply(((Throwable) (obj)));
            if(!option.isEmpty())
                break MISSING_BLOCK_LABEL_138;
            throw obj;
            p$2.failure((Throwable)option.get());
_L6:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$2;
        private final Function1 s$1;
        private final Function1 f$2;

            public 
            {
                this.p$2 = p$2;
                this.s$1 = s$1;
                this.f$2 = f$2;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$fallbackTo$1

/* anonymous class */
    public class anonfun.fallbackTo._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$14)
        {
            Promise promise;
            if(x0$14 instanceof Success)
            {
                Success success = (Success)x0$14;
                promise = p$10.complete(success);
            } else
            {
                promise = p$10.completeWith(that$2);
            }
            return promise;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$10;
        private final Future that$2;

            public 
            {
                this.p$10 = p$10;
                this.that$2 = that$2;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$recoverWith$1

/* anonymous class */
    public class anonfun.recoverWith._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x0$12)
        {
            Failure failure;
            if(!(x0$12 instanceof Failure))
                break MISSING_BLOCK_LABEL_56;
            failure = (Failure)x0$12;
            if(!pf$4.isDefinedAt(failure.exception()))
                break MISSING_BLOCK_LABEL_56;
            promise = p$8.completeWith((Future)pf$4.apply(failure.exception()));
            break MISSING_BLOCK_LABEL_110;
            Promise promise;
            promise = p$8.complete(x0$12);
            break MISSING_BLOCK_LABEL_110;
            Exception exception;
            exception;
            Option option = NonFatal$.MODULE$.unapply(exception);
            if(option.isEmpty())
                throw exception;
            promise = p$8.failure((Throwable)option.get());
            return promise;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise p$8;
        private final PartialFunction pf$4;

            public 
            {
                this.p$8 = p$8;
                this.pf$4 = pf$4;
                super();
            }
    }

}

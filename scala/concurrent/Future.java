// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Future.scala

package scala.concurrent;

import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import scala.*;
import scala.collection.TraversableOnce;
import scala.collection.immutable.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag;
import scala.runtime.*;
import scala.util.*;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.concurrent:
//            Awaitable, ExecutionContext, OnCompleteRunnable, BlockContext, 
//            BlockContext$, CanAwait, Future$, Promise

public interface Future
    extends Awaitable
{
    public static class InternalCallbackExecutor.
        implements ExecutionContext, Executor
    {
        public static class InternalCallbackExecutor.Batch
            implements Runnable, BlockContext
        {

            public List initial()
            {
                return initial;
            }

            public void run()
            {
                Predef$.MODULE$.require(InternalCallbackExecutor..MODULE.._tasksLocal().get() == null);
                BlockContext prevBlockContext = BlockContext$.MODULE$.current();
                BlockContext$.MODULE$.withBlockContext(this, new Serializable(prevBlockContext) {

                    public final void apply()
                    {
                        apply$mcV$sp();
                    }

                    public void apply$mcV$sp()
                    {
                        $outer.parentBlockContext = prevBlockContext$1;
                        processBatch$1($outer.initial());
                        InternalCallbackExecutor..MODULE.._tasksLocal().remove();
                        $outer.parentBlockContext = null;
                        return;
                        Exception exception;
                        exception;
                        InternalCallbackExecutor..MODULE.._tasksLocal().remove();
                        $outer.parentBlockContext = null;
                        throw exception;
                    }

                    public final volatile Object apply()
                    {
                        apply();
                        return BoxedUnit.UNIT;
                    }

                    private final void processBatch$1(List batch)
                    {
_L4:
                        Nil$.MODULE$;
                        if(Nil$.MODULE$ != null)
                            break MISSING_BLOCK_LABEL_15;
                        JVM INSTR pop ;
                        if(batch != null)
                            break MISSING_BLOCK_LABEL_23;
                        break MISSING_BLOCK_LABEL_22;
                        batch;
                        equals();
                        JVM INSTR ifeq 23;
                           goto _L1 _L2
_L1:
                        break MISSING_BLOCK_LABEL_22;
_L2:
                        break MISSING_BLOCK_LABEL_23;
                        return;
                        scala.collection.immutable..colon.colon colon;
                        if(!(batch instanceof scala.collection.immutable..colon.colon))
                            break; /* Loop/switch isn't completed */
                        colon = (scala.collection.immutable..colon.colon)batch;
                        InternalCallbackExecutor..MODULE.._tasksLocal().set(colon.tl$1());
                        ((Runnable)colon.hd$1()).run();
                        batch = (List)InternalCallbackExecutor..MODULE.._tasksLocal().get();
                        if(true) goto _L4; else goto _L3
_L3:
                        throw new MatchError(batch);
                        Exception exception;
                        exception;
                        List remaining = (List)InternalCallbackExecutor..MODULE.._tasksLocal().get();
                        InternalCallbackExecutor..MODULE.._tasksLocal().set(Nil$.MODULE$);
                        InternalCallbackExecutor..MODULE..unbatchedExecute(new InternalCallbackExecutor.Batch(remaining));
                        throw exception;
                    }

                    public static final long serialVersionUID = 0L;
                    private final InternalCallbackExecutor.Batch $outer;
                    private final BlockContext prevBlockContext$1;

                    public 
                    {
                        if(InternalCallbackExecutor.Batch.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = InternalCallbackExecutor.Batch.this;
                            this.prevBlockContext$1 = prevBlockContext$1;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Object blockOn(Function0 thunk, CanAwait permission)
            {
                List tasks = (List)InternalCallbackExecutor..MODULE.._tasksLocal().get();
                InternalCallbackExecutor..MODULE.._tasksLocal().set(Nil$.MODULE$);
                if(tasks != null && tasks.nonEmpty())
                    InternalCallbackExecutor..MODULE..unbatchedExecute(new InternalCallbackExecutor.Batch(tasks));
                Predef$.MODULE$.require(scala$concurrent$Future$InternalCallbackExecutor$Batch$$parentBlockContext != null);
                return scala$concurrent$Future$InternalCallbackExecutor$Batch$$parentBlockContext.blockOn(thunk, permission);
            }

            private final List initial;
            public BlockContext scala$concurrent$Future$InternalCallbackExecutor$Batch$$parentBlockContext;

            public InternalCallbackExecutor.Batch(List initial)
            {
                this.initial = initial;
                super();
            }
        }


        public ExecutionContext prepare()
        {
            return ExecutionContext.class.prepare(this);
        }

        public void reportFailure(Throwable t)
        {
            throw new IllegalStateException("problem in scala.concurrent internal callback", t);
        }

        public ThreadLocal scala$concurrent$Future$InternalCallbackExecutor$$_tasksLocal()
        {
            return scala$concurrent$Future$InternalCallbackExecutor$$_tasksLocal;
        }

        public void execute(Runnable runnable)
        {
            if(runnable instanceof OnCompleteRunnable)
            {
                List list = (List)scala$concurrent$Future$InternalCallbackExecutor$$_tasksLocal().get();
                if(list == null)
                    scala$concurrent$Future$InternalCallbackExecutor$$unbatchedExecute(new InternalCallbackExecutor.Batch(List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Runnable[] {
                        runnable
                    })))));
                else
                    scala$concurrent$Future$InternalCallbackExecutor$$_tasksLocal().set(list.$colon$colon(runnable));
            } else
            {
                scala$concurrent$Future$InternalCallbackExecutor$$unbatchedExecute(runnable);
            }
        }

        public void scala$concurrent$Future$InternalCallbackExecutor$$unbatchedExecute(Runnable r)
        {
            r.run();
        }

        public static final InternalCallbackExecutor. MODULE$ = this;
        private final ThreadLocal scala$concurrent$Future$InternalCallbackExecutor$$_tasksLocal = new ThreadLocal();

        static 
        {
            new InternalCallbackExecutor.();
        }

        public InternalCallbackExecutor.()
        {
            ExecutionContext.class.$init$(this);
        }
    }


    public abstract void onSuccess(PartialFunction partialfunction, ExecutionContext executioncontext);

    public abstract void onFailure(PartialFunction partialfunction, ExecutionContext executioncontext);

    public abstract void onComplete(Function1 function1, ExecutionContext executioncontext);

    public abstract boolean isCompleted();

    public abstract Option value();

    public abstract Future failed();

    public abstract void foreach(Function1 function1, ExecutionContext executioncontext);

    public abstract Future transform(Function1 function1, Function1 function1_1, ExecutionContext executioncontext);

    public abstract Future map(Function1 function1, ExecutionContext executioncontext);

    public abstract Future flatMap(Function1 function1, ExecutionContext executioncontext);

    public abstract Future filter(Function1 function1, ExecutionContext executioncontext);

    public abstract Future withFilter(Function1 function1, ExecutionContext executioncontext);

    public abstract Future collect(PartialFunction partialfunction, ExecutionContext executioncontext);

    public abstract Future recover(PartialFunction partialfunction, ExecutionContext executioncontext);

    public abstract Future recoverWith(PartialFunction partialfunction, ExecutionContext executioncontext);

    public abstract Future zip(Future future);

    public abstract Future fallbackTo(Future future);

    public abstract Future mapTo(ClassTag classtag);

    public abstract Future andThen(PartialFunction partialfunction, ExecutionContext executioncontext);

    // Unreferenced inner class scala/concurrent/Future$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$map$1

/* anonymous class */
    public class .anonfun.map._cls1 extends AbstractFunction1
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
    public class .anonfun.zip._cls1 extends AbstractFunction1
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
    public class .anonfun.zip._cls1 extends AbstractFunction1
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
                        private final .anonfun.zip._cls1 $outer;
                        private final Success x2$1;

                    public 
                    {
                        if(.anonfun.zip._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.zip._cls1.this;
                            this.x2$1 = x2$1;
                            super();
                            return;
                        }
                    }
                    }
, class.scala.concurrent.Future..internalExecutor($outer));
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
                        private final .anonfun.zip._cls1 $outer;

                    public 
                    {
                        if(.anonfun.zip._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.zip._cls1.this;
                            super();
                            return;
                        }
                    }
                    }
, class.scala.concurrent.Future..internalExecutor($outer));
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
                if(Future.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Future.this;
                    this.p$9 = p$9;
                    this.that$1 = that$1;
                    super();
                    return;
                }
            }

        private class class
        {

            public static ExecutionContext scala$concurrent$Future$$internalExecutor(Future $this)
            {
                return InternalCallbackExecutor..MODULE.;
            }

            public static void onSuccess(Future $this, PartialFunction pf, ExecutionContext executor)
            {
                $this.onComplete($this. new Serializable(pf) {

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
, executor);
            }

            public static void onFailure(Future $this, PartialFunction callback, ExecutionContext executor)
            {
                $this.onComplete($this. new Serializable(callback) {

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
, executor);
            }

            public static Future failed(Future $this)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p) {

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
, scala$concurrent$Future$$internalExecutor($this));
                return p.future();
            }

            public static void foreach(Future $this, Function1 f, ExecutionContext executor)
            {
                $this.onComplete($this. new Serializable(f) {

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
, executor);
            }

            public static Future transform(Future $this, Function1 s, Function1 f, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, s, f) {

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
, executor);
                return p.future();
            }

            public static Future map(Future $this, Function1 f, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, f)     public class .anonfun.map._cls1 extends AbstractFunction1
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
, executor);
                return p.future();
            }

            public static Future flatMap(Future $this, Function1 f, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, f) {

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
                                    Promise promise;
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
                            private final .anonfun.flatMap._cls1 $outer;

                    public 
                    {
                        if(.anonfun.flatMap._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.flatMap._cls1.this;
                            super();
                            return;
                        }
                    }
                        }
, class.scala.concurrent.Future..internalExecutor($outer));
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
                if(Future.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Future.this;
                    this.p$4 = p$4;
                    this.f$4 = f$4;
                    super();
                    return;
                }
            }
                }
, executor);
                return p.future();
            }

            public static Future filter(Future $this, Function1 pred, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, pred) {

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
, executor);
                return p.future();
            }

            public static final Future withFilter(Future $this, Function1 p, ExecutionContext executor)
            {
                return $this.filter(p, executor);
            }

            public static Future collect(Future $this, PartialFunction pf, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, pf) {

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
, executor);
                return p.future();
            }

            public static Future recover(Future $this, PartialFunction pf, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, pf) {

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
, executor);
                return p.future();
            }

            public static Future recoverWith(Future $this, PartialFunction pf, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, pf) {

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
, executor);
                return p.future();
            }

            public static Future zip(Future $this, Future that)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new .anonfun.zip._cls1(p, that), scala$concurrent$Future$$internalExecutor($this));
                return p.future();
            }

            public static Future fallbackTo(Future $this, Future that)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, that) {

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
, scala$concurrent$Future$$internalExecutor($this));
                return p.future();
            }

            public static Future mapTo(Future $this, ClassTag tag)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, tag) {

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
                        new Success(class.boxedType._mth1($outer, tag$1.runtimeClass()).cast(x2$2.value()));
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
                if(Future.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Future.this;
                    this.p$11 = p$11;
                    this.tag$1 = tag$1;
                    super();
                    return;
                }
            }
                }
, scala$concurrent$Future$$internalExecutor($this));
                return p.future();
            }

            public static Future andThen(Future $this, PartialFunction pf, ExecutionContext executor)
            {
                Promise p = Promise$.MODULE$.apply();
                $this.onComplete($this. new Serializable(p, pf) {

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
, executor);
                return p.future();
            }

            public static final Class boxedType$1(Future $this, Class c)
            {
                return c.isPrimitive() ? (Class)Future$.MODULE$.toBoxed().apply(c) : c;
            }

            public static void $init$(Future future)
            {
            }
        }

    }


    // Unreferenced inner class scala/concurrent/Future$$anonfun$find$1

/* anonymous class */
    public static class .anonfun.find._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$fold$1

/* anonymous class */
    public static class .anonfun.fold._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$reduce$1

/* anonymous class */
    public static class .anonfun.reduce._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$sequence$1

/* anonymous class */
    public static class .anonfun.sequence._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Future apply(Future fr, Object fa)
        {
            return fr.flatMap(new Serializable(fa) {

                public final Future apply(Builder r)
                {
    public static class .anonfun.sequence._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Future apply(Future fr, Object fa)
        {
            return fr.flatMap(new Serializable(fa)                     return ((Future)fa$1).map(new Serializable(r) {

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
                private final .anonfun.sequence._cls1 $outer;
                private final Object fa$1;

                    public 
                    {
                        if(.anonfun.sequence._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.sequence._cls1.this;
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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$sequence$2

/* anonymous class */
    public static class .anonfun.sequence._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$traverse$1

/* anonymous class */
    public static class .anonfun.traverse._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Future apply(Future fr, Object a)
        {
            Future fb = (Future)fn$1.apply(a);
            return fr.flatMap(fb. new Serializable() {

                public final Future apply(Builder r)
                {
    public static class .anonfun.traverse._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Future apply(Future fr, Object a)
        {
            Future fb = (Future)fn$1.apply(a);
            return fr.flatMap(fb. new Serializable()                     return fb$1.map(new Serializable(r) {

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
                private final .anonfun.traverse._cls1 $outer;
                private final Future fb$1;

                    public 
                    {
                        if(.anonfun.traverse._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.traverse._cls1.this;
                            this.fb$1 = Future.this;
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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$traverse$2

/* anonymous class */
    public static class .anonfun.traverse._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/concurrent/Future$$anonfun$firstCompletedOf$1

/* anonymous class */
    public static class .anonfun.firstCompletedOf._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}

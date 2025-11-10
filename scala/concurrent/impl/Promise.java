// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Promise.scala

package scala.concurrent.impl;

import java.util.concurrent.TimeoutException;
import scala.Function1;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Some;
import scala.collection.IterableLike;
import scala.collection.SeqLike;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.StringBuilder;
import scala.concurrent.Awaitable;
import scala.concurrent.CanAwait;
import scala.concurrent.ExecutionContext;
import scala.concurrent.Future;
import scala.concurrent.duration.Deadline;
import scala.concurrent.duration.Duration;
import scala.concurrent.duration.Duration$;
import scala.concurrent.duration.FiniteDuration;
import scala.math.Ordered;
import scala.reflect.ClassTag;
import scala.util.Failure;
import scala.util.Success;
import scala.util.Try;

// Referenced classes of package scala.concurrent.impl:
//            CallbackRunnable, Promise$, AbstractPromise

public interface Promise
    extends scala.concurrent.Promise, Future
{
    public static class KeptPromise
        implements Promise
    {
        private class class
        {

            public static Promise future(Promise $this)
            {
                return $this;
            }

            public static void $init$(Promise promise)
            {
            }
        }


        public Promise future()
        {
            return class.future(this);
        }

        public void onSuccess(PartialFunction pf, ExecutionContext executor)
        {
            scala.concurrent.Future.class.onSuccess(this, pf, executor);
        }

        public void onFailure(PartialFunction callback, ExecutionContext executor)
        {
            scala.concurrent.Future.class.onFailure(this, callback, executor);
        }

        public Future failed()
        {
            return scala.concurrent.Future.class.failed(this);
        }

        public void foreach(Function1 f, ExecutionContext executor)
        {
            scala.concurrent.Future.class.foreach(this, f, executor);
        }

        public Future transform(Function1 s, Function1 f, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.transform(this, s, f, executor);
        }

        public Future map(Function1 f, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.map(this, f, executor);
        }

        public Future flatMap(Function1 f, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.flatMap(this, f, executor);
        }

        public Future filter(Function1 pred, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.filter(this, pred, executor);
        }

        public final Future withFilter(Function1 p, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.withFilter(this, p, executor);
        }

        public Future collect(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.collect(this, pf, executor);
        }

        public Future recover(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.recover(this, pf, executor);
        }

        public Future recoverWith(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.recoverWith(this, pf, executor);
        }

        public Future zip(Future that)
        {
            return scala.concurrent.Future.class.zip(this, that);
        }

        public Future fallbackTo(Future that)
        {
            return scala.concurrent.Future.class.fallbackTo(this, that);
        }

        public Future mapTo(ClassTag tag)
        {
            return scala.concurrent.Future.class.mapTo(this, tag);
        }

        public Future andThen(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.andThen(this, pf, executor);
        }

        public scala.concurrent.Promise complete(Try result)
        {
            return scala.concurrent.class.complete(this, result);
        }

        public final scala.concurrent.Promise completeWith(Future other)
        {
            return scala.concurrent.class.completeWith(this, other);
        }

        public final scala.concurrent.Promise tryCompleteWith(Future other)
        {
            return scala.concurrent.class.tryCompleteWith(this, other);
        }

        public scala.concurrent.Promise success(Object v)
        {
            return scala.concurrent.class.success(this, v);
        }

        public boolean trySuccess(Object value)
        {
            return scala.concurrent.class.trySuccess(this, value);
        }

        public scala.concurrent.Promise failure(Throwable t)
        {
            return scala.concurrent.class.failure(this, t);
        }

        public boolean tryFailure(Throwable t)
        {
            return scala.concurrent.class.tryFailure(this, t);
        }

        public Some value()
        {
            return value;
        }

        public boolean isCompleted()
        {
            return true;
        }

        public boolean tryComplete(Try value)
        {
            return false;
        }

        public void onComplete(Function1 func, ExecutionContext executor)
        {
            Try completedAs = (Try)value().get();
            ExecutionContext preparedEC = executor.prepare();
            (new CallbackRunnable(preparedEC, func)).executeWithValue(completedAs);
        }

        public KeptPromise ready(Duration atMost, CanAwait permit)
        {
            return this;
        }

        public Object result(Duration atMost, CanAwait permit)
        {
            return ((Try)value().get()).get();
        }

        public volatile Future future()
        {
            return future();
        }

        public volatile Awaitable ready(Duration atMost, CanAwait permit)
        {
            return ready(atMost, permit);
        }

        public volatile Option value()
        {
            return value();
        }

        private final Some value;

        public KeptPromise(Try suppliedValue)
        {
            scala.concurrent.class..init.(this);
            scala.concurrent.Future.class.$init$(this);
            class..init.(this);
            value = new Some(Promise$.MODULE$.scala$concurrent$impl$Promise$$resolveTry(suppliedValue));
        }
    }

    public static class DefaultPromise extends AbstractPromise
        implements Promise
    {

        public Promise future()
        {
            return class.future(this);
        }

        public void onSuccess(PartialFunction pf, ExecutionContext executor)
        {
            scala.concurrent.Future.class.onSuccess(this, pf, executor);
        }

        public void onFailure(PartialFunction callback, ExecutionContext executor)
        {
            scala.concurrent.Future.class.onFailure(this, callback, executor);
        }

        public Future failed()
        {
            return scala.concurrent.Future.class.failed(this);
        }

        public void foreach(Function1 f, ExecutionContext executor)
        {
            scala.concurrent.Future.class.foreach(this, f, executor);
        }

        public Future transform(Function1 s, Function1 f, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.transform(this, s, f, executor);
        }

        public Future map(Function1 f, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.map(this, f, executor);
        }

        public Future flatMap(Function1 f, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.flatMap(this, f, executor);
        }

        public Future filter(Function1 pred, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.filter(this, pred, executor);
        }

        public final Future withFilter(Function1 p, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.withFilter(this, p, executor);
        }

        public Future collect(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.collect(this, pf, executor);
        }

        public Future recover(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.recover(this, pf, executor);
        }

        public Future recoverWith(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.recoverWith(this, pf, executor);
        }

        public Future zip(Future that)
        {
            return scala.concurrent.Future.class.zip(this, that);
        }

        public Future fallbackTo(Future that)
        {
            return scala.concurrent.Future.class.fallbackTo(this, that);
        }

        public Future mapTo(ClassTag tag)
        {
            return scala.concurrent.Future.class.mapTo(this, tag);
        }

        public Future andThen(PartialFunction pf, ExecutionContext executor)
        {
            return scala.concurrent.Future.class.andThen(this, pf, executor);
        }

        public scala.concurrent.Promise complete(Try result)
        {
            return scala.concurrent.class.complete(this, result);
        }

        public final scala.concurrent.Promise completeWith(Future other)
        {
            return scala.concurrent.class.completeWith(this, other);
        }

        public final scala.concurrent.Promise tryCompleteWith(Future other)
        {
            return scala.concurrent.class.tryCompleteWith(this, other);
        }

        public scala.concurrent.Promise success(Object v)
        {
            return scala.concurrent.class.success(this, v);
        }

        public boolean trySuccess(Object value)
        {
            return scala.concurrent.class.trySuccess(this, value);
        }

        public scala.concurrent.Promise failure(Throwable t)
        {
            return scala.concurrent.class.failure(this, t);
        }

        public boolean tryFailure(Throwable t)
        {
            return scala.concurrent.class.tryFailure(this, t);
        }

        public final boolean tryAwait(Duration atMost)
        {
            scala.concurrent.duration.Duration.Infinite infinite;
            if(atMost == Duration$.MODULE$.Undefined())
                throw new IllegalArgumentException("cannot wait for Undefined period");
            infinite = Duration$.MODULE$.Inf();
            infinite;
            if(infinite != null)
                break MISSING_BLOCK_LABEL_38;
            JVM INSTR pop ;
            if(atMost != null)
                break MISSING_BLOCK_LABEL_53;
            break MISSING_BLOCK_LABEL_45;
            atMost;
            equals();
            JVM INSTR ifeq 53;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_45;
_L2:
            break MISSING_BLOCK_LABEL_53;
            boolean flag;
            flag = awaitUnbounded$1();
            break MISSING_BLOCK_LABEL_130;
            scala.concurrent.duration.Duration.Infinite infinite1 = Duration$.MODULE$.MinusInf();
            infinite1;
            if(infinite1 != null)
                break MISSING_BLOCK_LABEL_71;
            JVM INSTR pop ;
            if(atMost != null)
                break MISSING_BLOCK_LABEL_86;
            break MISSING_BLOCK_LABEL_78;
            atMost;
            equals();
            JVM INSTR ifeq 86;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_78;
_L4:
            break MISSING_BLOCK_LABEL_86;
            flag = isCompleted();
            break MISSING_BLOCK_LABEL_130;
            if(!(atMost instanceof FiniteDuration))
                break MISSING_BLOCK_LABEL_132;
            FiniteDuration finiteduration = (FiniteDuration)atMost;
            flag = finiteduration.$greater(Duration$.MODULE$.Zero()) ? awaitUnsafe$1(finiteduration.fromNow(), finiteduration) : isCompleted();
            return flag;
            throw new MatchError(atMost);
        }

        public DefaultPromise ready(Duration atMost, CanAwait permit)
            throws TimeoutException, InterruptedException
        {
            if(isCompleted() || tryAwait(atMost))
                return this;
            else
                throw new TimeoutException((new StringBuilder()).append("Futures timed out after [").append(atMost).append("]").toString());
        }

        public Object result(Duration atMost, CanAwait permit)
            throws Exception
        {
            Try try1 = (Try)ready(atMost, permit).value().get();
            if(try1 instanceof Failure)
            {
                Failure failure1 = (Failure)try1;
                throw failure1.exception();
            }
            if(try1 instanceof Success)
            {
                Success success1 = (Success)try1;
                return success1.value();
            } else
            {
                throw new MatchError(try1);
            }
        }

        public Option value()
        {
            Object obj = getState();
            Object obj1;
            if(obj instanceof Try)
            {
                Try try1 = (Try)obj;
                obj1 = new Some(try1);
            } else
            {
                obj1 = None$.MODULE$;
            }
            return ((Option) (obj1));
        }

        public boolean isCompleted()
        {
            Object obj = getState();
            boolean flag;
            if(obj instanceof Try)
                flag = true;
            else
                flag = false;
            return flag;
        }

        public boolean tryComplete(Try value)
        {
            Try resolved = Promise$.MODULE$.scala$concurrent$impl$Promise$$resolveTry(value);
            tryComplete$1(resolved);
            DefaultPromise defaultpromise1 = this;
            JVM INSTR monitorenter ;
            notifyAll();
            this;
            JVM INSTR monitorexit ;
            List list;
            list;
            if(list != null) goto _L2; else goto _L1
_L1:
            boolean flag = false;
              goto _L3
_L2:
            if(!list.isEmpty()) goto _L5; else goto _L4
_L4:
            flag = true;
              goto _L3
_L5:
            List these1 = list;
_L9:
            if(!these1.isEmpty()) goto _L7; else goto _L6
_L6:
            flag = true;
_L3:
            return flag;
_L7:
            ((CallbackRunnable)these1.head()).executeWithValue(resolved);
            these1 = (List)these1.tail();
            if(true) goto _L9; else goto _L8
_L8:
            Exception exception;
            exception;
            DefaultPromise defaultpromise = this;
            JVM INSTR monitorenter ;
            notifyAll();
            this;
            JVM INSTR monitorexit ;
            throw exception;
            defaultpromise;
            JVM INSTR monitorexit ;
            throw ;
            defaultpromise1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public void onComplete(Function1 func, ExecutionContext executor)
        {
            ExecutionContext preparedEC = executor.prepare();
            CallbackRunnable runnable = new CallbackRunnable(preparedEC, func);
            dispatchOrAddCallback$1(runnable);
        }

        public volatile Future future()
        {
            return future();
        }

        public volatile Awaitable ready(Duration atMost, CanAwait permit)
        {
            return ready(atMost, permit);
        }

        private final boolean awaitUnsafe$1(Deadline deadline, FiniteDuration nextWait)
        {
_L2:
            long ms;
            if(isCompleted() || !nextWait.$greater(Duration$.MODULE$.Zero()))
                break; /* Loop/switch isn't completed */
            ms = nextWait.toMillis();
            int ns = (int)(nextWait.toNanos() % 0xf4240L);
            DefaultPromise defaultpromise = this;
            JVM INSTR monitorenter ;
            if(!isCompleted())
                wait(ms, ns);
            this;
            JVM INSTR monitorexit ;
            nextWait = deadline.timeLeft();
            if(true) goto _L2; else goto _L1
_L1:
            return isCompleted();
            defaultpromise;
            JVM INSTR monitorexit ;
            throw ;
        }

        private final boolean awaitUnbounded$1()
        {
_L1:
            if(isCompleted())
                return true;
            DefaultPromise defaultpromise = this;
            JVM INSTR monitorenter ;
            if(!isCompleted())
                wait();
            this;
            JVM INSTR monitorexit ;
              goto _L1
            defaultpromise;
            JVM INSTR monitorexit ;
            throw ;
        }

        private final List tryComplete$1(Try v)
        {
            List list1;
label0:
            {
                do
                {
                    Object obj = getState();
                    if(!(obj instanceof List))
                        break;
                    List list = (List)obj;
                    if(updateState(list, v))
                    {
                        list1 = list;
                        break label0;
                    }
                } while(true);
                list1 = null;
            }
            return list1;
        }

        private final void dispatchOrAddCallback$1(CallbackRunnable runnable$1)
        {
            Object obj;
label0:
            {
                List list;
                do
                {
                    obj = getState();
                    if(obj instanceof Try)
                    {
                        Try try1 = (Try)obj;
                        runnable$1.executeWithValue(try1);
                        break;
                    }
                    if(!(obj instanceof List))
                        break label0;
                    list = (List)obj;
                } while(!updateState(list, list.$colon$colon(runnable$1)));
                return;
            }
            throw new MatchError(obj);
        }

        public DefaultPromise()
        {
            scala.concurrent.class..init.(this);
            scala.concurrent.Future.class.$init$(this);
            class..init.(this);
            updateState(null, Nil$.MODULE$);
        }
    }


    public abstract Promise future();
}

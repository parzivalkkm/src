// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessImpl.scala

package scala.sys.process;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import scala.Function0;
import scala.Function1;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.IterableLike;
import scala.collection.SeqLike;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.mutable.StringBuilder;
import scala.concurrent.SyncVar;
import scala.package$;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractPartialFunction;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.util.Either;
import scala.util.Left;
import scala.util.Left$;
import scala.util.Right;
import scala.util.Right$;

// Referenced classes of package scala.sys.process:
//            Process$, BasicIO$, processInternal$, ProcessBuilder, 
//            ProcessIO, Process

public interface ProcessImpl
{
    public class Spawn.
    {

        public Thread apply(Function0 f)
        {
            return apply(f, false);
        }

        public Thread apply(Function0 f, boolean daemon)
        {
            Thread thread = new Thread(this, f) {

                public void run()
                {
                    f$1.apply$mcV$sp();
                }

                private final Function0 f$1;

                public 
                {
                    this.f$1 = f$1;
                    super();
                }
            }
;
            thread.setDaemon(daemon);
            thread.start();
            return thread;
        }

        public Spawn.(Process$ $outer)
        {
        }
    }

    public class Future.
    {

        public Function0 apply(Function0 f)
        {
            SyncVar result = new SyncVar();
            Serializable serializable = new Serializable(this, f, result) {

                public final void apply()
                {
                    $outer._mth1(f$2, result$1);
                }

                public void apply$mcV$sp()
                {
                    $outer._mth1(f$2, result$1);
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final Future. $outer;
                public final Function0 f$2;
                public final SyncVar result$1;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        this.f$2 = f$2;
                        this.result$1 = result$1;
                        super();
                        return;
                    }
                }
            }
;
            Spawn. 1 = $outer.Spawn();
            Thread thread1 = new Spawn..anon._cls1(1, serializable);
            thread1.setDaemon(false);
            thread1.start();
            return new Serializable(this, result) {

                public final Object apply()
                {
                    Either either = (Either)result$1.get();
                    if(either instanceof Right)
                    {
                        Right right = (Right)either;
                        return right.b();
                    }
                    if(either instanceof Left)
                    {
                        Left left = (Left)either;
                        throw (Throwable)left.a();
                    } else
                    {
                        throw new MatchError(either);
                    }
                }

                public static final long serialVersionUID = 0L;
                private final SyncVar result$1;

                public 
                {
                    this.result$1 = result$1;
                    super();
                }
            }
;
        }

        public final void scala$sys$process$ProcessImpl$Future$$run$1(Function0 f$2, SyncVar result$1)
        {
            try
            {
                result$1.set(package$.MODULE$.Right().apply(f$2.apply()));
            }
            catch(Exception exception)
            {
                result$1.set(package$.MODULE$.Left().apply(exception));
            }
        }

        public final Process$ $outer;

        public Future.(Process$ $outer)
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

    public class PipeSink extends PipeThread
    {

        public final void run()
        {
_L2:
            Some some;
            Option option;
            option = (Option)currentSink.get();
            if(!(option instanceof Some))
                break; /* Loop/switch isn't completed */
            some = (Some)option;
            runloop(pipe, (OutputStream)some.x());
            currentSink.unset();
            if(true) goto _L2; else goto _L1
_L1:
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_63;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_78;
            break MISSING_BLOCK_LABEL_70;
            option;
            equals();
            JVM INSTR ifeq 78;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_70;
_L4:
            break MISSING_BLOCK_LABEL_78;
            currentSink.unset();
            return;
            throw new MatchError(option);
            Exception exception;
            exception;
            currentSink.unset();
            throw exception;
        }

        public Process$ scala$sys$process$ProcessImpl$PipeSink$$$outer()
        {
            return $outer;
        }

        private final PipedInputStream pipe;
        private final SyncVar currentSink;

        public PipeSink(Process$ $outer, PipedInputStream pipe, SyncVar currentSink, Function0 label)
        {
            this.pipe = pipe;
            this.currentSink = currentSink;
            super($outer, true, label);
        }
    }

    public class OrProcess extends SequentialProcess
    {

        public Process$ scala$sys$process$ProcessImpl$OrProcess$$$outer()
        {
            return $outer;
        }

        public OrProcess(final Process$ $outer, ProcessBuilder a, ProcessBuilder b, ProcessIO io)
        {
            super($outer, a, b, io, new Serializable() {

                public final boolean apply(int x$2)
                {
                    return apply$mcZI$sp(x$2);
                }

                public boolean apply$mcZI$sp(int x$2)
                {
                    return x$2 != 0;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public class AndProcess extends SequentialProcess
    {

        public Process$ scala$sys$process$ProcessImpl$AndProcess$$$outer()
        {
            return $outer;
        }

        public AndProcess(final Process$ $outer, ProcessBuilder a, ProcessBuilder b, ProcessIO io)
        {
            super($outer, a, b, io, new Serializable() {

                public final boolean apply(int x$1)
                {
                    return apply$mcZI$sp(x$1);
                }

                public boolean apply$mcZI$sp(int x$1)
                {
                    return x$1 == 0;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public abstract class PipeThread extends Thread
    {

        public abstract void run();

        public void runloop(InputStream src, OutputStream dst)
        {
            BasicIO$.MODULE$.transferFully(src, dst);
            BasicIO$.MODULE$.close(((java.io.Closeable) (isSink ? ((java.io.Closeable) (dst)) : ((java.io.Closeable) (src)))));
            break MISSING_BLOCK_LABEL_113;
            Exception exception;
            exception;
            Serializable serializable = new Serializable() {

                public final void apply(IOException e)
                {
                    $outer.ioHandler(e);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((IOException)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final PipeThread $outer;

                public 
                {
                    if(PipeThread.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = PipeThread.this;
                        super();
                        return;
                    }
                }
            }
;
            processInternal$ processinternal$ = processInternal$.MODULE$;
            PartialFunction catchExpr2 = new processInternal..anonfun.ioFailure._cls1(serializable);
            Throwable throwable = (Throwable)exception;
            boolean flag;
            if(throwable instanceof IOException)
                flag = true;
            else
                flag = false;
            if(!flag)
                break MISSING_BLOCK_LABEL_114;
            catchExpr2.apply(exception);
            BasicIO$.MODULE$.close(((java.io.Closeable) (isSink ? ((java.io.Closeable) (dst)) : ((java.io.Closeable) (src)))));
            return;
            Exception exception1 = exception;
              goto _L1
            exception1;
            BasicIO$.MODULE$;
            if(isSink) goto _L3; else goto _L2
_L1:
            BasicIO$.MODULE$;
            if(!isSink) goto _L2; else goto _L3
_L3:
            dst;
              goto _L4
_L2:
            src;
_L4:
            close();
            throw exception1;
        }

        public void scala$sys$process$ProcessImpl$PipeThread$$ioHandler(IOException e)
        {
            Predef$.MODULE$.println((new StringBuilder()).append("I/O error ").append(e.getMessage()).append(" for process: ").append(labelFn.apply()).toString());
            e.printStackTrace();
        }

        public Process$ scala$sys$process$ProcessImpl$PipeThread$$$outer()
        {
            return $outer;
        }

        private final boolean isSink;
        private final Function0 labelFn;
        public final Process$ $outer;

        public PipeThread(Process$ $outer, boolean isSink, Function0 labelFn)
        {
            this.isSink = isSink;
            this.labelFn = labelFn;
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

        // Unreferenced inner class scala/sys/process/processInternal$$anonfun$ioFailure$1

/* anonymous class */
        public static class processInternal..anonfun.ioFailure._cls1 extends AbstractPartialFunction
            implements Serializable
        {

            public final Object applyOrElse(Throwable x2, Function1 default)
            {
                Object obj;
                if(x2 instanceof IOException)
                {
                    IOException ioexception = (IOException)x2;
                    obj = handler$2.apply(ioexception);
                } else
                {
                    obj = default.apply(x2);
                }
                return obj;
            }

            public final boolean isDefinedAt(Throwable x2)
            {
                boolean flag;
                if(x2 instanceof IOException)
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
            private final Function1 handler$2;

                public 
                {
                    this.handler$2 = handler$2;
                    super();
                }
        }

    }

    public class PipeSource extends PipeThread
    {

        public final void run()
        {
_L2:
            Some some;
            Option option;
            option = (Option)currentSource.get();
            if(!(option instanceof Some))
                break; /* Loop/switch isn't completed */
            some = (Some)option;
            runloop((InputStream)some.x(), pipe);
            currentSource.unset();
            if(true) goto _L2; else goto _L1
_L1:
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_63;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_88;
            break MISSING_BLOCK_LABEL_70;
            option;
            equals();
            JVM INSTR ifeq 88;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_70;
_L4:
            break MISSING_BLOCK_LABEL_88;
            currentSource.unset();
            BasicIO$.MODULE$.close(pipe);
            return;
            throw new MatchError(option);
            Exception exception;
            exception;
            currentSource.unset();
            throw exception;
        }

        public Process$ scala$sys$process$ProcessImpl$PipeSource$$$outer()
        {
            return $outer;
        }

        private final SyncVar currentSource;
        private final PipedOutputStream pipe;

        public PipeSource(Process$ $outer, SyncVar currentSource, PipedOutputStream pipe, Function0 label)
        {
            this.currentSource = currentSource;
            this.pipe = pipe;
            super($outer, false, label);
        }
    }

    public abstract class BasicProcess
        implements Process
    {

        public abstract void start();

        public Process$ scala$sys$process$ProcessImpl$BasicProcess$$$outer()
        {
            return $outer;
        }

        public final Process$ $outer;

        public BasicProcess(Process$ $outer)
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

    public class DummyProcess
        implements Process
    {

        public int exitValue()
        {
            return exitCode.apply$mcI$sp();
        }

        public void destroy()
        {
        }

        public Process$ scala$sys$process$ProcessImpl$DummyProcess$$$outer()
        {
            return $outer;
        }

        private final Function0 exitCode;
        public final Process$ $outer;

        public DummyProcess(Process$ $outer, Function0 action)
        {
            if($outer == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = $outer;
                super();
                exitCode = $outer.Future().apply(action);
                return;
            }
        }
    }

    public class SimpleProcess
        implements Process
    {

        public int exitValue()
        {
            p.waitFor();
            inputThread.interrupt();
            List these1 = outputThreads;
            do
            {
                if(these1.isEmpty())
                    return p.exitValue();
                ((Thread)these1.head()).join();
                these1 = (List)these1.tail();
            } while(true);
            Exception exception;
            exception;
            inputThread.interrupt();
            throw exception;
        }

        public void destroy()
        {
            List these1;
            List list = outputThreads;
            these1 = list;
_L1:
            if(!these1.isEmpty())
                break MISSING_BLOCK_LABEL_33;
            p.destroy();
            inputThread.interrupt();
            return;
            Object obj = these1.head();
            Thread thread = (Thread)obj;
            thread.stop();
            these1 = (List)these1.tail();
              goto _L1
            Exception exception;
            exception;
            inputThread.interrupt();
            throw exception;
        }

        public Process$ scala$sys$process$ProcessImpl$SimpleProcess$$$outer()
        {
            return $outer;
        }

        private final Process p;
        private final Thread inputThread;
        private final List outputThreads;
        public final Process$ $outer;

        public SimpleProcess(Process$ $outer, Process p, Thread inputThread, List outputThreads)
        {
            this.p = p;
            this.inputThread = inputThread;
            this.outputThreads = outputThreads;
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

    public class ThreadProcess
        implements Process
    {

        public int exitValue()
        {
            thread.join();
            return BoxesRunTime.unboxToBoolean(success.get()) ? 0 : 1;
        }

        public void destroy()
        {
            thread.interrupt();
        }

        private final Thread thread;
        private final SyncVar success;

        public ThreadProcess(Process$ $outer, Thread thread, SyncVar success)
        {
            this.thread = thread;
            this.success = success;
            super();
        }
    }

    public class PipedProcesses extends CompoundProcess
    {

        public Option runAndExitValue()
        {
            SyncVar currentSource;
            PipedOutputStream pipeOut;
            PipedInputStream pipeIn;
            SyncVar currentSink;
            Process second;
            Process first;
            currentSource = new SyncVar();
            pipeOut = new PipedOutputStream();
            PipeSource source = new PipeSource(scala$sys$process$ProcessImpl$PipedProcesses$$$outer(), currentSource, pipeOut, new Serializable() {

                public final String apply()
                {
                    return $outer.a.toString();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final PipedProcesses $outer;

                public 
                {
                    if(PipedProcesses.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = PipedProcesses.this;
                        super();
                        return;
                    }
                }
            }
);
            source.start();
            pipeIn = new PipedInputStream(pipeOut);
            currentSink = new SyncVar();
            PipeSink sink = new PipeSink(scala$sys$process$ProcessImpl$PipedProcesses$$$outer(), pipeIn, currentSink, new Serializable() {

                public final String apply()
                {
                    return $outer.b.toString();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final PipedProcesses $outer;

                public 
                {
                    if(PipedProcesses.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = PipedProcesses.this;
                        super();
                        return;
                    }
                }
            }
);
            sink.start();
            ProcessIO firstIO = toError ? defaultIO.withError(new Serializable(currentSource) {

                public final void apply(InputStream fromOutput)
                {
                    $outer._mth1(fromOutput, currentSource$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((InputStream)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final PipedProcesses $outer;
                private final SyncVar currentSource$1;

                public 
                {
                    if(PipedProcesses.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = PipedProcesses.this;
                        this.currentSource$1 = currentSource$1;
                        super();
                        return;
                    }
                }
            }
) : defaultIO.withOutput(new Serializable(currentSource) {

                public final void apply(InputStream fromOutput)
                {
                    $outer._mth1(fromOutput, currentSource$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((InputStream)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final PipedProcesses $outer;
                private final SyncVar currentSource$1;

                public 
                {
                    if(PipedProcesses.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = PipedProcesses.this;
                        this.currentSource$1 = currentSource$1;
                        super();
                        return;
                    }
                }
            }
);
            ProcessIO secondIO = defaultIO.withInput(new Serializable(currentSink) {

                public final void apply(OutputStream toInput)
                {
                    currentSink$1.put(new Some(toInput));
                }

                public final volatile Object apply(Object v1)
                {
                    apply((OutputStream)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final SyncVar currentSink$1;

                public 
                {
                    this.currentSink$1 = currentSink$1;
                    super();
                }
            }
);
            second = scala$sys$process$ProcessImpl$PipedProcesses$$b.run(secondIO);
            first = scala$sys$process$ProcessImpl$PipedProcesses$$a.run(firstIO);
            BasicIO$.MODULE$.close(pipeIn);
            BasicIO$.MODULE$.close(pipeOut);
            return runInterruptible(new .anonfun.runAndExitValue._cls3(currentSource, currentSink, second, first), new .anonfun.runAndExitValue._cls4(second, first));
            Exception exception;
            exception;
            BasicIO$.MODULE$.close(pipeIn);
            BasicIO$.MODULE$.close(pipeOut);
            throw exception;
        }

        public Process$ scala$sys$process$ProcessImpl$PipedProcesses$$$outer()
        {
            return $outer;
        }

        public final void scala$sys$process$ProcessImpl$PipedProcesses$$handleOutOrError$1(InputStream fromOutput, SyncVar currentSource$1)
        {
            currentSource$1.put(new Some(fromOutput));
        }

        public final ProcessBuilder scala$sys$process$ProcessImpl$PipedProcesses$$a;
        public final ProcessBuilder scala$sys$process$ProcessImpl$PipedProcesses$$b;
        private final ProcessIO defaultIO;
        private final boolean toError;

        public PipedProcesses(Process$ $outer, ProcessBuilder a, ProcessBuilder b, ProcessIO defaultIO, boolean toError)
        {
            scala$sys$process$ProcessImpl$PipedProcesses$$a = a;
            scala$sys$process$ProcessImpl$PipedProcesses$$b = b;
            this.defaultIO = defaultIO;
            this.toError = toError;
            super($outer);
        }

        // Unreferenced inner class scala/sys/process/ProcessImpl$PipedProcesses$$anonfun$runAndExitValue$3

/* anonymous class */
        public class .anonfun.runAndExitValue._cls3 extends scala.runtime.AbstractFunction0.mcI.sp
            implements Serializable
        {

            public final int apply()
            {
                return apply$mcI$sp();
            }

            public int apply$mcI$sp()
            {
                int exit1 = first$2.exitValue();
                currentSource$1.put(None$.MODULE$);
                currentSink$1.put(None$.MODULE$);
                int exit2 = second$2.exitValue();
                return $outer.b.hasExitValue() ? exit2 : exit1;
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToInteger(apply());
            }

            public static final long serialVersionUID = 0L;
            private final PipedProcesses $outer;
            private final SyncVar currentSource$1;
            private final SyncVar currentSink$1;
            private final Process second$2;
            private final Process first$2;

                public 
                {
                    if(PipedProcesses.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = PipedProcesses.this;
                        this.currentSource$1 = currentSource$1;
                        this.currentSink$1 = currentSink$1;
                        this.second$2 = second$2;
                        this.first$2 = first$2;
                        super();
                        return;
                    }
                }
        }


        // Unreferenced inner class scala/sys/process/ProcessImpl$PipedProcesses$$anonfun$runAndExitValue$4

/* anonymous class */
        public class .anonfun.runAndExitValue._cls4 extends scala.runtime.AbstractFunction0.mcV.sp
            implements Serializable
        {

            public final void apply()
            {
                first$2.destroy();
                second$2.destroy();
            }

            public void apply$mcV$sp()
            {
                first$2.destroy();
                second$2.destroy();
            }

            public final volatile Object apply()
            {
                apply();
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final Process second$2;
            public final Process first$2;

                public 
                {
                    this.second$2 = second$2;
                    this.first$2 = first$2;
                    super();
                }
        }

    }

    public class ProcessSequence extends SequentialProcess
    {

        public Process$ scala$sys$process$ProcessImpl$ProcessSequence$$$outer()
        {
            return $outer;
        }

        public ProcessSequence(final Process$ $outer, ProcessBuilder a, ProcessBuilder b, ProcessIO io)
        {
            super($outer, a, b, io, new Serializable() {

                public final boolean apply(int x$3)
                {
                    return true;
                }

                public boolean apply$mcZI$sp(int x$3)
                {
                    return true;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public abstract class CompoundProcess extends BasicProcess
    {

        private Tuple2 x$4$lzycompute()
        {
            CompoundProcess compoundprocess = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 1) != 0) goto _L2; else goto _L1
_L1:
            this;
            Tuple2 tuple2_1;
            SyncVar code = new SyncVar();
            code.set(None$.MODULE$);
            Serializable serializable = new Serializable(code) {

                public final void apply()
                {
                    code$1.set($outer.runAndExitValue());
                }

                public void apply$mcV$sp()
                {
                    code$1.set($outer.runAndExitValue());
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final CompoundProcess $outer;
                public final SyncVar code$1;

                public 
                {
                    if(CompoundProcess.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CompoundProcess.this;
                        this.code$1 = code$1;
                        super();
                        return;
                    }
                }
            }
;
            Spawn. 1 = scala$sys$process$ProcessImpl$CompoundProcess$$$outer().Spawn();
            Thread thread1 = new Spawn..anon._cls1(1, serializable);
            thread1.setDaemon(false);
            thread1.start();
            Serializable serializable1 = new Serializable(code, thread1) {

                public final Option apply()
                {
                    thread$1.join();
                    return (Option)code$1.get();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final SyncVar code$1;
                private final Thread thread$1;

                public 
                {
                    this.code$1 = code$1;
                    this.thread$1 = thread$1;
                    super();
                }
            }
;
            Future. 3 = scala$sys$process$ProcessImpl$CompoundProcess$$$outer().Future();
            SyncVar result1 = new SyncVar();
            Serializable serializable2 = new Future..anonfun.apply._cls1(3, serializable1, result1);
            Spawn. 2 = 3.outer.Spawn();
            Thread thread11 = new Spawn..anon._cls1(2, serializable2);
            thread11.setDaemon(false);
            thread11.start();
            tuple2_1 = new Tuple2(new Future..anonfun.apply._cls4(3, result1), new Serializable(thread1) {

                public final void apply()
                {
                    thread$1.interrupt();
                }

                public void apply$mcV$sp()
                {
                    thread$1.interrupt();
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final Thread thread$1;

                public 
                {
                    this.thread$1 = thread$1;
                    super();
                }
            }
);
            if(tuple2_1 == null) goto _L4; else goto _L3
_L3:
            Tuple2 tuple2;
            tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
            x$4;
            bitmap$0 = (byte)(bitmap$0 | 1);
              goto _L2
_L4:
            MatchError matcherror = new MatchError(tuple2_1);
            JVM INSTR pop ;
            matcherror;
            this;
            JVM INSTR monitorexit ;
            throw ;
_L2:
            this;
            JVM INSTR monitorexit ;
            return x$4;
            compoundprocess;
            JVM INSTR monitorexit ;
            throw ;
        }

        private Function0 getExitValue$lzycompute()
        {
            CompoundProcess compoundprocess = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 2) == 0)
            {
                getExitValue = (Function0)x$4()._1();
                bitmap$0 = (byte)(bitmap$0 | 2);
            }
            this;
            JVM INSTR monitorexit ;
            return getExitValue;
            compoundprocess;
            JVM INSTR monitorexit ;
            throw ;
        }

        private Function0 destroyer$lzycompute()
        {
            CompoundProcess compoundprocess = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 4) == 0)
            {
                destroyer = (Function0)x$4()._2();
                bitmap$0 = (byte)(bitmap$0 | 4);
            }
            this;
            JVM INSTR monitorexit ;
            return destroyer;
            compoundprocess;
            JVM INSTR monitorexit ;
            throw ;
        }

        public void destroy()
        {
            destroyer().apply$mcV$sp();
        }

        public int exitValue()
        {
            Option option;
            if((option = (Option)getExitValue().apply()).isEmpty())
            {
                scala.sys.package$ package$1 = scala.sys.package$.MODULE$;
                throw new RuntimeException("No exit code: process destroyed.");
            } else
            {
                return BoxesRunTime.unboxToInt(option.get());
            }
        }

        public void start()
        {
            getExitValue();
        }

        private Tuple2 x$4()
        {
            return (byte)(bitmap$0 & 1) != 0 ? x$4 : x$4$lzycompute();
        }

        public Function0 getExitValue()
        {
            return (byte)(bitmap$0 & 2) != 0 ? getExitValue : getExitValue$lzycompute();
        }

        public Function0 destroyer()
        {
            return (byte)(bitmap$0 & 4) != 0 ? destroyer : destroyer$lzycompute();
        }

        public abstract Option runAndExitValue();

        public Option runInterruptible(Function0 action, Function0 destroyImpl)
        {
            new Some(action.apply());
              goto _L1
            Exception exception;
            exception;
            boolean flag;
            PartialFunction catchExpr1;
            Serializable serializable = new Serializable(destroyImpl) {

                public final None$ apply()
                {
                    destroyImpl$1.apply$mcV$sp();
                    return None$.MODULE$;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Function0 destroyImpl$1;

                public 
                {
                    this.destroyImpl$1 = destroyImpl$1;
                    super();
                }
            }
;
            processInternal$ processinternal$ = processInternal$.MODULE$;
            catchExpr1 = new processInternal..anonfun.onInterrupt._cls1(serializable);
            Throwable throwable = (Throwable)exception;
            if(throwable instanceof InterruptedException)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L3; else goto _L2
_L2:
            (Option)catchExpr1.apply(exception);
_L1:
            return;
_L3:
            throw exception;
        }

        public Process$ scala$sys$process$ProcessImpl$CompoundProcess$$$outer()
        {
            return $outer;
        }

        private Tuple2 x$4;
        private Function0 getExitValue;
        private Function0 destroyer;
        private volatile byte bitmap$0;

        public CompoundProcess(Process$ $outer)
        {
            super($outer);
        }

        // Unreferenced inner class scala/sys/process/processInternal$$anonfun$onInterrupt$1

/* anonymous class */
        public static class processInternal..anonfun.onInterrupt._cls1 extends AbstractPartialFunction
            implements Serializable
        {

            public final Object applyOrElse(Throwable x1, Function1 default)
            {
                Object obj;
                if(x1 instanceof InterruptedException)
                    obj = handler$1.apply();
                else
                    obj = default.apply(x1);
                return obj;
            }

            public final boolean isDefinedAt(Throwable x1)
            {
                boolean flag;
                if(x1 instanceof InterruptedException)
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
            private final Function0 handler$1;

                public 
                {
                    this.handler$1 = handler$1;
                    super();
                }
        }

    }

    public class SequentialProcess extends CompoundProcess
    {

        public Option runAndExitValue()
        {
            Process first = a.run(scala$sys$process$ProcessImpl$SequentialProcess$$io);
            Option option;
            Serializable serializable;
            Option option1 = runInterruptible(new Serializable(first) {

                public final int apply()
                {
                    return first$1.exitValue();
                }

                public int apply$mcI$sp()
                {
                    return first$1.exitValue();
                }

                public final volatile Object apply()
                {
                    return BoxesRunTime.boxToInteger(apply());
                }

                public static final long serialVersionUID = 0L;
                public final Process first$1;

                public 
                {
                    this.first$1 = first$1;
                    super();
                }
            }
, new Serializable(first) {

                public final void apply()
                {
                    first$1.destroy();
                }

                public void apply$mcV$sp()
                {
                    first$1.destroy();
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final Process first$1;

                public 
                {
                    this.first$1 = first$1;
                    super();
                }
            }
);
            serializable = new Serializable() {

                public final Option apply(int codeA)
                {
                    Process second;
                    return ((Option) ($outer.evaluateSecondProcess.apply$mcZI$sp(codeA) ? $outer.runInterruptible(new .anonfun.apply._cls2(this, second = $outer.b.run($outer.io)), new .anonfun.apply._cls3(this, second)) : new Some(BoxesRunTime.boxToInteger(codeA))));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                public final SequentialProcess $outer;

                public 
                {
                    if(SequentialProcess.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SequentialProcess.this;
                        super();
                        return;
                    }
                }
            }
;
            option = option1;
            Process second1;
            int i;
            return ((Option) (option1.isEmpty() ? None$.MODULE$ : (Option)(scala$sys$process$ProcessImpl$SequentialProcess$$evaluateSecondProcess.apply$mcZI$sp(i = BoxesRunTime.unboxToInt(option.get())) ? runInterruptible(new Serializable(serializable, second1 = scala$sys$process$ProcessImpl$SequentialProcess$$b.run(scala$sys$process$ProcessImpl$SequentialProcess$$io)) {

                public final int apply()
                {
                    return second$1.exitValue();
                }

                public int apply$mcI$sp()
                {
                    return second$1.exitValue();
                }

                public final volatile Object apply()
                {
                    return BoxesRunTime.boxToInteger(apply());
                }

                public static final long serialVersionUID = 0L;
                public final Process second$1;

                public 
                {
                    this.second$1 = second$1;
                    super();
                }
            }
, new Serializable(serializable, second1) {

                public final void apply()
                {
                    second$1.destroy();
                }

                public void apply$mcV$sp()
                {
                    second$1.destroy();
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final Process second$1;

                public 
                {
                    this.second$1 = second$1;
                    super();
                }
            }
) : new Some(BoxesRunTime.boxToInteger(i)))));
        }

        public Process$ scala$sys$process$ProcessImpl$SequentialProcess$$$outer()
        {
            return $outer;
        }

        private final ProcessBuilder a;
        public final ProcessBuilder scala$sys$process$ProcessImpl$SequentialProcess$$b;
        public final ProcessIO scala$sys$process$ProcessImpl$SequentialProcess$$io;
        public final Function1 scala$sys$process$ProcessImpl$SequentialProcess$$evaluateSecondProcess;

        public SequentialProcess(Process$ $outer, ProcessBuilder a, ProcessBuilder b, ProcessIO io, Function1 evaluateSecondProcess)
        {
            this.a = a;
            scala$sys$process$ProcessImpl$SequentialProcess$$b = b;
            scala$sys$process$ProcessImpl$SequentialProcess$$io = io;
            scala$sys$process$ProcessImpl$SequentialProcess$$evaluateSecondProcess = evaluateSecondProcess;
            super($outer);
        }
    }


    public abstract Spawn. Spawn();

    public abstract Future. Future();
}

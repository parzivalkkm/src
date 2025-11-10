// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicIO.scala

package scala.sys.process;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.concurrent.LinkedBlockingQueue;
import scala.Function0;
import scala.Function1;
import scala.MatchError;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Stream$;
import scala.collection.mutable.StringBuilder;
import scala.package$;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.util.Either;
import scala.util.Left;
import scala.util.Left$;
import scala.util.Right;
import scala.util.Right$;

// Referenced classes of package scala.sys.process:
//            BasicIO$, ProcessIO, ProcessLogger, package$

public final class BasicIO
{
    public static class Streamed
    {

        public Function1 process()
        {
            return process;
        }

        public Function1 done()
        {
            return done;
        }

        public Function0 stream()
        {
            return stream;
        }

        private final Function1 process;
        private final Function1 done;
        private final Function0 stream;

        public Streamed(Function1 process, Function1 done, Function0 stream)
        {
            this.process = process;
            this.done = done;
            this.stream = stream;
            super();
        }

        // Unreferenced inner class scala/sys/process/BasicIO$Streamed$$anonfun$apply$2

/* anonymous class */
        public static class .anonfun.apply._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object s)
            {
                q$1.put(package$.MODULE$.Right().apply(s));
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.q$1 = q$1;
                    super();
                }
        }


        // Unreferenced inner class scala/sys/process/BasicIO$Streamed$$anonfun$apply$1

/* anonymous class */
        public static class .anonfun.apply._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
            implements Serializable
        {

            public final void apply(int code)
            {
                apply$mcVI$sp(code);
            }

            public void apply$mcVI$sp(int code)
            {
                q$1.put(package$.MODULE$.Left().apply(BoxesRunTime.boxToInteger(code)));
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.q$1 = q$1;
                    super();
                }
        }


        // Unreferenced inner class scala/sys/process/BasicIO$Streamed$$anonfun$apply$3

/* anonymous class */
        public static class .anonfun.apply._cls3 extends AbstractFunction0
            implements Serializable
        {

            public final Stream apply()
            {
                return .MODULE.._mth1(nonzeroException$1, q$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final boolean nonzeroException$1;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.nonzeroException$1 = nonzeroException$1;
                    this.q$1 = q$1;
                    super();
                }
        }


        // Unreferenced inner class scala/sys/process/BasicIO$Streamed$$anonfun$scala$sys$process$BasicIO$Streamed$$next$1$1

/* anonymous class */
        public static class .anonfun.scala.sys.process.BasicIO.Streamed..next._cls1._cls1 extends AbstractFunction0
            implements Serializable
        {

            public final Stream apply()
            {
                return .MODULE.._mth1(nonzeroException$1, q$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final boolean nonzeroException$1;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.nonzeroException$1 = nonzeroException$1;
                    this.q$1 = q$1;
                    super();
                }
        }

    }

    public static class Streamed.
    {

        public Streamed apply(boolean nonzeroException)
        {
            LinkedBlockingQueue q = new LinkedBlockingQueue();
            return new Streamed(new Serializable(q)         public static class .anonfun.apply._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object s)
            {
                q$1.put(package$.MODULE$.Right().apply(s));
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.q$1 = q$1;
                    super();
                }
        }
, new Serializable(q)         public static class .anonfun.apply._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
            implements Serializable
        {

            public final void apply(int code)
            {
                apply$mcVI$sp(code);
            }

            public void apply$mcVI$sp(int code)
            {
                q$1.put(package$.MODULE$.Left().apply(BoxesRunTime.boxToInteger(code)));
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.q$1 = q$1;
                    super();
                }
        }
, new Serializable(nonzeroException, q)         public static class .anonfun.apply._cls3 extends AbstractFunction0
            implements Serializable
        {

            public final Stream apply()
            {
                return .MODULE.._mth1(nonzeroException$1, q$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final boolean nonzeroException$1;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.nonzeroException$1 = nonzeroException$1;
                    this.q$1 = q$1;
                    super();
                }
        }
);
        }

        public final Stream scala$sys$process$BasicIO$Streamed$$next$1(boolean nonzeroException$1, LinkedBlockingQueue q$1)
        {
            Either either;
label0:
            {
                Object obj1;
label1:
                {
                    boolean flag = false;
                    Left left = null;
                    either = (Either)q$1.take();
                    if(either instanceof Left)
                    {
                        flag = true;
                        left = (Left)either;
                        if(0 == BoxesRunTime.unboxToInt(left.a()))
                        {
                            Stream$ stream$ = Stream$.MODULE$;
                            obj1 = scala.collection.immutable.Stream.Empty..MODULE$;
                            break label1;
                        }
                    }
                    if(flag)
                    {
                        if(nonzeroException$1)
                        {
                            String s = (new StringBuilder()).append("Nonzero exit code: ").append(left.a()).toString();
                            scala.sys.package$ package$1 = scala.sys.package$.MODULE$;
                            throw new RuntimeException(s);
                        }
                        Stream$ stream$1 = Stream$.MODULE$;
                        obj1 = scala.collection.immutable.Stream.Empty..MODULE$;
                    } else
                    {
                        if(!(either instanceof Right))
                            break label0;
                        Right right = (Right)either;
                        anonfun.scala.sys.process.BasicIO.Streamed..next._cls1._cls1 _lcls1 = new Serializable(nonzeroException$1, q$1)         public static class .anonfun.scala.sys.process.BasicIO.Streamed..next._cls1._cls1 extends AbstractFunction0
            implements Serializable
        {

            public final Stream apply()
            {
                return .MODULE.._mth1(nonzeroException$1, q$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final boolean nonzeroException$1;
            private final LinkedBlockingQueue q$1;

                public 
                {
                    this.nonzeroException$1 = nonzeroException$1;
                    this.q$1 = q$1;
                    super();
                }
        }
;
                        Object obj = right.b();
                        scala.collection.immutable.Stream.cons. 1 = scala.collection.immutable.Stream.cons..MODULE$;
                        obj1 = new scala.collection.immutable.Stream.Cons(obj, _lcls1);
                    }
                }
                return ((Stream) (obj1));
            }
            throw new MatchError(either);
        }

        public static final Streamed. MODULE$ = this;

        static 
        {
            new Streamed.();
        }

        public Streamed.()
        {
        }
    }

    public static interface Uncloseable
        extends Closeable
    {

        public abstract void close();

        // Unreferenced inner class scala/sys/process/BasicIO$Uncloseable$$anon$2

/* anonymous class */
        public static class .anon._cls2 extends FilterInputStream
            implements Uncloseable
        {

            public final void close()
            {
                class.close(this);
            }

                public 
                {
                    class..init.(this);
                }
        }


        // Unreferenced inner class scala/sys/process/BasicIO$Uncloseable$$anon$1

/* anonymous class */
        public static class .anon._cls1 extends FilterOutputStream
            implements Uncloseable
        {

            public final void close()
            {
                class.close(this);
            }

                public 
                {
                    class..init.(this);
                }
        }

    }

    public static class Uncloseable.
    {

        public InputStream apply(InputStream in)
        {
            return new Uncloseable(in)         public static class .anon._cls2 extends FilterInputStream
            implements Uncloseable
        {

            public final void close()
            {
                class.close(this);
            }

                public 
                {
                    class..init.(this);
                }
        }
;
        }

        public OutputStream apply(OutputStream out)
        {
            return new Uncloseable(out)         public static class .anon._cls1 extends FilterOutputStream
            implements Uncloseable
        {

            public final void close()
            {
                class.close(this);
            }

                public 
                {
                    class..init.(this);
                }
        }
;
        }

        public InputStream protect(InputStream in)
        {
            return in != package$.MODULE$.stdin() ? in : apply(in);
        }

        public OutputStream protect(OutputStream out)
        {
            return out != package$.MODULE$.stdout() && out != package$.MODULE$.stderr() ? out : apply(out);
        }

        public static final Uncloseable. MODULE$ = this;

        static 
        {
            new Uncloseable.();
        }

        public Uncloseable.()
        {
        }
    }

    public static abstract class Uncloseable.class
    {

        public static final void close(Uncloseable uncloseable)
        {
        }

        public static void $init$(Uncloseable uncloseable)
        {
        }
    }


    public static void transferFully(InputStream inputstream, OutputStream outputstream)
    {
        BasicIO$.MODULE$.transferFully(inputstream, outputstream);
    }

    public static Function1 toStdOut()
    {
        return BasicIO$.MODULE$.toStdOut();
    }

    public static Function1 toStdErr()
    {
        return BasicIO$.MODULE$.toStdErr();
    }

    public static ProcessIO standard(Function1 function1)
    {
        return BasicIO$.MODULE$.standard(function1);
    }

    public static ProcessIO standard(boolean flag)
    {
        return BasicIO$.MODULE$.standard(flag);
    }

    public static Function1 input(boolean flag)
    {
        return BasicIO$.MODULE$.input(flag);
    }

    public static void connectToIn(OutputStream outputstream)
    {
        BasicIO$.MODULE$.connectToIn(outputstream);
    }

    public static void processLinesFully(Function1 function1, Function0 function0)
    {
        BasicIO$.MODULE$.processLinesFully(function1, function0);
    }

    public static Function1 processFully(Function1 function1)
    {
        return BasicIO$.MODULE$.processFully(function1);
    }

    public static Function1 processFully(Appendable appendable)
    {
        return BasicIO$.MODULE$.processFully(appendable);
    }

    public static void close(Closeable closeable)
    {
        BasicIO$.MODULE$.close(closeable);
    }

    public static Function1 getErr(Option option)
    {
        return BasicIO$.MODULE$.getErr(option);
    }

    public static ProcessIO apply(boolean flag, ProcessLogger processlogger)
    {
        return BasicIO$.MODULE$.apply(flag, processlogger);
    }

    public static ProcessIO apply(boolean flag, StringBuffer stringbuffer, Option option)
    {
        return BasicIO$.MODULE$.apply(flag, stringbuffer, option);
    }

    public static ProcessIO apply(boolean flag, Function1 function1, Option option)
    {
        return BasicIO$.MODULE$.apply(flag, function1, option);
    }

    public static String Newline()
    {
        return BasicIO$.MODULE$.Newline();
    }

    public static int BufferSize()
    {
        return BasicIO$.MODULE$.BufferSize();
    }

    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
        }

        public void apply$mcV$sp()
        {
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$input$1

/* anonymous class */
    public static class .anonfun.input._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OutputStream outputToProcess)
        {
            if(connect$1)
                BasicIO$.MODULE$.connectToIn(outputToProcess);
            outputToProcess.close();
        }

        public final volatile Object apply(Object v1)
        {
            apply((OutputStream)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final boolean connect$1;

            public 
            {
                this.connect$1 = connect$1;
                super();
            }
    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$toStdErr$1

/* anonymous class */
    public static class .anonfun.toStdErr._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(InputStream in)
        {
            BasicIO$.MODULE$.transferFully(in, package$.MODULE$.stderr());
        }

        public final volatile Object apply(Object v1)
        {
            apply((InputStream)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$toStdOut$1

/* anonymous class */
    public static class .anonfun.toStdOut._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(InputStream in)
        {
            BasicIO$.MODULE$.transferFully(in, package$.MODULE$.stdout());
        }

        public final volatile Object apply(Object v1)
        {
            apply((InputStream)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$appendLine$1

/* anonymous class */
    public static class .anonfun.appendLine._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(String line)
        {
            buffer$1.append(line);
            buffer$1.append(BasicIO$.MODULE$.Newline());
        }

        public final volatile Object apply(Object v1)
        {
            apply((String)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Appendable buffer$1;

            public 
            {
                this.buffer$1 = buffer$1;
                super();
            }
    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$processFully$1

/* anonymous class */
    public static class .anonfun.processFully._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(InputStream in)
        {
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            BasicIO$.MODULE$.processLinesFully(processLine$1, new Serializable(reader) {

                public final String apply()
                {
                    return reader$1.readLine();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final BufferedReader reader$1;

                    public 
                    {
                        this.reader$1 = reader$1;
                        super();
                    }
            }
);
            reader.close();
        }

        public final volatile Object apply(Object v1)
        {
            apply((InputStream)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 processLine$1;

            public 
            {
                this.processLine$1 = processLine$1;
                super();
            }
    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$processErrFully$1

/* anonymous class */
    public static class .anonfun.processErrFully._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(String x$1)
        {
            log$1.err(new Serializable(x$1) {

                public final String apply()
                {
                    return x$1$1;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final String x$1$1;

                    public 
                    {
                        this.x$1$1 = x$1$1;
                        super();
                    }
            }
);
        }

        public final volatile Object apply(Object v1)
        {
            apply((String)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ProcessLogger log$1;

            public 
            {
                this.log$1 = log$1;
                super();
            }
    }


    // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$processOutFully$1

/* anonymous class */
    public static class .anonfun.processOutFully._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(String x$2)
        {
            log$2.out(new Serializable(x$2) {

                public final String apply()
                {
                    return x$2$1;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final String x$2$1;

                    public 
                    {
                        this.x$2$1 = x$2$1;
                        super();
                    }
            }
);
        }

        public final volatile Object apply(Object v1)
        {
            apply((String)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ProcessLogger log$2;

            public 
            {
                this.log$2 = log$2;
                super();
            }
    }

}

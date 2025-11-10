// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicIO.scala

package scala.sys.process;

import java.io.*;
import scala.*;
import scala.collection.MapLike;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.sys.process:
//            ProcessIO, ProcessLogger, package$, processInternal$, 
//            BasicIO

public final class BasicIO$
{

    public final int BufferSize()
    {
        return 8192;
    }

    public final String Newline()
    {
        return Newline;
    }

    public ProcessIO apply(boolean withIn, Function1 output, Option log)
    {
        return new ProcessIO(new Serializable(withIn) {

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
, new Serializable(output) {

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
, getErr(log));
    }

    public ProcessIO apply(boolean withIn, StringBuffer buffer, Option log)
    {
        return new ProcessIO(input(withIn), processFully(buffer), getErr(log));
    }

    public ProcessIO apply(boolean withIn, ProcessLogger log)
    {
        return new ProcessIO(input(withIn), processOutFully(log), processErrFully(log));
    }

    public Function1 getErr(Option log)
    {
        Function1 function1;
        if(log instanceof Some)
        {
            Some some = (Some)log;
            function1 = processErrFully((ProcessLogger)some.x());
            break MISSING_BLOCK_LABEL_54;
        }
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_42;
        JVM INSTR pop ;
        if(log != null)
            break MISSING_BLOCK_LABEL_56;
        break MISSING_BLOCK_LABEL_49;
        log;
        equals();
        JVM INSTR ifeq 56;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_49;
_L2:
        break MISSING_BLOCK_LABEL_56;
        function1 = toStdErr();
        return function1;
        throw new MatchError(log);
    }

    private Function1 processErrFully(ProcessLogger log)
    {
        Serializable serializable = new Serializable(log) {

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
;
        return new anonfun.processFully._cls1(serializable);
    }

    private Function1 processOutFully(ProcessLogger log)
    {
        Serializable serializable = new Serializable(log) {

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
;
        return new anonfun.processFully._cls1(serializable);
    }

    public void close(Closeable c)
    {
        try
        {
            c.close();
        }
        catch(IOException _ex) { }
    }

    public Function1 processFully(Appendable buffer)
    {
        Serializable serializable = new Serializable(buffer) {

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
;
        return new anonfun.processFully._cls1(serializable);
    }

    public Function1 processFully(Function1 processLine)
    {
        return new anonfun.processFully._cls1(processLine);
    }

    public void processLinesFully(Function1 processLine, Function0 readLine)
    {
        readFully$1(processLine, readLine);
    }

    public void connectToIn(OutputStream o)
    {
        transferFully(BasicIO.Uncloseable..MODULE$.protect(package$.MODULE$.stdin()), o);
    }

    public Function1 input(boolean connect)
    {
        return new anonfun.input._cls1(connect);
    }

    public ProcessIO standard(boolean connectInput)
    {
        Serializable serializable = new anonfun.input._cls1(connectInput);
        return new ProcessIO(serializable, new Serializable() {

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
, new Serializable() {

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
);
    }

    public ProcessIO standard(Function1 in)
    {
        return new ProcessIO(in, toStdOut(), toStdErr());
    }

    public Function1 toStdErr()
    {
        return new anonfun.toStdErr._cls1();
    }

    public Function1 toStdOut()
    {
        return new anonfun.toStdOut._cls1();
    }

    public void transferFully(InputStream in, OutputStream out)
    {
        transferFullyImpl(in, out);
        break MISSING_BLOCK_LABEL_74;
        Exception exception;
        exception;
        Serializable serializable = new Serializable() {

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
;
        processInternal$ processinternal$ = processInternal$.MODULE$;
        PartialFunction catchExpr1 = new processInternal..anonfun.onInterrupt._cls1(serializable);
        Throwable throwable = (Throwable)exception;
        boolean flag;
        if(throwable instanceof InterruptedException)
            flag = true;
        else
            flag = false;
        if(!flag)
            break MISSING_BLOCK_LABEL_75;
        catchExpr1.apply(exception);
        return;
        throw exception;
    }

    private Function1 appendLine(Appendable buffer)
    {
        return new anonfun.appendLine._cls1(buffer);
    }

    private void transferFullyImpl(InputStream in, OutputStream out)
    {
        byte buffer[] = new byte[8192];
        loop$1(in, out, buffer);
        in.close();
    }

    private final void readFully$1(Function1 processLine$2, Function0 readLine$1)
    {
        do
        {
            String line = (String)readLine$1.apply();
            if(line == null)
                return;
            processLine$2.apply(line);
        } while(true);
    }

    private final void loop$1(InputStream in$2, OutputStream out$2, byte buffer$2[])
    {
        JVM INSTR pop ;
        available = false;
          goto _L1
_L4:
        out$2.flush();
        available = true;
_L1:
        if(available) goto _L3; else goto _L2
_L3:
        int byteCount = in$2.read(buffer$2);
        boolean available;
        if(byteCount <= 0)
            break; /* Loop/switch isn't completed */
        out$2.write(buffer$2, 0, byteCount);
          goto _L4
_L2:
    }

    private BasicIO$()
    {
        Newline = (String)package$.MODULE$.props().apply("line.separator");
    }

    public static final BasicIO$ MODULE$ = this;
    private final int BufferSize;
    private final String Newline;

    static 
    {
        new BasicIO$();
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

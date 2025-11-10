// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessBuilderImpl.scala

package scala.sys.process;

import java.io.*;
import java.net.URL;
import scala.*;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.concurrent.SyncVar;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.sys.process:
//            Process$, ProcessImpl, ProcessIO, Process, 
//            ProcessBuilder$, ProcessBuilder, BasicIO$, ProcessLogger, 
//            BasicIO

public interface ProcessBuilderImpl
{
    public class Dummy extends AbstractBuilder
    {

        public String toString()
        {
            return toString;
        }

        public Process run(ProcessIO io)
        {
            return new ProcessImpl.DummyProcess(Process$.MODULE$, exitValue);
        }

        public boolean canPipeTo()
        {
            return true;
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$Dummy$$$outer()
        {
            return $outer;
        }

        private final String toString;
        private final Function0 exitValue;

        public Dummy(ProcessBuilder$ $outer, String toString, Function0 exitValue)
        {
            this.toString = toString;
            this.exitValue = exitValue;
            super($outer);
        }
    }

    public class Simple extends AbstractBuilder
    {

        public Process run(ProcessIO io)
        {
            Process process = p.start();
            Thread inThread = Process$.MODULE$.Spawn().apply(new Serializable(io, process) {

                public final void apply()
                {
                    io$2.writeInput().apply(process$1.getOutputStream());
                }

                public void apply$mcV$sp()
                {
                    io$2.writeInput().apply(process$1.getOutputStream());
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final ProcessIO io$2;
                public final Process process$1;

                public 
                {
                    this.io$2 = io$2;
                    this.process$1 = process$1;
                    super();
                }
            }
, true);
            Thread outThread = Process$.MODULE$.Spawn().apply(new Serializable(io, process) {

                public final void apply()
                {
                    io$2.processOutput().apply(process$1.getInputStream());
                }

                public void apply$mcV$sp()
                {
                    io$2.processOutput().apply(process$1.getInputStream());
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final ProcessIO io$2;
                public final Process process$1;

                public 
                {
                    this.io$2 = io$2;
                    this.process$1 = process$1;
                    super();
                }
            }
, io.daemonizeThreads());
            List errorThread = ((List) (p.redirectErrorStream() ? ((List) (Nil$.MODULE$)) : List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Thread[] {
                Process$.MODULE$.Spawn().apply(new Serializable(io, process) {

                    public final void apply()
                    {
                        io$2.processError().apply(process$1.getErrorStream());
                    }

                    public void apply$mcV$sp()
                    {
                        io$2.processError().apply(process$1.getErrorStream());
                    }

                    public final volatile Object apply()
                    {
                        apply();
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final ProcessIO io$2;
                    public final Process process$1;

                public 
                {
                    this.io$2 = io$2;
                    this.process$1 = process$1;
                    super();
                }
                }
, io.daemonizeThreads())
            })))));
            return new ProcessImpl.SimpleProcess(Process$.MODULE$, process, inThread, errorThread.$colon$colon(outThread));
        }

        public String toString()
        {
            return p.command().toString();
        }

        public boolean canPipeTo()
        {
            return true;
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$Simple$$$outer()
        {
            return $outer;
        }

        private final ProcessBuilder p;

        public Simple(ProcessBuilder$ $outer, ProcessBuilder p)
        {
            this.p = p;
            super($outer);
        }
    }

    public class URLImpl
        implements ProcessBuilder.URLBuilder
    {

        public ProcessBuilder $hash$greater(File f)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, f);
        }

        public ProcessBuilder $hash$greater$greater(File f)
        {
            return ProcessBuilder.Source.class.$hash$greater$greater(this, f);
        }

        public ProcessBuilder $hash$greater(Function0 out)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, out);
        }

        public ProcessBuilder $hash$greater(ProcessBuilder b)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, b);
        }

        public ProcessBuilder cat()
        {
            return ProcessBuilder.Source.class.cat(this);
        }

        public URLInput toSource()
        {
            return new URLInput(scala$sys$process$ProcessBuilderImpl$URLImpl$$$outer(), url);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$URLImpl$$$outer()
        {
            return $outer;
        }

        public volatile ProcessBuilder toSource()
        {
            return toSource();
        }

        private final URL url;
        public final ProcessBuilder$ $outer;

        public URLImpl(ProcessBuilder$ $outer, URL url)
        {
            this.url = url;
            if($outer == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = $outer;
                super();
                ProcessBuilder.Source.class.$init$(this);
                return;
            }
        }
    }

    public class URLInput extends IStreamBuilder
    {

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$URLInput$$$outer()
        {
            return $outer;
        }

        public URLInput(ProcessBuilder$ $outer, URL url)
        {
            super($outer, new Serializable($outer, url) {

                public final InputStream apply()
                {
                    return url$1.openStream();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final URL url$1;

                public 
                {
                    this.url$1 = url$1;
                    super();
                }
            }
, url.toString());
        }
    }

    public class FileImpl
        implements ProcessBuilder.FileBuilder
    {

        public ProcessBuilder $hash$greater(File f)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, f);
        }

        public ProcessBuilder $hash$greater$greater(File f)
        {
            return ProcessBuilder.Source.class.$hash$greater$greater(this, f);
        }

        public ProcessBuilder $hash$greater(Function0 out)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, out);
        }

        public ProcessBuilder $hash$greater(ProcessBuilder b)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, b);
        }

        public ProcessBuilder cat()
        {
            return ProcessBuilder.Source.class.cat(this);
        }

        public ProcessBuilder $hash$less(File f)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, f);
        }

        public ProcessBuilder $hash$less(URL f)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, f);
        }

        public ProcessBuilder $hash$less(Function0 in)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, in);
        }

        public ProcessBuilder $hash$less(ProcessBuilder b)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, b);
        }

        public FileInput toSource()
        {
            return new FileInput(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), base);
        }

        public FileOutput toSink()
        {
            return new FileOutput(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), base, false);
        }

        public ProcessBuilder $hash$less$less(File f)
        {
            return $hash$less$less(((ProcessBuilder) (new FileInput(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), f))));
        }

        public ProcessBuilder $hash$less$less(URL u)
        {
            return $hash$less$less(((ProcessBuilder) (new URLInput(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), u))));
        }

        public ProcessBuilder $hash$less$less(Function0 s)
        {
            return $hash$less$less(((ProcessBuilder) (new IStreamBuilder(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), s, "<input stream>"))));
        }

        public ProcessBuilder $hash$less$less(ProcessBuilder b)
        {
            return new PipedBuilder(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), b, new FileOutput(scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer(), base, true), false);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$FileImpl$$$outer()
        {
            return $outer;
        }

        public volatile ProcessBuilder toSink()
        {
            return toSink();
        }

        public volatile ProcessBuilder toSource()
        {
            return toSource();
        }

        private final File base;
        public final ProcessBuilder$ $outer;

        public FileImpl(ProcessBuilder$ $outer, File base)
        {
            this.base = base;
            if($outer == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = $outer;
                super();
                ProcessBuilder.Sink.class.$init$(this);
                ProcessBuilder.Source.class.$init$(this);
                return;
            }
        }
    }

    public class FileInput extends IStreamBuilder
    {

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$FileInput$$$outer()
        {
            return $outer;
        }

        public FileInput(ProcessBuilder$ $outer, File file)
        {
            super($outer, new Serializable($outer, file) {

                public final FileInputStream apply()
                {
                    return new FileInputStream(file$2);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final File file$2;

                public 
                {
                    this.file$2 = file$2;
                    super();
                }
            }
, file.getAbsolutePath());
        }
    }

    public class OrBuilder extends SequentialBuilder
    {

        public ProcessImpl.OrProcess createProcess(ProcessIO io)
        {
            return new ProcessImpl.OrProcess(Process$.MODULE$, first, second, io);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$OrBuilder$$$outer()
        {
            return $outer;
        }

        public volatile ProcessImpl.BasicProcess createProcess(ProcessIO io)
        {
            return createProcess(io);
        }

        private final ProcessBuilder first;
        private final ProcessBuilder second;

        public OrBuilder(ProcessBuilder$ $outer, ProcessBuilder first, ProcessBuilder second)
        {
            this.first = first;
            this.second = second;
            super($outer, first, second, "#||");
        }
    }

    public class FileOutput extends OStreamBuilder
    {

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$FileOutput$$$outer()
        {
            return $outer;
        }

        public FileOutput(ProcessBuilder$ $outer, File file, boolean append)
        {
            super($outer, new Serializable($outer, file, append) {

                public final FileOutputStream apply()
                {
                    return new FileOutputStream(file$1, append$1);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final File file$1;
                private final boolean append$1;

                public 
                {
                    this.file$1 = file$1;
                    this.append$1 = append$1;
                    super();
                }
            }
, file.getAbsolutePath());
        }
    }

    public class AndBuilder extends SequentialBuilder
    {

        public ProcessImpl.AndProcess createProcess(ProcessIO io)
        {
            return new ProcessImpl.AndProcess(Process$.MODULE$, first, second, io);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$AndBuilder$$$outer()
        {
            return $outer;
        }

        public volatile ProcessImpl.BasicProcess createProcess(ProcessIO io)
        {
            return createProcess(io);
        }

        private final ProcessBuilder first;
        private final ProcessBuilder second;

        public AndBuilder(ProcessBuilder$ $outer, ProcessBuilder first, ProcessBuilder second)
        {
            this.first = first;
            this.second = second;
            super($outer, first, second, "#&&");
        }
    }

    public abstract class BasicBuilder extends AbstractBuilder
    {

        public void checkNotThis(ProcessBuilder a)
        {
            Predef$.MODULE$;
            a;
            if(a != null)
                break MISSING_BLOCK_LABEL_16;
            JVM INSTR pop ;
            if(this != null)
                break MISSING_BLOCK_LABEL_27;
            break MISSING_BLOCK_LABEL_23;
            this;
            equals();
            JVM INSTR ifeq 27;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_23;
_L2:
            break MISSING_BLOCK_LABEL_27;
            flag = false;
            break MISSING_BLOCK_LABEL_29;
            boolean flag = true;
            Predef$ predef$;
            predef$;
            if(flag)
                return;
            else
                throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append((new StringBuilder()).append("Compound process '").append(a).append("' cannot contain itself.").toString()).toString());
        }

        public final Process run(ProcessIO io)
        {
            ProcessImpl.BasicProcess p = createProcess(io);
            p.start();
            return p;
        }

        public abstract ProcessImpl.BasicProcess createProcess(ProcessIO processio);

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$BasicBuilder$$$outer()
        {
            return $outer;
        }

        public BasicBuilder(ProcessBuilder$ $outer)
        {
            super($outer);
        }
    }

    public class PipedBuilder extends SequentialBuilder
    {

        public ProcessImpl.PipedProcesses createProcess(ProcessIO io)
        {
            return new ProcessImpl.PipedProcesses(Process$.MODULE$, first, second, io, toError);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$PipedBuilder$$$outer()
        {
            return $outer;
        }

        public volatile ProcessImpl.BasicProcess createProcess(ProcessIO io)
        {
            return createProcess(io);
        }

        private final ProcessBuilder first;
        private final ProcessBuilder second;
        private final boolean toError;

        public PipedBuilder(ProcessBuilder$ $outer, ProcessBuilder first, ProcessBuilder second, boolean toError)
        {
            this.first = first;
            this.second = second;
            this.toError = toError;
            super($outer, first, second, toError ? "#|!" : "#|");
        }
    }

    public class DaemonBuilder extends AbstractBuilder
    {

        public final Process run(ProcessIO io)
        {
            return underlying.run(io.daemonized());
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$DaemonBuilder$$$outer()
        {
            return $outer;
        }

        private final ProcessBuilder underlying;

        public DaemonBuilder(ProcessBuilder$ $outer, ProcessBuilder underlying)
        {
            this.underlying = underlying;
            super($outer);
        }
    }

    public abstract class ThreadBuilder extends AbstractBuilder
    {

        public String toString()
        {
            return toString;
        }

        public Process run(ProcessIO io)
        {
            SyncVar success = new SyncVar();
            success.put(BoxesRunTime.boxToBoolean(false));
            Thread t = Process$.MODULE$.Spawn().apply(new Serializable(io, success) {

                public final void apply()
                {
                    apply$mcV$sp();
                }

                public void apply$mcV$sp()
                {
                    $outer.runImpl.apply(io$1);
                    success$1.set(BoxesRunTime.boxToBoolean(true));
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final ThreadBuilder $outer;
                private final ProcessIO io$1;
                private final SyncVar success$1;

                public 
                {
                    if(ThreadBuilder.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = ThreadBuilder.this;
                        this.io$1 = io$1;
                        this.success$1 = success$1;
                        super();
                        return;
                    }
                }
            }
, io.daemonizeThreads());
            return new ProcessImpl.ThreadProcess(Process$.MODULE$, t, success);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$ThreadBuilder$$$outer()
        {
            return $outer;
        }

        private final String toString;
        public final Function1 scala$sys$process$ProcessBuilderImpl$ThreadBuilder$$runImpl;

        public ThreadBuilder(ProcessBuilder$ $outer, String toString, Function1 runImpl)
        {
            this.toString = toString;
            scala$sys$process$ProcessBuilderImpl$ThreadBuilder$$runImpl = runImpl;
            super($outer);
        }
    }

    public class OStreamBuilder extends ThreadBuilder
    {

        public boolean hasExitValue()
        {
            return false;
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$OStreamBuilder$$$outer()
        {
            return $outer;
        }

        public OStreamBuilder(ProcessBuilder$ $outer, Function0 stream, String label)
        {
            super($outer, label, new Serializable($outer, stream) {

                public final void apply(ProcessIO x$1)
                {
                    x$1.writeInput().apply(BasicIO.Uncloseable..MODULE$.protect((OutputStream)stream$1.apply()));
                }

                public final volatile Object apply(Object v1)
                {
                    apply((ProcessIO)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final Function0 stream$1;

                public 
                {
                    this.stream$1 = stream$1;
                    super();
                }
            }
);
        }
    }

    public class IStreamBuilder extends ThreadBuilder
    {

        public boolean hasExitValue()
        {
            return false;
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$IStreamBuilder$$$outer()
        {
            return $outer;
        }

        public IStreamBuilder(ProcessBuilder$ $outer, Function0 stream, String label)
        {
            super($outer, label, new Serializable($outer, stream) {

                public final void apply(ProcessIO x$2)
                {
                    x$2.processOutput().apply(BasicIO.Uncloseable..MODULE$.protect((InputStream)stream$2.apply()));
                }

                public final volatile Object apply(Object v1)
                {
                    apply((ProcessIO)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final Function0 stream$2;

                public 
                {
                    this.stream$2 = stream$2;
                    super();
                }
            }
);
        }
    }

    public abstract class AbstractBuilder
        implements ProcessBuilder
    {

        public ProcessBuilder $hash$less(File f)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, f);
        }

        public ProcessBuilder $hash$less(URL f)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, f);
        }

        public ProcessBuilder $hash$less(Function0 in)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, in);
        }

        public ProcessBuilder $hash$less(ProcessBuilder b)
        {
            return ProcessBuilder.Sink.class.$hash$less(this, b);
        }

        public ProcessBuilder $hash$greater(File f)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, f);
        }

        public ProcessBuilder $hash$greater$greater(File f)
        {
            return ProcessBuilder.Source.class.$hash$greater$greater(this, f);
        }

        public ProcessBuilder $hash$greater(Function0 out)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, out);
        }

        public ProcessBuilder $hash$greater(ProcessBuilder b)
        {
            return ProcessBuilder.Source.class.$hash$greater(this, b);
        }

        public ProcessBuilder cat()
        {
            return ProcessBuilder.Source.class.cat(this);
        }

        public AbstractBuilder toSource()
        {
            return this;
        }

        public AbstractBuilder toSink()
        {
            return this;
        }

        public ProcessBuilder $hash$bar(ProcessBuilder other)
        {
            boolean flag = other.canPipeTo();
            Predef$ predef$ = Predef$.MODULE$;
            if(flag)
                return new PipedBuilder(scala$sys$process$ProcessBuilderImpl$AbstractBuilder$$$outer(), this, other, false);
            else
                throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("Piping to multiple processes is not supported.").toString());
        }

        public ProcessBuilder $hash$bar$bar(ProcessBuilder other)
        {
            return new OrBuilder(scala$sys$process$ProcessBuilderImpl$AbstractBuilder$$$outer(), this, other);
        }

        public ProcessBuilder $hash$amp$amp(ProcessBuilder other)
        {
            return new AndBuilder(scala$sys$process$ProcessBuilderImpl$AbstractBuilder$$$outer(), this, other);
        }

        public ProcessBuilder $hash$hash$hash(ProcessBuilder other)
        {
            return new SequenceBuilder(scala$sys$process$ProcessBuilderImpl$AbstractBuilder$$$outer(), this, other);
        }

        public Process run()
        {
            return run(false);
        }

        public Process run(boolean connectInput)
        {
            return run(BasicIO$.MODULE$.standard(connectInput));
        }

        public Process run(ProcessLogger log)
        {
            return run(log, false);
        }

        public Process run(ProcessLogger log, boolean connectInput)
        {
            return run(BasicIO$.MODULE$.apply(connectInput, log));
        }

        public String $bang$bang()
        {
            return slurp(None$.MODULE$, false);
        }

        public String $bang$bang(ProcessLogger log)
        {
            return slurp(new Some(log), false);
        }

        public String $bang$bang$less()
        {
            return slurp(None$.MODULE$, true);
        }

        public String $bang$bang$less(ProcessLogger log)
        {
            return slurp(new Some(log), true);
        }

        public Stream lines()
        {
            return lines(false, true, ((Option) (None$.MODULE$)));
        }

        public Stream lines(ProcessLogger log)
        {
            return lines(false, true, ((Option) (new Some(log))));
        }

        public Stream lines_$bang()
        {
            return lines(false, false, None$.MODULE$);
        }

        public Stream lines_$bang(ProcessLogger log)
        {
            return lines(false, false, new Some(log));
        }

        public int $bang()
        {
            return run(false).exitValue();
        }

        public int $bang(ProcessIO io)
        {
            return run(io).exitValue();
        }

        public int $bang(ProcessLogger log)
        {
            return runBuffered(log, false);
        }

        public int $bang$less()
        {
            return run(true).exitValue();
        }

        public int $bang$less(ProcessLogger log)
        {
            return runBuffered(log, true);
        }

        public ProcessBuilder daemonized()
        {
            return new DaemonBuilder(scala$sys$process$ProcessBuilderImpl$AbstractBuilder$$$outer(), this);
        }

        private String slurp(Option log, boolean withIn)
        {
            StringBuffer buffer = new StringBuffer();
            int code = $bang(BasicIO$.MODULE$.apply(withIn, buffer, log));
            if(code == 0)
                return buffer.toString();
            else
                throw package$.MODULE$.error((new StringBuilder()).append("Nonzero exit value: ").append(BoxesRunTime.boxToInteger(code)).toString());
        }

        private Stream lines(boolean withInput, boolean nonZeroException, Option log)
        {
            BasicIO.Streamed streamed = BasicIO.Streamed..MODULE$.apply(nonZeroException);
            Function1 function1;
            BasicIO$ basicio$;
            Process process = run(new ProcessIO(new BasicIO..anonfun.input._cls1(withInput), new BasicIO..anonfun.processFully._cls1(function1 = streamed.process()), (basicio$ = BasicIO$.MODULE$).getErr(log)));
            Serializable serializable = new Serializable(streamed, process) {

                public final void apply()
                {
                    streamed$1.done().apply$mcVI$sp(process$2.exitValue());
                }

                public void apply$mcV$sp()
                {
                    streamed$1.done().apply$mcVI$sp(process$2.exitValue());
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final BasicIO.Streamed streamed$1;
                public final Process process$2;

                public 
                {
                    this.streamed$1 = streamed$1;
                    this.process$2 = process$2;
                    super();
                }
            }
;
            ProcessImpl.Spawn. 1 = Process$.MODULE$.Spawn();
            Thread thread1 = new ProcessImpl.Spawn..anon._cls1(1, serializable);
            thread1.setDaemon(false);
            thread1.start();
            return (Stream)streamed.stream().apply();
        }

        private int runBuffered(ProcessLogger log, boolean connectInput)
        {
            return BoxesRunTime.unboxToInt(log.buffer(new Serializable(log, connectInput) {

                public final int apply()
                {
                    return $outer.run(log$1, connectInput$1).exitValue();
                }

                public int apply$mcI$sp()
                {
                    return $outer.run(log$1, connectInput$1).exitValue();
                }

                public final volatile Object apply()
                {
                    return BoxesRunTime.boxToInteger(apply());
                }

                public static final long serialVersionUID = 0L;
                public final AbstractBuilder $outer;
                public final ProcessLogger log$1;
                public final boolean connectInput$1;

                public 
                {
                    if(AbstractBuilder.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AbstractBuilder.this;
                        this.log$1 = log$1;
                        this.connectInput$1 = connectInput$1;
                        super();
                        return;
                    }
                }
            }
));
        }

        public boolean canPipeTo()
        {
            return false;
        }

        public boolean hasExitValue()
        {
            return true;
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$AbstractBuilder$$$outer()
        {
            return $outer;
        }

        public volatile ProcessBuilder toSink()
        {
            return toSink();
        }

        public volatile ProcessBuilder toSource()
        {
            return toSource();
        }

        public final ProcessBuilder$ $outer;

        public AbstractBuilder(ProcessBuilder$ $outer)
        {
            if($outer == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = $outer;
                super();
                ProcessBuilder.Source.class.$init$(this);
                ProcessBuilder.Sink.class.$init$(this);
                return;
            }
        }

        // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$input$1

/* anonymous class */
        public static class BasicIO..anonfun.input._cls1 extends AbstractFunction1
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


        // Unreferenced inner class scala/sys/process/ProcessImpl$Spawn$$anon$1

/* anonymous class */
        public static class ProcessImpl.Spawn..anon._cls1 extends Thread
        {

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


        // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$processFully$1

/* anonymous class */
        public static class BasicIO..anonfun.processFully._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(InputStream in)
            {
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                BasicIO$.MODULE$.processLinesFully(processLine$1, new BasicIO..anonfun.processFully._cls1..anonfun.apply._cls6(reader));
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

            // Unreferenced inner class scala/sys/process/BasicIO$$anonfun$processFully$1$$anonfun$apply$6

/* anonymous class */
            public class BasicIO..anonfun.processFully._cls1..anonfun.apply._cls6 extends AbstractFunction0
                implements Serializable
            {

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

        }

    }

    public class SequenceBuilder extends SequentialBuilder
    {

        public ProcessImpl.ProcessSequence createProcess(ProcessIO io)
        {
            return new ProcessImpl.ProcessSequence(Process$.MODULE$, first, second, io);
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$SequenceBuilder$$$outer()
        {
            return $outer;
        }

        public volatile ProcessImpl.BasicProcess createProcess(ProcessIO io)
        {
            return createProcess(io);
        }

        private final ProcessBuilder first;
        private final ProcessBuilder second;

        public SequenceBuilder(ProcessBuilder$ $outer, ProcessBuilder first, ProcessBuilder second)
        {
            this.first = first;
            this.second = second;
            super($outer, first, second, "###");
        }
    }

    public abstract class SequentialBuilder extends BasicBuilder
    {

        public String toString()
        {
            return (new StringBuilder()).append(" ( ").append(a).append(" ").append(operatorString).append(" ").append(b).append(" ) ").toString();
        }

        public ProcessBuilder$ scala$sys$process$ProcessBuilderImpl$SequentialBuilder$$$outer()
        {
            return $outer;
        }

        private final ProcessBuilder a;
        private final ProcessBuilder b;
        private final String operatorString;

        public SequentialBuilder(ProcessBuilder$ $outer, ProcessBuilder a, ProcessBuilder b, String operatorString)
        {
            this.a = a;
            this.b = b;
            this.operatorString = operatorString;
            super($outer);
            checkNotThis(a);
            checkNotThis(b);
        }
    }

}

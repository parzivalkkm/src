// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessBuilder.scala

package scala.sys.process;

import java.io.File;
import java.net.URL;
import scala.Function0;
import scala.collection.immutable.Stream;

// Referenced classes of package scala.sys.process:
//            ProcessLogger, Process, ProcessIO, ProcessBuilder$, 
//            ProcessBuilderImpl

public interface ProcessBuilder
    extends Source, Sink
{
    public static interface Sink
    {

        public abstract ProcessBuilder toSink();

        public abstract ProcessBuilder $hash$less(File file);

        public abstract ProcessBuilder $hash$less(URL url);

        public abstract ProcessBuilder $hash$less(Function0 function0);

        public abstract ProcessBuilder $hash$less(ProcessBuilder processbuilder);
    }

    public static interface Source
    {

        public abstract ProcessBuilder toSource();

        public abstract ProcessBuilder $hash$greater(File file);

        public abstract ProcessBuilder $hash$greater$greater(File file);

        public abstract ProcessBuilder $hash$greater(Function0 function0);

        public abstract ProcessBuilder $hash$greater(ProcessBuilder processbuilder);

        public abstract ProcessBuilder cat();
    }

    public static interface URLBuilder
        extends Source
    {
    }

    public static abstract class Sink.class
    {

        public static ProcessBuilder $hash$less(Sink $this, File f)
        {
            return $this.less(new ProcessBuilderImpl.FileInput(ProcessBuilder$.MODULE$, f));
        }

        public static ProcessBuilder $hash$less(Sink $this, URL f)
        {
            return $this.less(new ProcessBuilderImpl.URLInput(ProcessBuilder$.MODULE$, f));
        }

        public static ProcessBuilder $hash$less(Sink $this, Function0 in)
        {
            return $this.less(new ProcessBuilderImpl.IStreamBuilder(ProcessBuilder$.MODULE$, in, "<input stream>"));
        }

        public static ProcessBuilder $hash$less(Sink $this, ProcessBuilder b)
        {
            return new ProcessBuilderImpl.PipedBuilder(ProcessBuilder$.MODULE$, b, $this.toSink(), false);
        }

        public static void $init$(Sink sink)
        {
        }
    }

    public static interface FileBuilder
        extends Sink, Source
    {

        public abstract ProcessBuilder $hash$less$less(File file);

        public abstract ProcessBuilder $hash$less$less(URL url);

        public abstract ProcessBuilder $hash$less$less(Function0 function0);

        public abstract ProcessBuilder $hash$less$less(ProcessBuilder processbuilder);
    }

    public static abstract class Source.class
    {

        public static ProcessBuilder $hash$greater(Source $this, File f)
        {
            return toFile($this, f, false);
        }

        public static ProcessBuilder $hash$greater$greater(Source $this, File f)
        {
            return toFile($this, f, true);
        }

        public static ProcessBuilder $hash$greater(Source $this, Function0 out)
        {
            return $this.greater(new ProcessBuilderImpl.OStreamBuilder(ProcessBuilder$.MODULE$, out, "<output stream>"));
        }

        public static ProcessBuilder $hash$greater(Source $this, ProcessBuilder b)
        {
            return new ProcessBuilderImpl.PipedBuilder(ProcessBuilder$.MODULE$, $this.toSource(), b, false);
        }

        public static ProcessBuilder cat(Source $this)
        {
            return $this.toSource();
        }

        private static ProcessBuilder toFile(Source $this, File f, boolean append)
        {
            return $this.greater(new ProcessBuilderImpl.FileOutput(ProcessBuilder$.MODULE$, f, append));
        }

        public static void $init$(Source source)
        {
        }
    }


    public abstract String $bang$bang();

    public abstract String $bang$bang(ProcessLogger processlogger);

    public abstract String $bang$bang$less();

    public abstract String $bang$bang$less(ProcessLogger processlogger);

    public abstract Stream lines();

    public abstract Stream lines(ProcessLogger processlogger);

    public abstract Stream lines_$bang();

    public abstract Stream lines_$bang(ProcessLogger processlogger);

    public abstract int $bang();

    public abstract int $bang(ProcessLogger processlogger);

    public abstract int $bang$less();

    public abstract int $bang$less(ProcessLogger processlogger);

    public abstract Process run();

    public abstract Process run(ProcessLogger processlogger);

    public abstract Process run(ProcessIO processio);

    public abstract Process run(boolean flag);

    public abstract Process run(ProcessLogger processlogger, boolean flag);

    public abstract ProcessBuilder $hash$amp$amp(ProcessBuilder processbuilder);

    public abstract ProcessBuilder $hash$bar$bar(ProcessBuilder processbuilder);

    public abstract ProcessBuilder $hash$bar(ProcessBuilder processbuilder);

    public abstract ProcessBuilder $hash$hash$hash(ProcessBuilder processbuilder);

    public abstract boolean canPipeTo();

    public abstract boolean hasExitValue();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.sys.process;

import java.io.*;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.net.URL;
import scala.Function1;
import scala.collection.JavaConversions$;
import scala.collection.Seq;
import scala.collection.convert.WrapAsScala;
import scala.collection.immutable.List;
import scala.collection.mutable.Buffer;
import scala.xml.Elem;

// Referenced classes of package scala.sys.process:
//            ProcessImplicits, ProcessBuilder

public final class package$
    implements ProcessImplicits
{

    public Seq buildersToProcess(Seq builders, Function1 convert)
    {
        return ProcessImplicits.class.buildersToProcess(this, builders, convert);
    }

    public ProcessBuilder builderToProcess(ProcessBuilder builder)
    {
        return ProcessImplicits.class.builderToProcess(this, builder);
    }

    public ProcessBuilder.FileBuilder fileToProcess(File file)
    {
        return ProcessImplicits.class.fileToProcess(this, file);
    }

    public ProcessBuilder.URLBuilder urlToProcess(URL url)
    {
        return ProcessImplicits.class.urlToProcess(this, url);
    }

    public ProcessBuilder xmlToProcess(Elem command)
    {
        return ProcessImplicits.class.xmlToProcess(this, command);
    }

    public ProcessBuilder stringToProcess(String command)
    {
        return ProcessImplicits.class.stringToProcess(this, command);
    }

    public ProcessBuilder stringSeqToProcess(Seq command)
    {
        return ProcessImplicits.class.stringSeqToProcess(this, command);
    }

    public List javaVmArguments()
    {
        return JavaConversions$.MODULE$.asScalaBuffer(ManagementFactory.getRuntimeMXBean().getInputArguments()).toList();
    }

    public InputStream stdin()
    {
        return System.in;
    }

    public PrintStream stdout()
    {
        return System.out;
    }

    public PrintStream stderr()
    {
        return System.err;
    }

    private package$()
    {
        ProcessImplicits.class.$init$(this);
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }
}

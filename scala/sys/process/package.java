// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.sys.process;

import java.io.*;
import java.net.URL;
import scala.Function1;
import scala.collection.Seq;
import scala.collection.immutable.List;
import scala.xml.Elem;

// Referenced classes of package scala.sys.process:
//            package$, ProcessBuilder

public final class package
{

    public static ProcessBuilder stringSeqToProcess(Seq seq)
    {
        return package$.MODULE$.stringSeqToProcess(seq);
    }

    public static ProcessBuilder stringToProcess(String s)
    {
        return package$.MODULE$.stringToProcess(s);
    }

    public static ProcessBuilder xmlToProcess(Elem elem)
    {
        return package$.MODULE$.xmlToProcess(elem);
    }

    public static ProcessBuilder.URLBuilder urlToProcess(URL url)
    {
        return package$.MODULE$.urlToProcess(url);
    }

    public static ProcessBuilder.FileBuilder fileToProcess(File file)
    {
        return package$.MODULE$.fileToProcess(file);
    }

    public static ProcessBuilder builderToProcess(ProcessBuilder processbuilder)
    {
        return package$.MODULE$.builderToProcess(processbuilder);
    }

    public static Seq buildersToProcess(Seq seq, Function1 function1)
    {
        return package$.MODULE$.buildersToProcess(seq, function1);
    }

    public static PrintStream stderr()
    {
        return package$.MODULE$.stderr();
    }

    public static PrintStream stdout()
    {
        return package$.MODULE$.stdout();
    }

    public static InputStream stdin()
    {
        return package$.MODULE$.stdin();
    }

    public static List javaVmArguments()
    {
        return package$.MODULE$.javaVmArguments();
    }
}

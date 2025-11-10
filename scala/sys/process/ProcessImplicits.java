// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Process.scala

package scala.sys.process;

import java.io.File;
import java.net.URL;
import scala.Function1;
import scala.collection.Seq;
import scala.xml.Elem;

// Referenced classes of package scala.sys.process:
//            ProcessBuilder

public interface ProcessImplicits
{

    public abstract Seq buildersToProcess(Seq seq, Function1 function1);

    public abstract ProcessBuilder builderToProcess(ProcessBuilder processbuilder);

    public abstract ProcessBuilder.FileBuilder fileToProcess(File file);

    public abstract ProcessBuilder.URLBuilder urlToProcess(URL url);

    public abstract ProcessBuilder xmlToProcess(Elem elem);

    public abstract ProcessBuilder stringToProcess(String s);

    public abstract ProcessBuilder stringSeqToProcess(Seq seq);
}

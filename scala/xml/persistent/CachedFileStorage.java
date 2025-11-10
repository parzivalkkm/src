// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CachedFileStorage.scala

package scala.xml.persistent;

import java.io.*;
import java.nio.channels.Channels;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import scala.*;
import scala.collection.*;
import scala.collection.mutable.StringBuilder;
import scala.io.*;
import scala.runtime.BoxesRunTime;
import scala.util.logging.Logged;
import scala.xml.*;
import scala.xml.parsing.ConstructingParser$;
import scala.xml.parsing.MarkupParser;

public abstract class CachedFileStorage extends Thread
    implements Logged
{

    public void log(String msg)
    {
        scala.util.logging.Logged.class.log(this, msg);
    }

    private File file1()
    {
        return file1;
    }

    private File file2()
    {
        return file2;
    }

    private File theFile()
    {
        return theFile;
    }

    private void theFile_$eq(File x$1)
    {
        theFile = x$1;
    }

    private void _mthswitch()
    {
        this;
        File file;
        File file3 = theFile();
        file3;
        file3;
        file = file1();
        JVM INSTR ifnonnull 22;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(file == null) goto _L4; else goto _L3
_L2:
        file;
        equals();
        JVM INSTR ifeq 36;
           goto _L4 _L3
_L4:
        file2();
          goto _L5
_L3:
        file1();
_L5:
        theFile_$eq();
    }

    public boolean dirty()
    {
        return dirty;
    }

    public void dirty_$eq(boolean x$1)
    {
        dirty = x$1;
    }

    public int interval()
    {
        return interval;
    }

    public Iterator initialNodes()
    {
        scala.Tuple2.mcZZ.sp sp = new scala.Tuple2.mcZZ.sp(file1().exists(), file2().exists());
        Iterator iterator;
        if(sp != null && !sp._1$mcZ$sp() && !sp._2$mcZ$sp())
        {
            theFile_$eq(file1());
            iterator = Iterator$.MODULE$.empty();
        } else
        if(sp != null && sp._1$mcZ$sp() && sp._2$mcZ$sp() && file1().lastModified() < file2().lastModified())
        {
            theFile_$eq(file2());
            iterator = load();
        } else
        if(sp != null && sp._1$mcZ$sp())
        {
            theFile_$eq(file1());
            iterator = load();
        } else
        {
            theFile_$eq(file2());
            iterator = load();
        }
        return iterator;
    }

    public abstract Iterator nodes();

    public abstract void $plus$eq(Node node);

    public abstract void $minus$eq(Node node);

    private Iterator load()
    {
        log((new StringBuilder()).append("[load]\nloading ").append(theFile()).toString());
        scala.io.BufferedSource src = Source$.MODULE$.fromFile(theFile(), Codec$.MODULE$.fallbackSystemCodec());
        log((new StringBuilder()).append("parsing ").append(theFile()).toString());
        Node res = ConstructingParser$.MODULE$.fromSource(src, false).document().docElem().apply(0);
        _mthswitch();
        log("[load done]");
        return res.child().iterator();
    }

    private void save()
    {
        if(dirty())
        {
            log((new StringBuilder()).append("[save]\ndeleting ").append(theFile()).toString());
            theFile().delete();
            log((new StringBuilder()).append("creating new ").append(theFile()).toString());
            theFile().createNewFile();
            FileOutputStream fos = new FileOutputStream(theFile());
            java.nio.channels.FileChannel c = fos.getChannel();
            NodeBuffer $buf = new NodeBuffer();
            $buf.$amp$plus(nodes().toList());
            Elem storageNode = new Elem(null, "nodes", Null$.MODULE$, Predef$.MODULE$.$scope(), false, $buf);
            Writer w = Channels.newWriter(c, "utf-8");
            XML$.MODULE$.write(w, storageNode, "utf-8", true, null, XML$.MODULE$.write$default$6());
            log((new StringBuilder()).append("writing to ").append(theFile()).toString());
            w.close();
            c.close();
            fos.close();
            dirty_$eq(false);
            _mthswitch();
            log("[save done]");
        }
    }

    public void run()
    {
        log((new StringBuilder()).append("[run]\nstarting storage thread, checking every ").append(BoxesRunTime.boxToInteger(interval())).append(" ms").toString());
        do
        {
            Thread.sleep(interval());
            save();
        } while(true);
    }

    public void flush()
    {
        dirty_$eq(true);
        save();
    }

    public CachedFileStorage(File file1)
    {
        this.file1 = file1;
        super();
        scala.util.logging.Logged.class.$init$(this);
        file2 = new File(file1.getParent(), (new StringBuilder()).append(file1.getName()).append("$").toString());
        theFile = null;
        dirty = false;
    }

    private final File file1;
    private final File file2;
    private File theFile;
    private boolean dirty;
    private final int interval = 1000;
}

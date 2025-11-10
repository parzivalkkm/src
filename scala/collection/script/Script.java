// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Message.scala

package scala.collection.script;

import scala.collection.IndexedSeqLike;
import scala.collection.Iterator;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.script:
//            Message

public class Script extends ArrayBuffer
    implements Message
{

    public String toString()
    {
        String res = "Script(";
        Iterator it = iterator();
        for(int i = 1; it.hasNext(); i++)
        {
            if(i > 1)
                res = (new StringBuilder()).append(res).append(", ").toString();
            res = (new StringBuilder()).append(res).append("[").append(BoxesRunTime.boxToInteger(i)).append("] ").append(it.next()).toString();
        }

        return (new StringBuilder()).append(res).append(")").toString();
    }

    public Script()
    {
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyncChannel.scala

package scala.concurrent;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.*;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.concurrent:
//            SyncVar

public class SyncChannel
{

    private List pendingWrites()
    {
        return pendingWrites;
    }

    private void pendingWrites_$eq(List x$1)
    {
        pendingWrites = x$1;
    }

    private List pendingReads()
    {
        return pendingReads;
    }

    private void pendingReads_$eq(List x$1)
    {
        pendingReads = x$1;
    }

    public void write(Object data)
    {
        SyncVar writeReq = new SyncVar();
        SyncChannel syncchannel = this;
        JVM INSTR monitorenter ;
        List list;
        if(pendingReads().isEmpty())
        {
            pendingWrites_$eq(List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(data, writeReq)
            }))).$colon$colon$colon(list = pendingWrites()));
        } else
        {
            SyncVar readReq = (SyncVar)pendingReads().head();
            pendingReads_$eq((List)pendingReads().tail());
            readReq.set(data);
            writeReq.set(BoxesRunTime.boxToBoolean(true));
        }
        this;
        JVM INSTR monitorexit ;
        writeReq.get();
        return;
        syncchannel;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Object read()
    {
        SyncVar readReq = new SyncVar();
        SyncChannel syncchannel = this;
        JVM INSTR monitorenter ;
        List list;
        Tuple2 tuple2_1;
        if(pendingWrites().isEmpty())
        {
            pendingReads_$eq(List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new SyncVar[] {
                readReq
            }))).$colon$colon$colon(list = pendingReads()));
        } else
        {
            tuple2_1 = (Tuple2)pendingWrites().head();
            if(tuple2_1 == null)
                break MISSING_BLOCK_LABEL_156;
            Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
            Object data = tuple2._1();
            SyncVar writeReq = (SyncVar)tuple2._2();
            pendingWrites_$eq((List)pendingWrites().tail());
            writeReq.set(BoxesRunTime.boxToBoolean(true));
            readReq.set(data);
        }
        this;
        JVM INSTR monitorexit ;
        return readReq.get();
        new MatchError(tuple2_1);
        this;
        JVM INSTR monitorexit ;
        throw ;
        syncchannel;
        JVM INSTR monitorexit ;
        throw ;
    }

    public SyncChannel()
    {
        pendingWrites = Nil$.MODULE$;
        pendingReads = Nil$.MODULE$;
    }

    private List pendingWrites;
    private List pendingReads;
}

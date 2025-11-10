// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringOps.scala

package scala.collection.immutable;

import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.StringBuilder$;

// Referenced classes of package scala.collection.immutable:
//            WrappedString, StringOps

public final class StringOps$
{

    public final WrappedString thisCollection$extension(String $this)
    {
        return new WrappedString($this);
    }

    public final WrappedString toCollection$extension(String $this, String repr)
    {
        return new WrappedString(repr);
    }

    public final StringBuilder newBuilder$extension(String $this)
    {
        return StringBuilder$.MODULE$.newBuilder();
    }

    public final char apply$extension(String $this, int index)
    {
        return $this.charAt(index);
    }

    public final String slice$extension(String $this, int from, int until)
    {
        int start = from >= 0 ? from : 0;
        if(until <= start || start >= $this.length())
        {
            return "";
        } else
        {
            int end = until <= length$extension($this) ? until : length$extension($this);
            return $this.substring(start, end);
        }
    }

    public final String toString$extension(String $this)
    {
        return $this;
    }

    public final int length$extension(String $this)
    {
        return $this.length();
    }

    public final WrappedString seq$extension(String $this)
    {
        return new WrappedString($this);
    }

    public final int hashCode$extension(String $this)
    {
        return $this.hashCode();
    }

    public final boolean equals$extension(String $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof StringOps)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        String s = x$1 != null ? ((StringOps)x$1).repr() : null;
        $this;
        if($this != null) goto _L4; else goto _L3
_L3:
        JVM INSTR pop ;
        if(s == null) goto _L6; else goto _L5
_L4:
        s;
        equals();
        JVM INSTR ifeq 61;
           goto _L6 _L5
_L6:
        if(true) goto _L7; else goto _L2
_L5:
        if(true) goto _L2; else goto _L7
_L7:
        true;
          goto _L8
_L2:
        false;
_L8:
        return;
    }

    private StringOps$()
    {
    }

    public static final StringOps$ MODULE$ = this;

    static 
    {
        new StringOps$();
    }
}

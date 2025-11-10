// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopScope.scala

package scala.xml;

import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml:
//            NamespaceBinding, XML$

public final class TopScope$ extends NamespaceBinding
{

    public String getURI(String prefix1)
    {
        prefix1;
        String s = XML$.MODULE$.xml();
        if(prefix1 != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(s == null) goto _L4; else goto _L3
_L2:
        s;
        equals();
        JVM INSTR ifeq 36;
           goto _L4 _L3
_L4:
        XML$.MODULE$.namespace();
          goto _L5
_L3:
        null;
_L5:
        return;
    }

    public String getPrefix(String uri1)
    {
        uri1;
        String s = XML$.MODULE$.namespace();
        if(uri1 != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(s == null) goto _L4; else goto _L3
_L2:
        s;
        equals();
        JVM INSTR ifeq 36;
           goto _L4 _L3
_L4:
        XML$.MODULE$.xml();
          goto _L5
_L3:
        null;
_L5:
        return;
    }

    public String toString()
    {
        return "";
    }

    public String buildString(NamespaceBinding stop)
    {
        return "";
    }

    public void buildString(StringBuilder stringbuilder, NamespaceBinding namespacebinding)
    {
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private TopScope$()
    {
        super(null, null, null);
    }

    public static final TopScope$ MODULE$ = this;

    static 
    {
        new TopScope$();
    }
}

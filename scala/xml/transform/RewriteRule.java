// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RewriteRule.scala

package scala.xml.transform;

import scala.Function1;
import scala.collection.Seq;
import scala.xml.Node;

// Referenced classes of package scala.xml.transform:
//            BasicTransformer

public abstract class RewriteRule extends BasicTransformer
{

    public String name()
    {
        return name;
    }

    public Seq transform(Seq ns)
    {
        return super.transform(ns);
    }

    public Seq transform(Node n)
    {
        return n;
    }

    public RewriteRule()
    {
    }

    private final String name = toString();
}

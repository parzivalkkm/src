// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XhtmlParser.scala

package scala.xml.parsing;

import scala.io.Source;
import scala.xml.NodeSeq;

// Referenced classes of package scala.xml.parsing:
//            XhtmlParser, MarkupParser

public final class XhtmlParser$
{

    public NodeSeq apply(Source source)
    {
        return ((MarkupParser)(new XhtmlParser(source)).initialize()).document();
    }

    private XhtmlParser$()
    {
    }

    public static final XhtmlParser$ MODULE$ = this;

    static 
    {
        new XhtmlParser$();
    }
}

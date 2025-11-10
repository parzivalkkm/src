// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import java.io.Writer;
import scala.collection.Iterator;

// Referenced classes of package scala.text:
//            DocBreak$, Document

public final class DocBreak
{

    public static String toString()
    {
        return DocBreak$.MODULE$.toString();
    }

    public static int hashCode()
    {
        return DocBreak$.MODULE$.hashCode();
    }

    public static boolean canEqual(Object obj)
    {
        return DocBreak$.MODULE$.canEqual(obj);
    }

    public static Iterator productIterator()
    {
        return DocBreak$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return DocBreak$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return DocBreak$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return DocBreak$.MODULE$.productPrefix();
    }

    public static void format(int i, Writer writer)
    {
        DocBreak$.MODULE$.format(i, writer);
    }

    public static Document $colon$div$colon(String s)
    {
        return DocBreak$.MODULE$.$colon$div$colon(s);
    }

    public static Document $colon$div$colon(Document document)
    {
        return DocBreak$.MODULE$.$colon$div$colon(document);
    }

    public static Document $colon$colon(String s)
    {
        return DocBreak$.MODULE$.$colon$colon(s);
    }

    public static Document $colon$colon(Document document)
    {
        return DocBreak$.MODULE$.$colon$colon(document);
    }
}

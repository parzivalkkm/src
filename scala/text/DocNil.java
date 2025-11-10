// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import java.io.Writer;
import scala.collection.Iterator;

// Referenced classes of package scala.text:
//            DocNil$, Document

public final class DocNil
{

    public static String toString()
    {
        return DocNil$.MODULE$.toString();
    }

    public static int hashCode()
    {
        return DocNil$.MODULE$.hashCode();
    }

    public static boolean canEqual(Object obj)
    {
        return DocNil$.MODULE$.canEqual(obj);
    }

    public static Iterator productIterator()
    {
        return DocNil$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return DocNil$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return DocNil$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return DocNil$.MODULE$.productPrefix();
    }

    public static void format(int i, Writer writer)
    {
        DocNil$.MODULE$.format(i, writer);
    }

    public static Document $colon$div$colon(String s)
    {
        return DocNil$.MODULE$.$colon$div$colon(s);
    }

    public static Document $colon$div$colon(Document document)
    {
        return DocNil$.MODULE$.$colon$div$colon(document);
    }

    public static Document $colon$colon(String s)
    {
        return DocNil$.MODULE$.$colon$colon(s);
    }

    public static Document $colon$colon(Document document)
    {
        return DocNil$.MODULE$.$colon$colon(document);
    }
}

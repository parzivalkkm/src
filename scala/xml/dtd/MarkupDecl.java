// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml.dtd:
//            Decl

public abstract class MarkupDecl extends Decl
{

    public abstract StringBuilder buildString(StringBuilder stringbuilder);

    public MarkupDecl()
    {
    }
}

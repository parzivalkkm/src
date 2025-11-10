// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.dtd:
//            MarkupDecl, ElemDecl$, ContentModel$, ContentModel

public class ElemDecl extends MarkupDecl
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return ElemDecl$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return ElemDecl$.MODULE$.curried();
    }

    public String name()
    {
        return name;
    }

    public ContentModel contentModel()
    {
        return contentModel;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        sb.append("<!ELEMENT ").append(name()).append(' ');
        ContentModel$.MODULE$.buildString(contentModel(), sb);
        return sb.append('>');
    }

    public ElemDecl copy(String name, ContentModel contentModel)
    {
        return new ElemDecl(name, contentModel);
    }

    public String copy$default$1()
    {
        return name();
    }

    public ContentModel copy$default$2()
    {
        return contentModel();
    }

    public String productPrefix()
    {
        return "ElemDecl";
    }

    public int productArity()
    {
        return 2;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 1: default 24
    //                   0 46
    //                   1 39;
           goto _L1 _L2 _L3
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
        contentModel();
          goto _L4
_L2:
        name();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof ElemDecl;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof ElemDecl)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        ElemDecl elemdecl;
        String s1;
        elemdecl = (ElemDecl)x$1;
        s1 = name();
        s1;
        s1;
        s = elemdecl.name();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 103;
           goto _L8 _L7
_L8:
        ContentModel contentmodel;
        ContentModel contentmodel1 = contentModel();
        contentmodel1;
        contentmodel1;
        contentmodel = elemdecl.contentModel();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(contentmodel == null) goto _L11; else goto _L7
_L10:
        contentmodel;
        equals();
        JVM INSTR ifeq 103;
           goto _L11 _L7
_L11:
        if(!elemdecl.canEqual(this)) goto _L7; else goto _L12
_L12:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L13
_L4:
        false;
_L13:
        return;
    }

    public ElemDecl(String name, ContentModel contentModel)
    {
        this.name = name;
        this.contentModel = contentModel;
        super();
        scala.Product.class.$init$(this);
    }

    private final String name;
    private final ContentModel contentModel;
}

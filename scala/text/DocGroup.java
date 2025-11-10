// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.text:
//            Document, DocGroup$

public class DocGroup extends Document
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return DocGroup$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return DocGroup$.MODULE$.compose(function1);
    }

    public Document doc()
    {
        return doc;
    }

    public DocGroup copy(Document doc)
    {
        return new DocGroup(doc);
    }

    public Document copy$default$1()
    {
        return doc();
    }

    public String productPrefix()
    {
        return "DocGroup";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return doc();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof DocGroup;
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
        if(x$1 instanceof DocGroup)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Document document;
        DocGroup docgroup;
        Document document1;
        docgroup = (DocGroup)x$1;
        document1 = doc();
        document1;
        document1;
        document = docgroup.doc();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(document == null) goto _L8; else goto _L7
_L6:
        document;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!docgroup.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public DocGroup(Document doc)
    {
        this.doc = doc;
        super();
        scala.Product.class.$init$(this);
    }

    private final Document doc;
}

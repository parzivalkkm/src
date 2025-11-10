// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Comment.scala

package scala.xml;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml:
//            SpecialNode

public class Comment extends SpecialNode
    implements Product, Serializable
{

    public String commentText()
    {
        return commentText;
    }

    public String label()
    {
        return "#REM";
    }

    public String text()
    {
        return "";
    }

    public final boolean doCollectNamespaces()
    {
        return false;
    }

    public final boolean doTransform()
    {
        return false;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append("<!--").append(commentText()).append("-->");
    }

    public Comment copy(String commentText)
    {
        return new Comment(commentText);
    }

    public String copy$default$1()
    {
        return commentText();
    }

    public String productPrefix()
    {
        return "Comment";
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
            return commentText();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public Comment(String commentText)
    {
        this.commentText = commentText;
        super();
        scala.Product.class.$init$(this);
        if(commentText.contains("--"))
            throw new IllegalArgumentException("text contains \"--\"");
        else
            return;
    }

    private final String commentText;
}

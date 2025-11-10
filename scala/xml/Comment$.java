// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Comment.scala

package scala.xml;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml:
//            Comment

public final class Comment$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "Comment";
    }

    public Comment apply(String commentText)
    {
        return new Comment(commentText);
    }

    public Option unapply(Comment x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.commentText()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private Comment$()
    {
    }

    public static final Comment$ MODULE$ = this;

    static 
    {
        new Comment$();
    }
}

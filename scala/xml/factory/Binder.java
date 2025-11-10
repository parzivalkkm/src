// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binder.scala

package scala.xml.factory;

import scala.MatchError;
import scala.Serializable;
import scala.collection.Seq;
import scala.collection.TraversableOnce;
import scala.collection.mutable.ResizableArray;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.xml.*;
import scala.xml.parsing.MarkupHandler;
import scala.xml.parsing.ValidatingMarkupHandler;

public abstract class Binder extends ValidatingMarkupHandler
{

    public boolean preserveWS()
    {
        return preserveWS;
    }

    public NodeBuffer result()
    {
        return result;
    }

    public void result_$eq(NodeBuffer x$1)
    {
        result = x$1;
    }

    public void reportSyntaxError(int i, String s)
    {
    }

    public final ProcInstr procInstr(int pos, String target, String txt)
    {
        return new ProcInstr(target, txt);
    }

    public final Comment comment(int pos, String txt)
    {
        return new Comment(txt);
    }

    public final EntityRef entityRef(int pos, String n)
    {
        return new EntityRef(n);
    }

    public final Text text(int pos, String txt)
    {
        return Text$.MODULE$.apply(txt);
    }

    public final void traverse(Node n)
    {
label0:
        {
            if(n instanceof ProcInstr)
            {
                ProcInstr procinstr = (ProcInstr)n;
                result().$amp$plus(procInstr(0, procinstr.target(), procinstr.text()));
            } else
            if(n instanceof Comment)
            {
                Comment comment1 = (Comment)n;
                result().$amp$plus(comment(0, comment1.text()));
            } else
            if(n instanceof Text)
            {
                Text text1 = (Text)n;
                result().$amp$plus(text(0, (String)text1.data()));
            } else
            if(n instanceof EntityRef)
            {
                EntityRef entityref = (EntityRef)n;
                result().$amp$plus(entityRef(0, entityref.entityName()));
            } else
            {
                if(!(n instanceof Elem))
                    break label0;
                Elem elem = (Elem)n;
                elemStart(0, elem.prefix(), elem.label(), elem.attributes(), elem.scope());
                NodeBuffer old = result();
                result_$eq(new NodeBuffer());
                elem.child().foreach(new Serializable() {

                    public final void apply(Node m)
                    {
                        $outer.traverse(m);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((Node)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final Binder $outer;

            public 
            {
                if(Binder.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binder.this;
                    super();
                    return;
                }
            }
                }
);
                result_$eq(old.$amp$plus(elem(0, elem.prefix(), elem.label(), elem.attributes(), elem.scope(), elem.minimizeEmpty(), NodeSeq$.MODULE$.fromSeq(result())).toList()));
                elemEnd(0, elem.prefix(), elem.label());
            }
            return;
        }
        throw new MatchError(n);
    }

    public final Node validate(Node n)
    {
        rootLabel_$eq(n.label());
        traverse(n);
        return (Node)result().apply(0);
    }

    public final volatile NodeSeq text(int pos, String txt)
    {
        return text(pos, txt);
    }

    public final volatile NodeSeq entityRef(int pos, String n)
    {
        return entityRef(pos, n);
    }

    public final volatile NodeSeq comment(int pos, String comment)
    {
        return comment(pos, comment);
    }

    public final volatile NodeSeq procInstr(int pos, String target, String txt)
    {
        return procInstr(pos, target, txt);
    }

    public Binder(boolean preserveWS)
    {
        this.preserveWS = preserveWS;
        super();
        result = new NodeBuffer();
    }

    private final boolean preserveWS;
    private NodeBuffer result;
}

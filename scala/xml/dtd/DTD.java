// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DTD.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Seq;
import scala.collection.TraversableOnce;
import scala.collection.immutable.*;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.Map;

// Referenced classes of package scala.xml.dtd:
//            ExternalID

public abstract class DTD
{

    public ExternalID externalID()
    {
        return externalID;
    }

    public void externalID_$eq(ExternalID x$1)
    {
        externalID = x$1;
    }

    public List decls()
    {
        return decls;
    }

    public void decls_$eq(List x$1)
    {
        decls = x$1;
    }

    public Seq notations()
    {
        return Nil$.MODULE$;
    }

    public Seq unparsedEntities()
    {
        return Nil$.MODULE$;
    }

    public Map elem()
    {
        return elem;
    }

    public void elem_$eq(Map x$1)
    {
        elem = x$1;
    }

    public Map attr()
    {
        return attr;
    }

    public void attr_$eq(Map x$1)
    {
        attr = x$1;
    }

    public Map ent()
    {
        return ent;
    }

    public void ent_$eq(Map x$1)
    {
        ent = x$1;
    }

    public String toString()
    {
        Predef$ predef$ = Predef$.MODULE$;
        Option option;
        return scala.collection.immutable.StringLike.class.format(new StringOps("DTD [\n%s%s]"), Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            (option = Option$.MODULE$.apply(externalID())).isEmpty() ? "" : option.get(), decls().mkString("", "\n", "\n")
        }))));
    }

    public DTD()
    {
        externalID = null;
        decls = Nil$.MODULE$;
        elem = new HashMap();
        attr = new HashMap();
        ent = new HashMap();
    }

    private ExternalID externalID;
    private List decls;
    private Map elem;
    private Map attr;
    private Map ent;
}

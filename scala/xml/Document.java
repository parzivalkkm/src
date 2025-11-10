// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.xml;

import scala.Option;
import scala.Serializable;
import scala.collection.Seq;
import scala.xml.dtd.DTD;
import scala.xml.pull.XMLEvent;

// Referenced classes of package scala.xml:
//            NodeSeq, Node

public class Document extends NodeSeq
    implements XMLEvent, Serializable
{

    public Seq children()
    {
        return children;
    }

    public void children_$eq(Seq x$1)
    {
        children = x$1;
    }

    public Node docElem()
    {
        return docElem;
    }

    public void docElem_$eq(Node x$1)
    {
        docElem = x$1;
    }

    public DTD dtd()
    {
        return dtd;
    }

    public void dtd_$eq(DTD x$1)
    {
        dtd = x$1;
    }

    public Seq notations()
    {
        return dtd().notations();
    }

    public Seq unparsedEntities()
    {
        return dtd().unparsedEntities();
    }

    public String baseURI()
    {
        return baseURI;
    }

    public void baseURI_$eq(String x$1)
    {
        baseURI = x$1;
    }

    public Option encoding()
    {
        return encoding;
    }

    public void encoding_$eq(Option x$1)
    {
        encoding = x$1;
    }

    public Option standAlone()
    {
        return standAlone;
    }

    public void standAlone_$eq(Option x$1)
    {
        standAlone = x$1;
    }

    public Option version()
    {
        return version;
    }

    public void version_$eq(Option x$1)
    {
        version = x$1;
    }

    public boolean allDeclarationsProcessed()
    {
        return allDeclarationsProcessed;
    }

    public void allDeclarationsProcessed_$eq(boolean x$1)
    {
        allDeclarationsProcessed = x$1;
    }

    public Seq theSeq()
    {
        return docElem();
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof Document)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public Document()
    {
        allDeclarationsProcessed = false;
    }

    public static final long serialVersionUID = 0xe03ab313b6350ddbL;
    private Seq children;
    private Node docElem;
    private DTD dtd;
    private String baseURI;
    private Option encoding;
    private Option standAlone;
    private Option version;
    private boolean allDeclarationsProcessed;
}

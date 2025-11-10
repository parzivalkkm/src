// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggedNodeFactory.scala

package scala.xml.factory;

import scala.collection.Seq;
import scala.util.logging.Logged;
import scala.xml.*;

// Referenced classes of package scala.xml.factory:
//            NodeFactory

public interface LoggedNodeFactory
    extends NodeFactory, Logged
{

    public abstract void scala$xml$factory$LoggedNodeFactory$_setter_$logNode_$eq(boolean flag);

    public abstract void scala$xml$factory$LoggedNodeFactory$_setter_$logText_$eq(boolean flag);

    public abstract void scala$xml$factory$LoggedNodeFactory$_setter_$logComment_$eq(boolean flag);

    public abstract void scala$xml$factory$LoggedNodeFactory$_setter_$logProcInstr_$eq(boolean flag);

    public abstract void scala$xml$factory$LoggedNodeFactory$_setter_$logCompressLevel_$eq(int i);

    public abstract Node scala$xml$factory$LoggedNodeFactory$$super$makeNode(String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, Seq seq);

    public abstract Text scala$xml$factory$LoggedNodeFactory$$super$makeText(String s);

    public abstract Seq scala$xml$factory$LoggedNodeFactory$$super$makeComment(String s);

    public abstract Seq scala$xml$factory$LoggedNodeFactory$$super$makeProcInstr(String s, String s1);

    public abstract boolean logNode();

    public abstract boolean logText();

    public abstract boolean logComment();

    public abstract boolean logProcInstr();

    public abstract int NONE();

    public abstract int CACHE();

    public abstract int FULL();

    public abstract int logCompressLevel();

    public abstract Node makeNode(String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, Seq seq);

    public abstract Text makeText(String s);

    public abstract Seq makeComment(String s);

    public abstract Seq makeProcInstr(String s, String s1);
}

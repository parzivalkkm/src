// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkupHandler.scala

package scala.xml.parsing;

import scala.*;
import scala.collection.TraversableLike;
import scala.collection.generic.FilterMonadic;
import scala.collection.immutable.*;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.Map;
import scala.io.Source;
import scala.io.Source$;
import scala.runtime.*;
import scala.util.logging.Logged;
import scala.xml.*;
import scala.xml.dtd.*;

public abstract class MarkupHandler
    implements Logged
{

    public void log(String msg)
    {
        scala.util.logging.Logged.class.log(this, msg);
    }

    public boolean isValidating()
    {
        return isValidating;
    }

    public List decls()
    {
        return decls;
    }

    public void decls_$eq(List x$1)
    {
        decls = x$1;
    }

    public Map ent()
    {
        return ent;
    }

    public void ent_$eq(Map x$1)
    {
        ent = x$1;
    }

    public ElemDecl lookupElemDecl(String Label)
    {
        Object obj = new Object();
        decls().withFilter(new Serializable(Label) {

            public final boolean apply(Decl check$ifrefutable$1)
            {
                ElemDecl elemdecl;
                if(!(check$ifrefutable$1 instanceof ElemDecl))
                    break MISSING_BLOCK_LABEL_46;
                elemdecl = (ElemDecl)check$ifrefutable$1;
                Label$1;
                String s;
                s = elemdecl.name();
                if(Label$1 != null)
                    break MISSING_BLOCK_LABEL_33;
                JVM INSTR pop ;
                if(s != null)
                    break MISSING_BLOCK_LABEL_46;
                break MISSING_BLOCK_LABEL_40;
                s;
                equals();
                JVM INSTR ifeq 46;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_40;
_L2:
                break MISSING_BLOCK_LABEL_46;
                boolean flag;
                flag = true;
                break MISSING_BLOCK_LABEL_49;
                flag = false;
                return flag;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Decl)v1));
            }

            public static final long serialVersionUID = 0L;
            private final String Label$1;

            public 
            {
                this.Label$1 = Label$1;
                super();
            }
        }
).foreach(new Serializable(Label, obj) {

            public final Nothing$ apply(Decl x$1)
            {
                ElemDecl elemdecl;
                if(!(x$1 instanceof ElemDecl))
                    break MISSING_BLOCK_LABEL_53;
                elemdecl = (ElemDecl)x$1;
                Label$1;
                String s;
                s = elemdecl.name();
                if(Label$1 != null)
                    break MISSING_BLOCK_LABEL_33;
                JVM INSTR pop ;
                if(s != null)
                    break MISSING_BLOCK_LABEL_53;
                break MISSING_BLOCK_LABEL_40;
                s;
                equals();
                JVM INSTR ifeq 53;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_40;
_L2:
                break MISSING_BLOCK_LABEL_53;
                throw new NonLocalReturnControl(nonLocalReturnKey1$1, elemdecl);
                throw new MatchError(x$1);
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((Decl)v1);
            }

            public static final long serialVersionUID = 0L;
            private final String Label$1;
            private final Object nonLocalReturnKey1$1;

            public 
            {
                this.Label$1 = Label$1;
                this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                super();
            }
        }
);
        null;
          goto _L1
        JVM INSTR dup ;
        NonLocalReturnControl nonlocalreturncontrol;
        nonlocalreturncontrol;
        key();
        obj;
        JVM INSTR if_acmpne 62;
           goto _L2 _L3
_L2:
        (ElemDecl)nonlocalreturncontrol.value();
_L1:
        return;
_L3:
        throw nonlocalreturncontrol;
    }

    public Source replacementText(String entityName)
    {
        Source$.MODULE$;
        Some some;
        boolean flag;
        Option option;
        flag = false;
        some = null;
        option = ent().get(entityName);
        if(!(option instanceof Some)) goto _L2; else goto _L1
_L1:
        flag = true;
        if(!((some = (Some)option).x() instanceof ParsedEntityDecl)) goto _L2; else goto _L3
_L3:
        ParsedEntityDecl parsedentitydecl = (ParsedEntityDecl)some.x();
        if(!(parsedentitydecl.entdef() instanceof IntDef)) goto _L2; else goto _L4
_L4:
        String s;
        IntDef intdef = (IntDef)parsedentitydecl.entdef();
        s = intdef.value();
          goto _L5
_L2:
        if(!flag || !(some.x() instanceof ParameterEntityDecl)) goto _L7; else goto _L6
_L6:
        ParameterEntityDecl parameterentitydecl = (ParameterEntityDecl)some.x();
        if(!(parameterentitydecl.entdef() instanceof IntDef)) goto _L7; else goto _L8
_L8:
        IntDef intdef1 = (IntDef)parameterentitydecl.entdef();
        Predef$ predef$ = Predef$.MODULE$;
        s = (new StringOps(" %s ")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            intdef1.value()
        }))));
          goto _L5
_L7:
        if(!flag) goto _L10; else goto _L9
_L9:
        Predef$ predef$1 = Predef$.MODULE$;
        s = (new StringOps("<!-- %s; -->")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            entityName
        }))));
          goto _L5
_L10:
        None$.MODULE$;
        if(None$.MODULE$ != null) goto _L12; else goto _L11
_L11:
        JVM INSTR pop ;
        if(option == null) goto _L14; else goto _L13
_L12:
        option;
        equals();
        JVM INSTR ifeq 282;
           goto _L14 _L13
_L14:
        Predef$ predef$2 = Predef$.MODULE$;
        s = (new StringOps("<!-- unknown entity %s; -->")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            entityName
        }))));
_L5:
        s;
        fromString();
        return;
_L13:
        throw new MatchError(option);
    }

    public void endDTD(String s)
    {
    }

    public void elemStart(int i, String s, String s1, MetaData metadata, NamespaceBinding namespacebinding)
    {
    }

    public void elemEnd(int i, String s, String s1)
    {
    }

    public abstract NodeSeq elem(int i, String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, boolean flag, NodeSeq nodeseq);

    public abstract NodeSeq procInstr(int i, String s, String s1);

    public abstract NodeSeq comment(int i, String s);

    public abstract NodeSeq entityRef(int i, String s);

    public abstract NodeSeq text(int i, String s);

    public void elemDecl(String s, String s1)
    {
    }

    public void attListDecl(String s, List list)
    {
    }

    private void someEntityDecl(String name, EntityDef edef, Function2 f)
    {
        if(!(edef instanceof ExtDef) || isValidating())
        {
            EntityDecl y = (EntityDecl)f.apply(name, edef);
            decls_$eq(decls().$colon$colon(y));
            ent().update(name, y);
        }
    }

    public void parameterEntityDecl(String name, EntityDef edef)
    {
        someEntityDecl(name, edef, new Serializable() {

            public final ParameterEntityDecl apply(String name, EntityDef entdef)
            {
                return new ParameterEntityDecl(name, entdef);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((String)v1, (EntityDef)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void parsedEntityDecl(String name, EntityDef edef)
    {
        someEntityDecl(name, edef, new Serializable() {

            public final ParsedEntityDecl apply(String name, EntityDef entdef)
            {
                return new ParsedEntityDecl(name, entdef);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((String)v1, (EntityDef)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void peReference(String name)
    {
        decls_$eq(decls().$colon$colon(new PEReference(name)));
    }

    public void unparsedEntityDecl(String s, ExternalID externalid, String s1)
    {
    }

    public void notationDecl(String s, ExternalID externalid)
    {
    }

    public abstract void reportSyntaxError(int i, String s);

    public MarkupHandler()
    {
        scala.util.logging.Logged.class.$init$(this);
        decls = Nil$.MODULE$;
        ent = new HashMap();
    }

    private final boolean isValidating = false;
    private List decls;
    private Map ent;
}

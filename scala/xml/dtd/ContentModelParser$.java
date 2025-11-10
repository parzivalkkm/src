// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModelParser.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.sys.package$;
import scala.util.regexp.Base;
import scala.util.regexp.WordExp;

// Referenced classes of package scala.xml.dtd:
//            Scanner, Tokens, ContentModel$, ELEMENTS, 
//            MIXED, PCDATA$, ANY$, EMPTY$, 
//            ContentModel

public final class ContentModelParser$ extends Scanner
{

    public ContentModel parse(String s)
    {
        initScanner(s);
        return contentspec();
    }

    public void accept(int tok)
    {
        if(token() != tok)
        {
            throw tok != 6 || token() != 10 ? package$.MODULE$.error((new StringBuilder()).append("expected ").append(token2string(tok)).append(", got unexpected token:").append(token2string(token())).toString()) : package$.MODULE$.error("in DTDs, \nmixed content models must be like (#PCDATA|Name|Name|...)*");
        } else
        {
            nextToken();
            return;
        }
    }

    public scala.util.regexp.Base.RegExp maybeSuffix(scala.util.regexp.Base.RegExp s)
    {
        int i = token();
        i;
        JVM INSTR tableswitch 6 8: default 32
    //                   6 125
    //                   7 78
    //                   8 36;
           goto _L1 _L2 _L3 _L4
_L1:
        s;
          goto _L5
_L4:
        nextToken();
        ContentModel$.MODULE$.Alt().apply(Predef$.MODULE$.wrapRefArray((Object[])(new scala.util.regexp.Base.RegExp[] {
            ContentModel$.MODULE$.Eps(), s
        })));
          goto _L5
_L3:
        nextToken();
        ContentModel$.MODULE$.Sequ().apply(Predef$.MODULE$.wrapRefArray((Object[])(new scala.util.regexp.Base.RegExp[] {
            s, new scala.util.regexp.Base.Star(ContentModel$.MODULE$, s)
        })));
          goto _L5
_L2:
        nextToken();
        new scala.util.regexp.Base.Star(ContentModel$.MODULE$, s);
_L5:
        return;
    }

    public ContentModel contentspec()
    {
        int i = token();
        i;
        JVM INSTR lookupswitch 2: default 32
    //                   1: 208
    //                   3: 65;
           goto _L1 _L2 _L3
_L1:
        throw package$.MODULE$.error((new StringBuilder()).append("unexpected token:").append(token2string(token())).toString());
_L3:
        nextToken();
        sOpt();
        if(token() == 0) goto _L5; else goto _L4
_L4:
        new ELEMENTS(regexp());
          goto _L6
_L5:
        int j;
        nextToken();
        j = token();
        j;
        JVM INSTR lookupswitch 2: default 132
    //                   4: 202
    //                   9: 165;
           goto _L7 _L8 _L9
_L7:
        throw package$.MODULE$.error((new StringBuilder()).append("unexpected token:").append(token2string(token())).toString());
_L9:
        MIXED res;
        res = new MIXED(choiceRest(ContentModel$.MODULE$.Eps()));
        sOpt();
        accept(4);
        accept(6);
        res;
          goto _L6
_L8:
        PCDATA$.MODULE$;
          goto _L6
_L2:
        String s = value();
        "ANY";
        if("ANY" != null) goto _L11; else goto _L10
_L10:
        JVM INSTR pop ;
        if(s == null) goto _L13; else goto _L12
_L11:
        s;
        equals();
        JVM INSTR ifeq 245;
           goto _L13 _L12
_L13:
        Object obj = ANY$.MODULE$;
          goto _L14
_L12:
        "EMPTY";
        if("EMPTY" != null) goto _L16; else goto _L15
_L15:
        JVM INSTR pop ;
        if(s == null) goto _L18; else goto _L17
_L16:
        s;
        equals();
        JVM INSTR ifeq 276;
           goto _L18 _L17
_L18:
        obj = EMPTY$.MODULE$;
_L14:
        obj;
_L6:
        return;
_L17:
        throw package$.MODULE$.error((new StringBuilder()).append("expected ANY, EMPTY or '(' instead of ").append(value()).toString());
    }

    public void sOpt()
    {
        if(token() == 13)
            nextToken();
    }

    public scala.util.regexp.Base.RegExp regexp()
    {
        scala.util.regexp.Base.RegExp p;
        p = particle();
        sOpt();
        this;
        int i = token();
        i;
        JVM INSTR lookupswitch 3: default 52
    //                   4: 96
    //                   5: 64
    //                   9: 80;
           goto _L1 _L2 _L3 _L4
_L1:
        throw new MatchError(BoxesRunTime.boxToInteger(i));
_L3:
        scala.util.regexp.Base.RegExp q;
        q = seqRest(p);
        accept(4);
        q;
          goto _L5
_L4:
        scala.util.regexp.Base.Alt q;
        q = choiceRest(p);
        accept(4);
        q;
          goto _L5
_L2:
        nextToken();
        p;
_L5:
        maybeSuffix();
        return;
    }

    public scala.util.regexp.Base.RegExp seqRest(scala.util.regexp.Base.RegExp p)
    {
        List k = List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new scala.util.regexp.Base.RegExp[] {
            p
        })));
        for(; token() == 5; sOpt())
        {
            nextToken();
            sOpt();
            scala.util.regexp.Base.RegExp regexp1 = particle();
            k = k.$colon$colon(regexp1);
        }

        return ContentModel$.MODULE$.Sequ().apply(k.reverse());
    }

    public scala.util.regexp.Base.Alt choiceRest(scala.util.regexp.Base.RegExp p)
    {
        List k = List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new scala.util.regexp.Base.RegExp[] {
            p
        })));
        for(; token() == 9; sOpt())
        {
            nextToken();
            sOpt();
            scala.util.regexp.Base.RegExp regexp1 = particle();
            k = k.$colon$colon(regexp1);
        }

        return ContentModel$.MODULE$.Alt().apply(k.reverse());
    }

    public scala.util.regexp.Base.RegExp particle()
    {
        int i = token();
        i;
        JVM INSTR lookupswitch 2: default 32
    //                   1: 65
    //                   3: 99;
           goto _L1 _L2 _L3
_L1:
        throw package$.MODULE$.error((new StringBuilder()).append("expected '(' or Name, got:").append(token2string(token())).toString());
_L2:
        scala.util.regexp.WordExp.Letter a;
        a = new scala.util.regexp.WordExp.Letter(ContentModel$.MODULE$, new ContentModel.ElemName(value()));
        nextToken();
        maybeSuffix(a);
          goto _L4
_L3:
        nextToken();
        sOpt();
        regexp();
_L4:
        return;
    }

    public scala.util.regexp.WordExp.Letter atom()
    {
        int i = token();
        scala.util.regexp.WordExp.Letter a;
        switch(i)
        {
        default:
            throw package$.MODULE$.error((new StringBuilder()).append("expected Name, got:").append(token2string(token())).toString());

        case 1: // '\001'
            a = new scala.util.regexp.WordExp.Letter(ContentModel$.MODULE$, new ContentModel.ElemName(value()));
            break;
        }
        nextToken();
        return a;
    }

    private ContentModelParser$()
    {
    }

    public static final ContentModelParser$ MODULE$ = this;

    static 
    {
        new ContentModelParser$();
    }
}

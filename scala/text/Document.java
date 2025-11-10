// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import java.io.Writer;
import scala.*;
import scala.collection.LinearSeqOptimized;
import scala.collection.generic.SeqFactory;
import scala.collection.immutable.*;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.text:
//            Document$, DocCons, DocText, DocBreak$, 
//            DocGroup, DocNil$, DocNest

public abstract class Document
{

    public static Document nest(int i, Document document)
    {
        return Document$.MODULE$.nest(i, document);
    }

    public static Document group(Document document)
    {
        return Document$.MODULE$.group(document);
    }

    public static Document text(String s)
    {
        return Document$.MODULE$.text(s);
    }

    public static DocBreak$ _mthbreak()
    {
        return Document$.MODULE$._mthbreak();
    }

    public static DocNil$ empty()
    {
        return Document$.MODULE$.empty();
    }

    public Document $colon$colon(Document hd)
    {
        return new DocCons(hd, this);
    }

    public Document $colon$colon(String hd)
    {
        return new DocCons(new DocText(hd), this);
    }

    public Document $colon$div$colon(Document hd)
    {
        DocBreak$ docbreak$ = DocBreak$.MODULE$;
        return $colon$colon(docbreak$).$colon$colon(hd);
    }

    public Document $colon$div$colon(String hd)
    {
        DocBreak$ docbreak$ = DocBreak$.MODULE$;
        return $colon$colon(docbreak$).$colon$colon(hd);
    }

    public void format(int width, Writer writer)
    {
        Tuple3 tuple3;
        fmt$1(0, Nil$.MODULE$.$colon$colon(tuple3 = new Tuple3(BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToBoolean(false), new DocGroup(this))), width, writer);
    }

    private final boolean fits$1(int w, List state)
    {
_L8:
        boolean flag;
        boolean flag1;
        scala.collection.immutable..colon.colon colon;
        flag1 = false;
        colon = null;
        if(w < 0)
        {
            flag = false;
            break MISSING_BLOCK_LABEL_594;
        }
        Some some = List$.MODULE$.unapplySeq(state);
        if(!some.isEmpty() && some.get() != null && ((LinearSeqOptimized)some.get()).lengthCompare(0) == 0)
        {
            flag = true;
            break MISSING_BLOCK_LABEL_594;
        }
        if(!(state instanceof scala.collection.immutable..colon.colon))
            break MISSING_BLOCK_LABEL_131;
        flag1 = true;
        if((colon = (scala.collection.immutable..colon.colon)state).hd$1() == null)
            break MISSING_BLOCK_LABEL_131;
        DocNil$.MODULE$;
        Object obj;
        obj = ((Tuple3)colon.hd$1())._3();
        if(DocNil$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_114;
        JVM INSTR pop ;
        if(obj != null)
            break MISSING_BLOCK_LABEL_131;
        break MISSING_BLOCK_LABEL_122;
        obj;
        equals();
        JVM INSTR ifeq 131;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_122;
_L2:
        break MISSING_BLOCK_LABEL_131;
        state = colon.tl$1();
        continue; /* Loop/switch isn't completed */
        if(flag1 && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocCons))
        {
            DocCons doccons = (DocCons)((Tuple3)colon.hd$1())._3();
            Tuple3 tuple3_1 = new Tuple3(((Tuple3)colon.hd$1())._1(), ((Tuple3)colon.hd$1())._2(), doccons.hd());
            Tuple3 tuple3 = new Tuple3(((Tuple3)colon.hd$1())._1(), ((Tuple3)colon.hd$1())._2(), doccons.tl());
            state = colon.tl$1().$colon$colon(tuple3).$colon$colon(tuple3_1);
            continue; /* Loop/switch isn't completed */
        }
        if(flag1 && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocText))
        {
            DocText doctext = (DocText)((Tuple3)colon.hd$1())._3();
            state = colon.tl$1();
            w = w - doctext.txt().length();
            continue; /* Loop/switch isn't completed */
        }
        if(flag1 && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocNest))
        {
            DocNest docnest = (DocNest)((Tuple3)colon.hd$1())._3();
            Tuple3 tuple3_2 = new Tuple3(BoxesRunTime.boxToInteger(BoxesRunTime.unboxToInt(((Tuple3)colon.hd$1())._1()) + docnest.indent()), ((Tuple3)colon.hd$1())._2(), docnest.doc());
            state = colon.tl$1().$colon$colon(tuple3_2);
            continue; /* Loop/switch isn't completed */
        }
        if(!flag1 || colon.hd$1() == null || BoxesRunTime.unboxToBoolean(((Tuple3)colon.hd$1())._2()))
            break MISSING_BLOCK_LABEL_523;
        DocBreak$.MODULE$;
        Object obj1;
        obj1 = ((Tuple3)colon.hd$1())._3();
        if(DocBreak$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_502;
        JVM INSTR pop ;
        if(obj1 != null)
            break MISSING_BLOCK_LABEL_523;
        break MISSING_BLOCK_LABEL_510;
        obj1;
        equals();
        JVM INSTR ifeq 523;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_510;
_L4:
        break MISSING_BLOCK_LABEL_523;
        state = colon.tl$1();
        w = w - 1;
        continue; /* Loop/switch isn't completed */
        if(!flag1 || colon.hd$1() == null || !BoxesRunTime.unboxToBoolean(((Tuple3)colon.hd$1())._2()))
            break MISSING_BLOCK_LABEL_597;
        DocBreak$.MODULE$;
        Object obj2;
        obj2 = ((Tuple3)colon.hd$1())._3();
        if(DocBreak$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_583;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_597;
        break MISSING_BLOCK_LABEL_591;
        obj2;
        equals();
        JVM INSTR ifeq 597;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_591;
_L6:
        break MISSING_BLOCK_LABEL_597;
        flag = true;
        return flag;
        if(flag1 && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocGroup))
        {
            DocGroup docgroup = (DocGroup)((Tuple3)colon.hd$1())._3();
            Tuple3 tuple3_3 = new Tuple3(((Tuple3)colon.hd$1())._1(), BoxesRunTime.boxToBoolean(false), docgroup.doc());
            state = colon.tl$1().$colon$colon(tuple3_3);
        } else
        {
            throw new MatchError(state);
        }
        if(true) goto _L8; else goto _L7
_L7:
    }

    private final void spaces$1(int n, Writer writer$1)
    {
        int rem;
        for(rem = n; rem >= 16; rem -= 16)
            writer$1.write("                ");

        if(rem >= 8)
        {
            writer$1.write("        ");
            rem -= 8;
        }
        if(rem >= 4)
        {
            writer$1.write("    ");
            rem -= 4;
        }
        if(rem >= 2)
        {
            writer$1.write("  ");
            rem -= 2;
        }
        if(rem == 1)
            writer$1.write(" ");
    }

    private final void fmt$1(int k, List state, int width$1, Writer writer$1)
    {
_L8:
        boolean flag;
        scala.collection.immutable..colon.colon colon;
        flag = false;
        colon = null;
        Some some = List$.MODULE$.unapplySeq(state);
        if(!some.isEmpty() && some.get() != null && ((LinearSeqOptimized)some.get()).lengthCompare(0) == 0)
            break; /* Loop/switch isn't completed */
        if(!(state instanceof scala.collection.immutable..colon.colon))
            break MISSING_BLOCK_LABEL_118;
        flag = true;
        if((colon = (scala.collection.immutable..colon.colon)state).hd$1() == null)
            break MISSING_BLOCK_LABEL_118;
        DocNil$.MODULE$;
        Object obj;
        obj = ((Tuple3)colon.hd$1())._3();
        if(DocNil$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_101;
        JVM INSTR pop ;
        if(obj != null)
            break MISSING_BLOCK_LABEL_118;
        break MISSING_BLOCK_LABEL_109;
        obj;
        equals();
        JVM INSTR ifeq 118;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_109;
_L2:
        break MISSING_BLOCK_LABEL_118;
        state = colon.tl$1();
        continue; /* Loop/switch isn't completed */
        if(flag && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocCons))
        {
            DocCons doccons = (DocCons)((Tuple3)colon.hd$1())._3();
            Tuple3 tuple3_1 = new Tuple3(((Tuple3)colon.hd$1())._1(), ((Tuple3)colon.hd$1())._2(), doccons.hd());
            Tuple3 tuple3 = new Tuple3(((Tuple3)colon.hd$1())._1(), ((Tuple3)colon.hd$1())._2(), doccons.tl());
            state = colon.tl$1().$colon$colon(tuple3).$colon$colon(tuple3_1);
            continue; /* Loop/switch isn't completed */
        }
        if(flag && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocText))
        {
            DocText doctext = (DocText)((Tuple3)colon.hd$1())._3();
            writer$1.write(doctext.txt());
            state = colon.tl$1();
            k = k + doctext.txt().length();
            continue; /* Loop/switch isn't completed */
        }
        if(flag && colon.hd$1() != null && (((Tuple3)colon.hd$1())._3() instanceof DocNest))
        {
            DocNest docnest = (DocNest)((Tuple3)colon.hd$1())._3();
            Tuple3 tuple3_2 = new Tuple3(BoxesRunTime.boxToInteger(BoxesRunTime.unboxToInt(((Tuple3)colon.hd$1())._1()) + docnest.indent()), ((Tuple3)colon.hd$1())._2(), docnest.doc());
            state = colon.tl$1().$colon$colon(tuple3_2);
            continue; /* Loop/switch isn't completed */
        }
        if(!flag || colon.hd$1() == null || !BoxesRunTime.unboxToBoolean(((Tuple3)colon.hd$1())._2()))
            break MISSING_BLOCK_LABEL_558;
        DocBreak$.MODULE$;
        Object obj1;
        obj1 = ((Tuple3)colon.hd$1())._3();
        if(DocBreak$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_499;
        JVM INSTR pop ;
        if(obj1 != null)
            break MISSING_BLOCK_LABEL_558;
        break MISSING_BLOCK_LABEL_507;
        obj1;
        equals();
        JVM INSTR ifeq 558;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_507;
_L4:
        break MISSING_BLOCK_LABEL_558;
        writer$1.write("\n");
        spaces$1(BoxesRunTime.unboxToInt(((Tuple3)colon.hd$1())._1()), writer$1);
        state = colon.tl$1();
        k = BoxesRunTime.unboxToInt(((Tuple3)colon.hd$1())._1());
        continue; /* Loop/switch isn't completed */
        if(!flag || colon.hd$1() == null || BoxesRunTime.unboxToBoolean(((Tuple3)colon.hd$1())._2()))
            break MISSING_BLOCK_LABEL_646;
        DocBreak$.MODULE$;
        Object obj2;
        obj2 = ((Tuple3)colon.hd$1())._3();
        if(DocBreak$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_618;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_646;
        break MISSING_BLOCK_LABEL_626;
        obj2;
        equals();
        JVM INSTR ifeq 646;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_626;
_L6:
        break MISSING_BLOCK_LABEL_646;
        writer$1.write(" ");
        state = colon.tl$1();
        k = k + 1;
        continue; /* Loop/switch isn't completed */
        if(!flag || colon.hd$1() == null || !(((Tuple3)colon.hd$1())._3() instanceof DocGroup))
            break; /* Loop/switch isn't completed */
        DocGroup docgroup = (DocGroup)((Tuple3)colon.hd$1())._3();
        Tuple3 tuple3_3;
        boolean fitsFlat = fits$1(width$1 - k, colon.tl$1().$colon$colon(tuple3_3 = new Tuple3(((Tuple3)colon.hd$1())._1(), BoxesRunTime.boxToBoolean(false), docgroup.doc())));
        Tuple3 tuple3_4 = new Tuple3(((Tuple3)colon.hd$1())._1(), BoxesRunTime.boxToBoolean(!fitsFlat), docgroup.doc());
        state = colon.tl$1().$colon$colon(tuple3_4);
        if(true) goto _L8; else goto _L7
_L7:
    }

    public Document()
    {
    }
}

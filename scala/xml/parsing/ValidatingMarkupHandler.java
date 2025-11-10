// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidatingMarkupHandler.scala

package scala.xml.parsing;

import scala.*;
import scala.collection.IterableLike;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.util.automata.DetWordAutom;
import scala.xml.MetaData;
import scala.xml.NamespaceBinding;
import scala.xml.dtd.*;

// Referenced classes of package scala.xml.parsing:
//            MarkupHandler

public abstract class ValidatingMarkupHandler extends MarkupHandler
{

    public String rootLabel()
    {
        return rootLabel;
    }

    public void rootLabel_$eq(String x$1)
    {
        rootLabel = x$1;
    }

    public List qStack()
    {
        return qStack;
    }

    public void qStack_$eq(List x$1)
    {
        qStack = x$1;
    }

    public int qCurrent()
    {
        return qCurrent;
    }

    public void qCurrent_$eq(int x$1)
    {
        qCurrent = x$1;
    }

    public List declStack()
    {
        return declStack;
    }

    public void declStack_$eq(List x$1)
    {
        declStack = x$1;
    }

    public ElemDecl declCurrent()
    {
        return declCurrent;
    }

    public void declCurrent_$eq(ElemDecl x$1)
    {
        declCurrent = x$1;
    }

    public final boolean isValidating()
    {
        return true;
    }

    public void log(String s)
    {
    }

    public void endDTD(String n)
    {
        rootLabel_$eq(n);
    }

    public void elemStart(int pos, String pre, String label, MetaData attrs, NamespaceBinding scope)
    {
        log((new StringBuilder()).append("[qCurrent = ").append(BoxesRunTime.boxToInteger(qCurrent())).append(" visiting ").append(label).append("]").toString());
        if(qCurrent() != -1)
            break MISSING_BLOCK_LABEL_115;
        log("  checking root");
        label;
        String s;
        s = rootLabel();
        if(label != null)
            break MISSING_BLOCK_LABEL_77;
        JVM INSTR pop ;
        if(s == null)
            break MISSING_BLOCK_LABEL_271;
        break MISSING_BLOCK_LABEL_85;
        s;
        equals();
        JVM INSTR ifne 271;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_85;
_L2:
        break MISSING_BLOCK_LABEL_271;
        reportValidationError(pos, (new StringBuilder()).append("this element should be ").append(rootLabel()).toString());
        break MISSING_BLOCK_LABEL_271;
        ContentModel contentmodel;
        log("  checking node");
        contentmodel = declCurrent().contentModel();
        ANY$.MODULE$;
        if(ANY$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_146;
        JVM INSTR pop ;
        if(contentmodel == null)
            break MISSING_BLOCK_LABEL_271;
        break MISSING_BLOCK_LABEL_154;
        contentmodel;
        equals();
        JVM INSTR ifne 271;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_154;
_L4:
        break MISSING_BLOCK_LABEL_271;
        EMPTY$.MODULE$;
        if(EMPTY$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_170;
        JVM INSTR pop ;
        if(contentmodel != null)
            break MISSING_BLOCK_LABEL_188;
        break MISSING_BLOCK_LABEL_178;
        contentmodel;
        equals();
        JVM INSTR ifeq 188;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_178;
_L6:
        break MISSING_BLOCK_LABEL_188;
        reportValidationError(pos, "DTD says, no elems, no text allowed here");
        break MISSING_BLOCK_LABEL_271;
        PCDATA$.MODULE$;
        if(PCDATA$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_204;
        JVM INSTR pop ;
        if(contentmodel != null)
            break MISSING_BLOCK_LABEL_222;
        break MISSING_BLOCK_LABEL_212;
        contentmodel;
        equals();
        JVM INSTR ifeq 222;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_212;
_L8:
        break MISSING_BLOCK_LABEL_222;
        reportValidationError(pos, "DTD says, no elements allowed here");
        break MISSING_BLOCK_LABEL_271;
        if(contentmodel instanceof MIXED)
        {
            MIXED mixed = (MIXED)contentmodel;
            advanceDFA$1(mixed, pos, label);
        } else
        {
            if(!(contentmodel instanceof ELEMENTS))
                break MISSING_BLOCK_LABEL_333;
            ELEMENTS elements = (ELEMENTS)contentmodel;
            advanceDFA$1(elements, pos, label);
        }
        int i;
        qStack_$eq(qStack().$colon$colon(BoxesRunTime.boxToInteger(i = qCurrent())));
        ElemDecl elemdecl;
        declStack_$eq(declStack().$colon$colon(elemdecl = declCurrent()));
        declCurrent_$eq(lookupElemDecl(label));
        qCurrent_$eq(0);
        log("  done  now");
        return;
        throw new MatchError(contentmodel);
    }

    public void elemEnd(int pos, String pre, String label)
    {
        log("  elemEnd");
        qCurrent_$eq(BoxesRunTime.unboxToInt(qStack().head()));
        qStack_$eq((List)qStack().tail());
        declCurrent_$eq((ElemDecl)declStack().head());
        declStack_$eq((List)declStack().tail());
        log((new StringBuilder()).append("    qCurrent now").append(BoxesRunTime.boxToInteger(qCurrent())).toString());
        log((new StringBuilder()).append("    declCurrent now").append(declCurrent()).toString());
    }

    public final void elemDecl(String name, String cmstr)
    {
        ElemDecl elemdecl;
        decls_$eq(decls().$colon$colon(elemdecl = new ElemDecl(name, ContentModel$.MODULE$.parse(cmstr))));
    }

    public final void attListDecl(String name, List attList)
    {
        AttListDecl attlistdecl;
        decls_$eq(decls().$colon$colon(attlistdecl = new AttListDecl(name, attList)));
    }

    public final void unparsedEntityDecl(String name, ExternalID extID, String notat)
    {
        UnparsedEntityDecl unparsedentitydecl;
        decls_$eq(decls().$colon$colon(unparsedentitydecl = new UnparsedEntityDecl(name, extID, notat)));
    }

    public final void notationDecl(String notat, ExternalID extID)
    {
        NotationDecl notationdecl;
        decls_$eq(decls().$colon$colon(notationdecl = new NotationDecl(notat, extID)));
    }

    public final void peReference(String name)
    {
        PEReference pereference;
        decls_$eq(decls().$colon$colon(pereference = new PEReference(name)));
    }

    public abstract void reportValidationError(int i, String s);

    private final void advanceDFA$1(DFAContentModel dm, int pos$1, String label$1)
    {
        Map trans = dm.dfa().delta()[qCurrent()];
        log((new StringBuilder()).append("advanceDFA(dm): ").append(dm).toString());
        log((new StringBuilder()).append("advanceDFA(trans): ").append(trans).toString());
        Option option = trans.get(new scala.xml.dtd.ContentModel.ElemName(label$1));
        if(option instanceof Some)
        {
            Some some = (Some)option;
            qCurrent_$eq(BoxesRunTime.unboxToInt(some.x()));
        } else
        {
            reportValidationError(pos$1, (new StringBuilder()).append("DTD says, wrong element, expected one of ").append(trans.keys()).toString());
        }
    }

    public ValidatingMarkupHandler()
    {
        qStack = Nil$.MODULE$;
        qCurrent = -1;
        declStack = Nil$.MODULE$;
        declCurrent = null;
    }

    private String rootLabel;
    private List qStack;
    private int qCurrent;
    private List declStack;
    private ElemDecl declCurrent;
    private final boolean isValidating;
}

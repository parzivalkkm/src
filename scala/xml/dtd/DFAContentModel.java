// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModel.scala

package scala.xml.dtd;

import scala.util.automata.*;
import scala.util.regexp.Base;

// Referenced classes of package scala.xml.dtd:
//            ContentModel

public abstract class DFAContentModel extends ContentModel
{

    private DetWordAutom dfa$lzycompute()
    {
        DFAContentModel dfacontentmodel = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            scala.util.automata.NondetWordAutom nfa;
            dfa = (new SubsetConstruction(nfa = ContentModel.Translator..MODULE$.automatonFrom(r(), 1))).determinize();
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return dfa;
        dfacontentmodel;
        JVM INSTR monitorexit ;
        throw ;
    }

    public abstract scala.util.regexp.Base.RegExp r();

    public DetWordAutom dfa()
    {
        return bitmap$0 ? dfa : dfa$lzycompute();
    }

    public DFAContentModel()
    {
    }

    private DetWordAutom dfa;
    private volatile boolean bitmap$0;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PredecessorShorteningMode.java

package soot.jimple.infoflow.solver;


public final class PredecessorShorteningMode extends Enum
{

    public static PredecessorShorteningMode[] values()
    {
        return (PredecessorShorteningMode[])$VALUES.clone();
    }

    public static PredecessorShorteningMode valueOf(String name)
    {
        return (PredecessorShorteningMode)Enum.valueOf(soot/jimple/infoflow/solver/PredecessorShorteningMode, name);
    }

    private PredecessorShorteningMode(String s, int i)
    {
        super(s, i);
    }

    public static final PredecessorShorteningMode NeverShorten;
    public static final PredecessorShorteningMode ShortenIfEqual;
    public static final PredecessorShorteningMode AlwaysShorten;
    private static final PredecessorShorteningMode $VALUES[];

    static 
    {
        NeverShorten = new PredecessorShorteningMode("NeverShorten", 0);
        ShortenIfEqual = new PredecessorShorteningMode("ShortenIfEqual", 1);
        AlwaysShorten = new PredecessorShorteningMode("AlwaysShorten", 2);
        $VALUES = (new PredecessorShorteningMode[] {
            NeverShorten, ShortenIfEqual, AlwaysShorten
        });
    }
}

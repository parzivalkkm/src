// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PopInst.java

package soot.baf;


// Referenced classes of package soot.baf:
//            Inst

public interface PopInst
    extends Inst
{

    public abstract int getWordCount();

    public abstract void setWordCount(int i);
}

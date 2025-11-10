// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchLabelElement.java

package org.jf.dexlib2.builder;


// Referenced classes of package org.jf.dexlib2.builder:
//            Label

public class SwitchLabelElement
{

    public SwitchLabelElement(int key, Label target)
    {
        this.key = key;
        this.target = target;
    }

    public final int key;
    public final Label target;
}

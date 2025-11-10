// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;


// Referenced classes of package org.w3c.dom.css:
//            CSSValue

public interface CSSValueList
    extends CSSValue
{

    public abstract int getLength();

    public abstract CSSValue item(int i);
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JasminAttribute.java

package soot.tagkit;

import java.util.Hashtable;
import java.util.Map;

// Referenced classes of package soot.tagkit:
//            Attribute

public abstract class JasminAttribute
    implements Attribute
{

    public JasminAttribute()
    {
    }

    public abstract byte[] decode(String s, Hashtable hashtable);

    public abstract String getJasminValue(Map map);
}

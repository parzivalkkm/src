// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Utf8_collector.java

package soot.coffi;

import java.util.HashMap;
import soot.G;
import soot.Singletons;

// Referenced classes of package soot.coffi:
//            CONSTANT_Utf8_info

public class CONSTANT_Utf8_collector
{

    public CONSTANT_Utf8_collector(soot.Singletons.Global g)
    {
        hash = null;
    }

    public static CONSTANT_Utf8_collector v()
    {
        return G.v().soot_coffi_CONSTANT_Utf8_collector();
    }

    synchronized CONSTANT_Utf8_info add(CONSTANT_Utf8_info _Utf8_info)
    {
        if(hash == null)
            hash = new HashMap();
        String Utf8_str_key = _Utf8_info.convert();
        if(hash.containsKey(Utf8_str_key))
        {
            return (CONSTANT_Utf8_info)hash.get(Utf8_str_key);
        } else
        {
            hash.put(Utf8_str_key, _Utf8_info);
            _Utf8_info.fixConversion(Utf8_str_key);
            return _Utf8_info;
        }
    }

    HashMap hash;
}

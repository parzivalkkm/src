// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Type.java

package pxb.android.arsc;

import java.util.ArrayList;
import java.util.List;

// Referenced classes of package pxb.android.arsc:
//            ResSpec, Config

public class Type
{

    public Type()
    {
        configs = new ArrayList();
    }

    public void addConfig(Config config)
    {
        if(config.entryCount != specs.length)
        {
            throw new RuntimeException();
        } else
        {
            configs.add(config);
            return;
        }
    }

    public ResSpec getSpec(int resId)
    {
        ResSpec res = specs[resId];
        if(res == null)
        {
            res = new ResSpec(resId);
            specs[resId] = res;
        }
        return res;
    }

    public List configs;
    public int id;
    public String name;
    public ResSpec specs[];
    int wPosition;
}

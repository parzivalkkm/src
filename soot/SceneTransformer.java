// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SceneTransformer.java

package soot;

import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot:
//            Transformer, PhaseOptions

public abstract class SceneTransformer extends Transformer
{

    public SceneTransformer()
    {
    }

    public final void transform(String phaseName, Map options)
    {
        if(!PhaseOptions.getBoolean(options, "enabled"))
        {
            return;
        } else
        {
            internalTransform(phaseName, options);
            return;
        }
    }

    public final void transform(String phaseName)
    {
        HashMap dummyOptions = new HashMap();
        dummyOptions.put("enabled", "true");
        transform(phaseName, ((Map) (dummyOptions)));
    }

    public final void transform()
    {
        transform("");
    }

    protected abstract void internalTransform(String s, Map map);
}

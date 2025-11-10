// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BodyTransformer.java

package soot;

import java.util.Collections;
import java.util.Map;

// Referenced classes of package soot:
//            Transformer, PhaseOptions, Body

public abstract class BodyTransformer extends Transformer
{

    public BodyTransformer()
    {
    }

    public final void transform(Body b, String phaseName, Map options)
    {
        if(PhaseOptions.getBoolean(options, "enabled"))
            internalTransform(b, phaseName, options);
    }

    public final void transform(Body b, String phaseName)
    {
        internalTransform(b, phaseName, enabledOnlyMap);
    }

    public final void transform(Body b)
    {
        transform(b, "");
    }

    protected abstract void internalTransform(Body body, String s, Map map);

    private static final Map enabledOnlyMap = Collections.singletonMap("enabled", "true");

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnTrustedTagInspector.java

package org.yaml.snakeyaml.inspector;

import org.yaml.snakeyaml.nodes.Tag;

// Referenced classes of package org.yaml.snakeyaml.inspector:
//            TagInspector

public final class UnTrustedTagInspector
    implements TagInspector
{

    public UnTrustedTagInspector()
    {
    }

    public boolean isGlobalTagAllowed(Tag tag)
    {
        return false;
    }
}

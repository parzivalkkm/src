// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberAnchorGenerator.java

package org.yaml.snakeyaml.serializer;

import java.text.NumberFormat;
import org.yaml.snakeyaml.nodes.Node;

// Referenced classes of package org.yaml.snakeyaml.serializer:
//            AnchorGenerator

public class NumberAnchorGenerator
    implements AnchorGenerator
{

    public NumberAnchorGenerator(int lastAnchorId)
    {
        this.lastAnchorId = 0;
        this.lastAnchorId = lastAnchorId;
    }

    public String nextAnchor(Node node)
    {
        lastAnchorId++;
        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMinimumIntegerDigits(3);
        format.setMaximumFractionDigits(0);
        format.setGroupingUsed(false);
        String anchorId = format.format(lastAnchorId);
        return (new StringBuilder()).append("id").append(anchorId).toString();
    }

    private int lastAnchorId;
}

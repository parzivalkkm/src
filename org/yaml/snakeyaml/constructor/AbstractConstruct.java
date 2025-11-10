// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractConstruct.java

package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;

// Referenced classes of package org.yaml.snakeyaml.constructor:
//            Construct

public abstract class AbstractConstruct
    implements Construct
{

    public AbstractConstruct()
    {
    }

    public void construct2ndStep(Node node, Object data)
    {
        if(node.isTwoStepsConstruction())
            throw new IllegalStateException((new StringBuilder()).append("Not Implemented in ").append(getClass().getName()).toString());
        else
            throw new YAMLException((new StringBuilder()).append("Unexpected recursive structure for Node: ").append(node).toString());
    }
}

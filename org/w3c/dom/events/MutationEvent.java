// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;

import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.events:
//            Event

public interface MutationEvent
    extends Event
{

    public abstract Node getRelatedNode();

    public abstract String getPrevValue();

    public abstract String getNewValue();

    public abstract String getAttrName();

    public abstract short getAttrChange();

    public abstract void initMutationEvent(String s, boolean flag, boolean flag1, Node node, String s1, String s2, String s3, 
            short word0);

    public static final short MODIFICATION = 1;
    public static final short ADDITION = 2;
    public static final short REMOVAL = 3;
}

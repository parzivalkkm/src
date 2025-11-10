// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrustedPrefixesTagInspector.java

package org.yaml.snakeyaml.inspector;

import java.util.Iterator;
import java.util.List;
import org.yaml.snakeyaml.nodes.Tag;

// Referenced classes of package org.yaml.snakeyaml.inspector:
//            TagInspector

public final class TrustedPrefixesTagInspector
    implements TagInspector
{

    public TrustedPrefixesTagInspector(List trustedList)
    {
        this.trustedList = trustedList;
    }

    public boolean isGlobalTagAllowed(Tag tag)
    {
        for(Iterator iterator = trustedList.iterator(); iterator.hasNext();)
        {
            String trusted = (String)iterator.next();
            if(tag.getClassName().startsWith(trusted))
                return true;
        }

        return false;
    }

    private final List trustedList;
}

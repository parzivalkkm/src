// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotGraphEdge.java

package soot.util.dot;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package soot.util.dot:
//            AbstractDotGraphElement, DotGraphAttribute, Renderable, DotGraphNode, 
//            DotGraphUtility

public class DotGraphEdge extends AbstractDotGraphElement
    implements Renderable
{

    public DotGraphEdge(DotGraphNode src, DotGraphNode dst)
    {
        start = src;
        end = dst;
        isDirected = true;
    }

    public DotGraphEdge(DotGraphNode src, DotGraphNode dst, boolean directed)
    {
        start = src;
        end = dst;
        isDirected = directed;
    }

    public void setStyle(String style)
    {
        setAttribute("style", style);
    }

    public void render(OutputStream out, int indent)
        throws IOException
    {
        StringBuilder line = new StringBuilder();
        line.append(start.getName());
        line.append(isDirected ? "->" : "--");
        line.append(end.getName());
        Collection attrs = getAttributes();
        if(!attrs.isEmpty())
        {
            line.append(" [");
            DotGraphAttribute attr;
            for(Iterator iterator = attrs.iterator(); iterator.hasNext(); line.append(attr.toString()).append(','))
                attr = (DotGraphAttribute)iterator.next();

            line.append(']');
        }
        line.append(';');
        DotGraphUtility.renderLine(out, line.toString(), indent);
    }

    private final DotGraphNode start;
    private final DotGraphNode end;
    private final boolean isDirected;
}

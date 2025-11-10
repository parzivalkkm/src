// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotGraphNode.java

package soot.util.dot;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package soot.util.dot:
//            AbstractDotGraphElement, DotGraphAttribute, Renderable, DotGraphUtility

public class DotGraphNode extends AbstractDotGraphElement
    implements Renderable
{

    public DotGraphNode(String name)
    {
        this.name = (new StringBuilder()).append('"').append(DotGraphUtility.replaceQuotes(name)).append('"').toString();
    }

    public DotGraphNode(String name, boolean dontQuoteName)
    {
        this.name = dontQuoteName ? DotGraphUtility.replaceQuotes(name) : (new StringBuilder()).append('"').append(DotGraphUtility.replaceQuotes(name)).append('"').toString();
    }

    public String getName()
    {
        return name;
    }

    public void setHTMLLabel(String label)
    {
        label = DotGraphUtility.replaceReturns(label);
        setAttribute("label", label);
    }

    public void setShape(String shape)
    {
        setAttribute("shape", shape);
    }

    public void setStyle(String style)
    {
        setAttribute("style", style);
    }

    public void render(OutputStream out, int indent)
        throws IOException
    {
        StringBuilder line = new StringBuilder();
        line.append(getName());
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

    private final String name;
}

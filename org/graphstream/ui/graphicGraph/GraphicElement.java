// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphicElement.java

package org.graphstream.ui.graphicGraph;

import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.StyleSheet;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            GraphicGraph, StyleGroupSet, StyleGroup

public abstract class GraphicElement extends AbstractElement
{
    public static interface SwingElementRenderer
    {
    }


    public GraphicElement(String id, GraphicGraph graph)
    {
        super(id);
        hidden = false;
        mygraph = graph;
    }

    public GraphicGraph myGraph()
    {
        return mygraph;
    }

    protected boolean nullAttributesAreErrors()
    {
        return mygraph.nullAttributesAreErrors();
    }

    public abstract org.graphstream.ui.graphicGraph.stylesheet.Selector.Type getSelectorType();

    public StyleGroup getStyle()
    {
        return style;
    }

    public String getLabel()
    {
        return label;
    }

    public abstract double getX();

    public abstract double getY();

    public abstract double getZ();

    public Object getComponent()
    {
        return component;
    }

    protected abstract void removed();

    public abstract void move(double d, double d1, double d2);

    public void setComponent(Object component)
    {
        this.component = component;
    }

    protected void attributeChanged(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD || event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE)
        {
            if(attribute.charAt(0) == 'u' && attribute.charAt(1) == 'i')
            {
                if(attribute.equals("ui.class"))
                {
                    mygraph.styleGroups.checkElementStyleGroup(this);
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.label"))
                {
                    label = StyleConstants.convertLabel(newValue);
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.style"))
                {
                    if(newValue instanceof String)
                    {
                        try
                        {
                            mygraph.styleSheet.parseStyleFromString(new Selector(getSelectorType(), getId(), null), (String)newValue);
                        }
                        catch(Exception e)
                        {
                            logger.log(Level.WARNING, String.format("Error while parsing style for %S '%s' :", new Object[] {
                                getSelectorType(), getId()
                            }), e);
                        }
                        mygraph.graphChanged = true;
                    } else
                    {
                        logger.warning((new StringBuilder()).append("Unknown value for style [").append(newValue).append("].").toString());
                    }
                } else
                if(attribute.equals("ui.hide"))
                {
                    hidden = true;
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.clicked"))
                {
                    style.pushEventFor(this, "clicked");
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.selected"))
                {
                    style.pushEventFor(this, "selected");
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.color"))
                {
                    style.pushElementAsDynamic(this);
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.size"))
                {
                    style.pushElementAsDynamic(this);
                    mygraph.graphChanged = true;
                } else
                if(attribute.equals("ui.icon"))
                    mygraph.graphChanged = true;
            } else
            if(attribute.equals("label"))
            {
                label = StyleConstants.convertLabel(newValue);
                mygraph.graphChanged = true;
            }
        } else
        if(attribute.charAt(0) == 'u' && attribute.charAt(1) == 'i')
        {
            if(attribute.equals("ui.class"))
            {
                Object o = attributes.remove("ui.class");
                mygraph.styleGroups.checkElementStyleGroup(this);
                attributes.put("ui.class", o);
                mygraph.graphChanged = true;
            } else
            if(attribute.equals("ui.label"))
            {
                label = "";
                mygraph.graphChanged = true;
            } else
            if(attribute.equals("ui.hide"))
            {
                hidden = false;
                mygraph.graphChanged = true;
            } else
            if(attribute.equals("ui.clicked"))
            {
                style.popEventFor(this, "clicked");
                mygraph.graphChanged = true;
            } else
            if(attribute.equals("ui.selected"))
            {
                style.popEventFor(this, "selected");
                mygraph.graphChanged = true;
            } else
            if(attribute.equals("ui.color"))
            {
                style.popElementAsDynamic(this);
                mygraph.graphChanged = true;
            } else
            if(attribute.equals("ui.size"))
            {
                style.popElementAsDynamic(this);
                mygraph.graphChanged = true;
            }
        } else
        if(attribute.equals("label"))
        {
            label = "";
            mygraph.graphChanged = true;
        }
    }

    public transient void addAttribute(String attribute, Object values[])
    {
        Matcher matcher = acceptedAttribute.matcher(attribute);
        if(matcher.matches())
            super.addAttribute(attribute, values);
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/graphicGraph/GraphicElement.getSimpleName());
    protected GraphicGraph mygraph;
    public String label;
    public StyleGroup style;
    public Object component;
    public boolean hidden;
    protected static Pattern acceptedAttribute = Pattern.compile("(ui[.].*)|(layout[.].*)|x|y|z|xy|xyz|label|stylesheet");

}

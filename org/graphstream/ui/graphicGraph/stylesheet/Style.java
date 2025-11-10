// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Style.java

package org.graphstream.ui.graphicGraph.stylesheet;

import java.awt.Color;
import java.util.*;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            StyleConstants, Rule, Colors, Value, 
//            Values, Selector

public class Style extends StyleConstants
{

    public Style()
    {
        this(null);
    }

    public Style(Rule parent)
    {
        this.parent = null;
        values = null;
        alternates = null;
        this.parent = parent;
        values = new HashMap();
    }

    public Rule getParent()
    {
        return parent;
    }

    public transient Object getValue(String property, String events[])
    {
        if(events != null && events.length > 0)
        {
            Object o = null;
            int i = events.length - 1;
            do
            {
                o = getValueForEvent(property, events[i]);
                i--;
            } while(o == null && i >= 0);
            if(o != null)
                return o;
        }
        Object value = values.get(property);
        if(value == null && parent != null)
            return parent.style.getValue(property, events);
        else
            return value;
    }

    protected Object getValueForEvent(String property, String event)
    {
        if(alternates != null)
        {
            Rule rule = (Rule)alternates.get(event);
            if(rule != null)
            {
                Object o = rule.getStyle().values.get(property);
                if(o != null)
                    return o;
            }
        } else
        if(parent != null)
            return parent.style.getValueForEvent(property, event);
        return null;
    }

    public transient boolean hasValue(String field, String events[])
    {
        if(events != null && events.length > 0 && alternates != null)
        {
            String arr$[] = events;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                String event = arr$[i$];
                Rule rule = (Rule)alternates.get(event);
                if(rule != null)
                    return rule.getStyle().hasValue(field, new String[0]);
            }

        }
        return values.get(field) != null;
    }

    public StyleConstants.FillMode getFillMode()
    {
        return (StyleConstants.FillMode)getValue("fill-mode", new String[0]);
    }

    public Colors getFillColors()
    {
        return (Colors)getValue("fill-color", new String[0]);
    }

    public int getFillColorCount()
    {
        Colors colors = (Colors)getValue("fill-color", new String[0]);
        if(colors != null)
            return colors.size();
        else
            return 0;
    }

    public Color getFillColor(int i)
    {
        Colors colors = (Colors)getValue("fill-color", new String[0]);
        if(colors != null)
            return (Color)colors.get(i);
        else
            return null;
    }

    public String getFillImage()
    {
        return (String)getValue("fill-image", new String[0]);
    }

    public StyleConstants.StrokeMode getStrokeMode()
    {
        return (StyleConstants.StrokeMode)getValue("stroke-mode", new String[0]);
    }

    public Colors getStrokeColor()
    {
        return (Colors)getValue("stroke-color", new String[0]);
    }

    public int getStrokeColorCount()
    {
        Colors colors = (Colors)getValue("stroke-color", new String[0]);
        if(colors != null)
            return colors.size();
        else
            return 0;
    }

    public Color getStrokeColor(int i)
    {
        Colors colors = (Colors)getValue("stroke-color", new String[0]);
        if(colors != null)
            return (Color)colors.get(i);
        else
            return null;
    }

    public Value getStrokeWidth()
    {
        return (Value)getValue("stroke-width", new String[0]);
    }

    public StyleConstants.ShadowMode getShadowMode()
    {
        return (StyleConstants.ShadowMode)getValue("shadow-mode", new String[0]);
    }

    public Colors getShadowColors()
    {
        return (Colors)getValue("shadow-color", new String[0]);
    }

    public int getShadowColorCount()
    {
        Colors colors = (Colors)getValue("shadow-color", new String[0]);
        if(colors != null)
            return colors.size();
        else
            return 0;
    }

    public Color getShadowColor(int i)
    {
        Colors colors = (Colors)getValue("shadow-color", new String[0]);
        if(colors != null)
            return (Color)colors.get(i);
        else
            return null;
    }

    public Value getShadowWidth()
    {
        return (Value)getValue("shadow-width", new String[0]);
    }

    public Values getShadowOffset()
    {
        return (Values)getValue("shadow-offset", new String[0]);
    }

    public Values getPadding()
    {
        return (Values)getValue("padding", new String[0]);
    }

    public StyleConstants.TextMode getTextMode()
    {
        return (StyleConstants.TextMode)getValue("text-mode", new String[0]);
    }

    public StyleConstants.TextVisibilityMode getTextVisibilityMode()
    {
        return (StyleConstants.TextVisibilityMode)getValue("text-visibility-mode", new String[0]);
    }

    public Values getTextVisibility()
    {
        return (Values)getValue("text-visibility", new String[0]);
    }

    public Colors getTextColor()
    {
        return (Colors)getValue("text-color", new String[0]);
    }

    public int getTextColorCount()
    {
        Colors colors = (Colors)getValue("text-color", new String[0]);
        if(colors != null)
            return colors.size();
        else
            return 0;
    }

    public Color getTextColor(int i)
    {
        Colors colors = (Colors)getValue("text-color", new String[0]);
        if(colors != null)
            return (Color)colors.get(i);
        else
            return null;
    }

    public StyleConstants.TextStyle getTextStyle()
    {
        return (StyleConstants.TextStyle)getValue("text-style", new String[0]);
    }

    public String getTextFont()
    {
        return (String)getValue("text-font", new String[0]);
    }

    public Value getTextSize()
    {
        return (Value)getValue("text-size", new String[0]);
    }

    public StyleConstants.IconMode getIconMode()
    {
        return (StyleConstants.IconMode)getValue("icon-mode", new String[0]);
    }

    public String getIcon()
    {
        return (String)getValue("icon", new String[0]);
    }

    public StyleConstants.VisibilityMode getVisibilityMode()
    {
        return (StyleConstants.VisibilityMode)getValue("visibility-mode", new String[0]);
    }

    public Values getVisibility()
    {
        return (Values)getValue("visibility", new String[0]);
    }

    public StyleConstants.SizeMode getSizeMode()
    {
        return (StyleConstants.SizeMode)getValue("size-mode", new String[0]);
    }

    public Values getSize()
    {
        return (Values)getValue("size", new String[0]);
    }

    public Values getShapePoints()
    {
        return (Values)getValue("shape-points", new String[0]);
    }

    public StyleConstants.TextAlignment getTextAlignment()
    {
        return (StyleConstants.TextAlignment)getValue("text-alignment", new String[0]);
    }

    public StyleConstants.TextBackgroundMode getTextBackgroundMode()
    {
        return (StyleConstants.TextBackgroundMode)getValue("text-background-mode", new String[0]);
    }

    public Colors getTextBackgroundColor()
    {
        return (Colors)getValue("text-background-color", new String[0]);
    }

    public Color getTextBackgroundColor(int i)
    {
        Colors colors = (Colors)getValue("text-background-color", new String[0]);
        if(colors != null)
            return (Color)colors.get(i);
        else
            return null;
    }

    public Values getTextOffset()
    {
        return (Values)getValue("text-offset", new String[0]);
    }

    public Values getTextPadding()
    {
        return (Values)getValue("text-padding", new String[0]);
    }

    public StyleConstants.Shape getShape()
    {
        return (StyleConstants.Shape)getValue("shape", new String[0]);
    }

    public StyleConstants.JComponents getJComponent()
    {
        return (StyleConstants.JComponents)getValue("jcomponent", new String[0]);
    }

    public StyleConstants.SpriteOrientation getSpriteOrientation()
    {
        return (StyleConstants.SpriteOrientation)getValue("sprite-orientation", new String[0]);
    }

    public StyleConstants.ArrowShape getArrowShape()
    {
        return (StyleConstants.ArrowShape)getValue("arrow-shape", new String[0]);
    }

    public String getArrowImage()
    {
        return (String)getValue("arrow-image", new String[0]);
    }

    public Values getArrowSize()
    {
        return (Values)getValue("arrow-size", new String[0]);
    }

    public Colors getCanvasColor()
    {
        return (Colors)getValue("canvas-color", new String[0]);
    }

    public int getCanvasColorCount()
    {
        Colors colors = (Colors)getValue("canvas-color", new String[0]);
        if(colors != null)
            return colors.size();
        else
            return 0;
    }

    public Color getCanvasColor(int i)
    {
        Colors colors = (Colors)getValue("canvas-color", new String[0]);
        if(colors != null)
            return (Color)colors.get(i);
        else
            return null;
    }

    public Integer getZIndex()
    {
        return (Integer)getValue("z-index", new String[0]);
    }

    public void setDefaults()
    {
        Colors fillColor = new Colors();
        Colors strokeColor = new Colors();
        Colors shadowColor = new Colors();
        Colors textColor = new Colors();
        Colors canvasColor = new Colors();
        Colors textBgColor = new Colors();
        fillColor.add(Color.BLACK);
        strokeColor.add(Color.BLACK);
        shadowColor.add(Color.GRAY);
        textColor.add(Color.BLACK);
        canvasColor.add(Color.WHITE);
        textBgColor.add(Color.WHITE);
        values.put("z-index", new Integer(0));
        values.put("fill-mode", StyleConstants.FillMode.PLAIN);
        values.put("fill-color", fillColor);
        values.put("fill-image", null);
        values.put("stroke-mode", StyleConstants.StrokeMode.NONE);
        values.put("stroke-color", strokeColor);
        values.put("stroke-width", new Value(StyleConstants.Units.PX, 1.0D));
        values.put("shadow-mode", StyleConstants.ShadowMode.NONE);
        values.put("shadow-color", shadowColor);
        values.put("shadow-width", new Value(StyleConstants.Units.PX, 3D));
        values.put("shadow-offset", new Values(StyleConstants.Units.PX, new double[] {
            3D, 3D
        }));
        values.put("padding", new Values(StyleConstants.Units.PX, new double[] {
            0.0D, 0.0D, 0.0D
        }));
        values.put("text-mode", StyleConstants.TextMode.NORMAL);
        values.put("text-visibility-mode", StyleConstants.TextVisibilityMode.NORMAL);
        values.put("text-visibility", null);
        values.put("text-color", textColor);
        values.put("text-style", StyleConstants.TextStyle.NORMAL);
        values.put("text-font", "default");
        values.put("text-size", new Value(StyleConstants.Units.PX, 10D));
        values.put("text-alignment", StyleConstants.TextAlignment.CENTER);
        values.put("text-background-mode", StyleConstants.TextBackgroundMode.NONE);
        values.put("text-background-color", textBgColor);
        values.put("text-offset", new Values(StyleConstants.Units.PX, new double[] {
            0.0D, 0.0D
        }));
        values.put("text-padding", new Values(StyleConstants.Units.PX, new double[] {
            0.0D, 0.0D
        }));
        values.put("icon-mode", StyleConstants.IconMode.NONE);
        values.put("icon", null);
        values.put("visibility-mode", StyleConstants.VisibilityMode.NORMAL);
        values.put("visibility", null);
        values.put("size-mode", StyleConstants.SizeMode.NORMAL);
        values.put("size", new Values(StyleConstants.Units.PX, new double[] {
            10D, 10D, 10D
        }));
        values.put("shape", StyleConstants.Shape.CIRCLE);
        values.put("shape-points", null);
        values.put("jcomponent", null);
        values.put("sprite-orientation", StyleConstants.SpriteOrientation.NONE);
        values.put("arrow-shape", StyleConstants.ArrowShape.ARROW);
        values.put("arrow-size", new Values(StyleConstants.Units.PX, new double[] {
            8D, 4D
        }));
        values.put("arrow-image", null);
        values.put("canvas-color", canvasColor);
    }

    public void augment(Style other)
    {
        if(other != this)
        {
            augmentField("z-index", other);
            augmentField("fill-mode", other);
            augmentField("fill-color", other);
            augmentField("fill-image", other);
            augmentField("stroke-mode", other);
            augmentField("stroke-color", other);
            augmentField("stroke-width", other);
            augmentField("shadow-mode", other);
            augmentField("shadow-color", other);
            augmentField("shadow-width", other);
            augmentField("shadow-offset", other);
            augmentField("padding", other);
            augmentField("text-mode", other);
            augmentField("text-visibility-mode", other);
            augmentField("text-visibility", other);
            augmentField("text-color", other);
            augmentField("text-style", other);
            augmentField("text-font", other);
            augmentField("text-size", other);
            augmentField("text-alignment", other);
            augmentField("text-background-mode", other);
            augmentField("text-background-color", other);
            augmentField("text-offset", other);
            augmentField("text-padding", other);
            augmentField("icon-mode", other);
            augmentField("icon", other);
            augmentField("visibility-mode", other);
            augmentField("visibility", other);
            augmentField("size-mode", other);
            augmentField("size", other);
            augmentField("shape", other);
            augmentField("shape-points", other);
            augmentField("jcomponent", other);
            augmentField("sprite-orientation", other);
            augmentField("arrow-shape", other);
            augmentField("arrow-size", other);
            augmentField("arrow-image", other);
            augmentField("canvas-color", other);
        }
    }

    protected void augmentField(String field, Style other)
    {
        Object value = other.values.get(field);
        if(value != null)
            if(value instanceof Value)
                setValue(field, new Value((Value)value));
            else
            if(value instanceof Values)
                setValue(field, new Values((Values)value));
            else
            if(value instanceof Colors)
                setValue(field, new Colors((Colors)value));
            else
                setValue(field, value);
    }

    public void reparent(Rule parent)
    {
        this.parent = parent;
    }

    public void addAlternateStyle(String event, Rule alternateStyle)
    {
        if(alternates == null)
            alternates = new HashMap();
        alternates.put(event, alternateStyle);
    }

    public void setValue(String field, Object value)
    {
        values.put(field, value);
    }

    public String toString()
    {
        return toString(-1);
    }

    public String toString(int level)
    {
        StringBuilder builder = new StringBuilder();
        String prefix = "";
        String sprefix = "    ";
        if(level > 0)
        {
            for(int i = 0; i < level; i++)
                prefix = (new StringBuilder()).append(prefix).append("    ").toString();

        }
        if(parent != null)
        {
            for(Rule p = parent; p != null; p = p.getStyle().getParent())
                builder.append(String.format(" -> %s", new Object[] {
                    p.selector.toString()
                }));

        }
        if(alternates != null && alternates.size() > 0)
        {
            builder.append(String.format(" /", new Object[0]));
            Rule rule;
            for(Iterator i$ = alternates.values().iterator(); i$.hasNext(); builder.append(rule.selector.toString()))
            {
                rule = (Rule)i$.next();
                builder.append(' ');
            }

        }
        builder.append(String.format("%n", new Object[0]));
        for(Iterator i = values.keySet().iterator(); i.hasNext();)
        {
            String key = (String)i.next();
            Object o = values.get(key);
            if(o instanceof ArrayList)
            {
                ArrayList array = (ArrayList)o;
                if(array.size() > 0)
                {
                    builder.append(String.format("%s%s%s%s: ", new Object[] {
                        prefix, sprefix, sprefix, key
                    }));
                    Object p;
                    for(Iterator i$ = array.iterator(); i$.hasNext(); builder.append(String.format("%s ", new Object[] {
    p.toString()
})))
                        p = i$.next();

                    builder.append(String.format("%n", new Object[0]));
                } else
                {
                    builder.append(String.format("%s%s%s%s: <empty>%n", new Object[] {
                        prefix, sprefix, sprefix, key
                    }));
                }
            } else
            {
                builder.append(String.format("%s%s%s%s: %s%n", new Object[] {
                    prefix, sprefix, sprefix, key, o == null ? "<null>" : o.toString()
                }));
            }
        }

        String res = builder.toString();
        if(res.length() == 0)
            return String.format("%s%s<empty>%n", new Object[] {
                prefix, prefix
            });
        else
            return res;
    }

    protected Rule parent;
    protected HashMap values;
    protected HashMap alternates;
}

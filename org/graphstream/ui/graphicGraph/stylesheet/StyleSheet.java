// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleSheet.java

package org.graphstream.ui.graphicGraph.stylesheet;

import java.awt.Color;
import java.io.*;
import java.net.URI;
import java.net.URL;
import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.stylesheet.parser.StyleSheetParser;
import org.graphstream.util.parser.ParseException;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            Rule, Selector, Values, Colors, 
//            StyleSheetListener, Style, StyleConstants

public class StyleSheet
{
    public class NameSpace
    {

        public Selector.Type getGraphElementType()
        {
            return type;
        }

        public int getIdRulesCount()
        {
            return byId.size();
        }

        public int getClassRulesCount()
        {
            return byClass.size();
        }

        protected ArrayList getRulesFor(Element element)
        {
            Rule rule = (Rule)byId.get(element.getId());
            ArrayList rules = new ArrayList();
            if(rule != null)
                rules.add(rule);
            else
                rules.add(defaultRule);
            getClassRules(element, rules);
            if(rules.isEmpty())
                rules.add(defaultRule);
            return rules;
        }

        protected void getClassRules(Element element, ArrayList rules)
        {
            Object o = element.getAttribute("ui.class");
            if(o != null)
                if(o instanceof Object[])
                {
                    Object arr$[] = (Object[])(Object[])o;
                    int len$ = arr$.length;
                    for(int i$ = 0; i$ < len$; i$++)
                    {
                        Object s = arr$[i$];
                        if(s instanceof CharSequence)
                        {
                            Rule rule = (Rule)byClass.get((CharSequence)s);
                            if(rule != null)
                                rules.add(rule);
                        }
                    }

                } else
                if(o instanceof CharSequence)
                {
                    String classList = ((CharSequence)o).toString().trim();
                    String classes[] = classList.split("\\s*,\\s*");
                    String arr$[] = classes;
                    int len$ = arr$.length;
                    for(int i$ = 0; i$ < len$; i$++)
                    {
                        String c = arr$[i$];
                        Rule rule = (Rule)byClass.get(c);
                        if(rule != null)
                            rules.add(rule);
                    }

                } else
                {
                    throw new RuntimeException((new StringBuilder()).append("Oups ! class attribute is of type ").append(o.getClass().getName()).toString());
                }
        }

        protected void clear()
        {
            defaultRule = null;
            byId.clear();
            byClass.clear();
        }

        protected Rule addRule(Rule newRule)
        {
            Rule oldRule = null;
            if(newRule.selector.getPseudoClass() != null)
                oldRule = addEventRule(newRule);
            else
            if(newRule.selector.getId() != null)
            {
                oldRule = (Rule)byId.get(newRule.selector.getId());
                if(oldRule != null)
                {
                    oldRule.getStyle().augment(newRule.getStyle());
                } else
                {
                    byId.put(newRule.selector.getId(), newRule);
                    newRule.getStyle().reparent(defaultRule);
                }
            } else
            if(newRule.selector.getClazz() != null)
            {
                oldRule = (Rule)byClass.get(newRule.selector.getClazz());
                if(oldRule != null)
                {
                    oldRule.getStyle().augment(newRule.getStyle());
                } else
                {
                    byClass.put(newRule.selector.getClazz(), newRule);
                    newRule.getStyle().reparent(defaultRule);
                }
            } else
            {
                oldRule = defaultRule;
                defaultRule.getStyle().augment(newRule.getStyle());
                newRule = defaultRule;
            }
            return oldRule;
        }

        protected Rule addEventRule(Rule newRule)
        {
            Rule parentRule = null;
            if(newRule.selector.getId() != null)
            {
                parentRule = (Rule)byId.get(newRule.selector.getId());
                if(parentRule == null)
                    parentRule = addRule(new Rule(new Selector(newRule.selector.getType(), newRule.selector.getId(), newRule.selector.getClazz())));
            } else
            if(newRule.selector.getClazz() != null)
            {
                parentRule = (Rule)byClass.get(newRule.selector.getClazz());
                if(parentRule == null)
                    parentRule = addRule(new Rule(new Selector(newRule.selector.getType(), newRule.selector.getId(), newRule.selector.getClazz())));
            } else
            {
                parentRule = defaultRule;
            }
            newRule.getStyle().reparent(parentRule);
            parentRule.getStyle().addAlternateStyle(newRule.selector.getPseudoClass(), newRule);
            return parentRule;
        }

        public String toString()
        {
            return toString(-1);
        }

        public String toString(int level)
        {
            String prefix = "";
            if(level > 0)
            {
                for(int i = 0; i < level; i++)
                    prefix = (new StringBuilder()).append(prefix).append("    ").toString();

            }
            StringBuilder builder = new StringBuilder();
            builder.append(String.format("%s%s default style :%n", new Object[] {
                prefix, type
            }));
            builder.append(defaultRule.toString(level + 1));
            toStringRules(level, builder, byId, String.format("%s%s id styles", new Object[] {
                prefix, type
            }));
            toStringRules(level, builder, byClass, String.format("%s%s class styles", new Object[] {
                prefix, type
            }));
            return builder.toString();
        }

        protected void toStringRules(int level, StringBuilder builder, HashMap rules, String title)
        {
            builder.append(title);
            builder.append(String.format(" :%n", new Object[0]));
            Rule rule;
            for(Iterator i$ = rules.values().iterator(); i$.hasNext(); builder.append(rule.toString(level + 1)))
                rule = (Rule)i$.next();

        }

        public Selector.Type type;
        public Rule defaultRule;
        public HashMap byId;
        public HashMap byClass;
        final StyleSheet this$0;

        public NameSpace(Selector.Type type)
        {
            this$0 = StyleSheet.this;
            super();
            byId = new HashMap();
            byClass = new HashMap();
            this.type = type;
        }
    }


    public StyleSheet()
    {
        graphRules = new NameSpace(Selector.Type.GRAPH);
        nodeRules = new NameSpace(Selector.Type.NODE);
        edgeRules = new NameSpace(Selector.Type.EDGE);
        spriteRules = new NameSpace(Selector.Type.SPRITE);
        listeners = new ArrayList();
        initRules();
    }

    public Rule getDefaultGraphRule()
    {
        return graphRules.defaultRule;
    }

    public Rule getDefaultNodeRule()
    {
        return nodeRules.defaultRule;
    }

    public Rule getDefaultEdgeRule()
    {
        return edgeRules.defaultRule;
    }

    public Rule getDefaultSpriteRule()
    {
        return spriteRules.defaultRule;
    }

    public Style getDefaultGraphStyle()
    {
        return getDefaultGraphRule().getStyle();
    }

    public Style getDefaultNodeStyle()
    {
        return getDefaultNodeRule().getStyle();
    }

    public Style getDefaultEdgeStyle()
    {
        return getDefaultEdgeRule().getStyle();
    }

    public Style getDefaultSpriteStyle()
    {
        return getDefaultSpriteRule().getStyle();
    }

    public NameSpace getGraphStyleNameSpace()
    {
        return graphRules;
    }

    public NameSpace getNodeStyleNameSpace()
    {
        return nodeRules;
    }

    public NameSpace getEdgeStyleNameSpace()
    {
        return edgeRules;
    }

    public NameSpace getSpriteStyleNameSpace()
    {
        return spriteRules;
    }

    public ArrayList getRulesFor(Element element)
    {
        ArrayList rules = null;
        if(element instanceof Graph)
            rules = graphRules.getRulesFor(element);
        else
        if(element instanceof Node)
            rules = nodeRules.getRulesFor(element);
        else
        if(element instanceof Edge)
            rules = edgeRules.getRulesFor(element);
        else
        if(element instanceof GraphicSprite)
        {
            rules = spriteRules.getRulesFor(element);
        } else
        {
            rules = new ArrayList();
            rules.add(defaultRule);
        }
        return rules;
    }

    public String getStyleGroupIdFor(Element element, ArrayList rules)
    {
        StringBuilder builder = new StringBuilder();
        if(element instanceof Graph)
            builder.append("g");
        else
        if(element instanceof Node)
            builder.append("n");
        else
        if(element instanceof Edge)
            builder.append("e");
        else
        if(element instanceof GraphicSprite)
            builder.append("s");
        else
            throw new RuntimeException("What ?");
        if(((Rule)rules.get(0)).selector.getId() != null)
        {
            builder.append('_');
            builder.append(((Rule)rules.get(0)).selector.getId());
        }
        int n = rules.size();
        if(n > 1)
        {
            builder.append('(');
            builder.append(((Rule)rules.get(1)).selector.getClazz());
            for(int i = 2; i < n; i++)
            {
                builder.append(',');
                builder.append(((Rule)rules.get(i)).selector.getClazz());
            }

            builder.append(')');
        }
        return builder.toString();
    }

    protected void initRules()
    {
        defaultRule = new Rule(new Selector(Selector.Type.ANY), null);
        defaultRule.getStyle().setDefaults();
        graphRules.defaultRule = new Rule(new Selector(Selector.Type.GRAPH), defaultRule);
        nodeRules.defaultRule = new Rule(new Selector(Selector.Type.NODE), defaultRule);
        edgeRules.defaultRule = new Rule(new Selector(Selector.Type.EDGE), defaultRule);
        spriteRules.defaultRule = new Rule(new Selector(Selector.Type.SPRITE), defaultRule);
        graphRules.defaultRule.getStyle().setValue("padding", new Values(StyleConstants.Units.PX, new double[] {
            30D
        }));
        edgeRules.defaultRule.getStyle().setValue("shape", StyleConstants.Shape.LINE);
        edgeRules.defaultRule.getStyle().setValue("size", new Values(StyleConstants.Units.PX, new double[] {
            1.0D
        }));
        edgeRules.defaultRule.getStyle().setValue("z-index", new Integer(1));
        nodeRules.defaultRule.getStyle().setValue("z-index", new Integer(2));
        spriteRules.defaultRule.getStyle().setValue("z-index", new Integer(3));
        Colors colors = new Colors();
        colors.add(Color.WHITE);
        graphRules.defaultRule.getStyle().setValue("fill-color", colors);
        graphRules.defaultRule.getStyle().setValue("stroke-mode", StyleConstants.StrokeMode.NONE);
        StyleSheetListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.styleAdded(spriteRules.defaultRule, spriteRules.defaultRule))
        {
            listener = (StyleSheetListener)i$.next();
            listener.styleAdded(defaultRule, defaultRule);
            listener.styleAdded(graphRules.defaultRule, graphRules.defaultRule);
            listener.styleAdded(nodeRules.defaultRule, nodeRules.defaultRule);
            listener.styleAdded(edgeRules.defaultRule, edgeRules.defaultRule);
        }

    }

    public void addListener(StyleSheetListener listener)
    {
        listeners.add(listener);
    }

    public void removeListener(StyleSheetListener listener)
    {
        int index = listeners.indexOf(listener);
        if(index >= 0)
            listeners.remove(index);
    }

    public void clear()
    {
        graphRules.clear();
        nodeRules.clear();
        edgeRules.clear();
        spriteRules.clear();
        initRules();
        StyleSheetListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.styleSheetCleared())
            listener = (StyleSheetListener)i$.next();

    }

    public void parseFromFile(String fileName)
        throws IOException
    {
        parse(new InputStreamReader(new BufferedInputStream(new FileInputStream(fileName))));
    }

    public void parseFromURL(String url)
        throws IOException
    {
        URL u = org/graphstream/ui/graphicGraph/stylesheet/StyleSheet.getClassLoader().getResource(url);
        if(u == null)
        {
            File f = new File(url);
            if(f.exists())
                u = f.toURI().toURL();
            else
                u = new URL(url);
        }
        parse(new InputStreamReader(u.openStream()));
    }

    public void parseFromString(String styleSheet)
        throws IOException
    {
        parse(new StringReader(styleSheet));
    }

    public void parseStyleFromString(Selector select, String styleString)
        throws IOException
    {
        StyleSheetParser parser = new StyleSheetParser(this, new StringReader(styleString));
        Style style = new Style();
        try
        {
            parser.stylesStart(style);
        }
        catch(ParseException e)
        {
            throw new IOException(e.getMessage());
        }
        Rule rule = new Rule(select);
        rule.setStyle(style);
        addRule(rule);
    }

    public void load(String styleSheetValue)
        throws IOException
    {
        if(styleSheetValue.startsWith("url"))
        {
            int beg = styleSheetValue.indexOf('(');
            int end = styleSheetValue.lastIndexOf(')');
            if(beg >= 0 && end > beg)
                styleSheetValue = styleSheetValue.substring(beg + 1, end);
            styleSheetValue = styleSheetValue.trim();
            if(styleSheetValue.startsWith("'"))
            {
                beg = 0;
                end = styleSheetValue.lastIndexOf('\'');
                if(beg >= 0 && end > beg)
                    styleSheetValue = styleSheetValue.substring(beg + 1, end);
            }
            styleSheetValue = styleSheetValue.trim();
            if(styleSheetValue.startsWith("\""))
            {
                beg = 0;
                end = styleSheetValue.lastIndexOf('"');
                if(beg >= 0 && end > beg)
                    styleSheetValue = styleSheetValue.substring(beg + 1, end);
            }
            parseFromURL(styleSheetValue);
        } else
        {
            parseFromString(styleSheetValue);
        }
    }

    protected void parse(Reader reader)
        throws IOException
    {
        StyleSheetParser parser = new StyleSheetParser(this, reader);
        try
        {
            parser.start();
        }
        catch(ParseException e)
        {
            throw new IOException(e.getMessage());
        }
    }

    public void addRule(Rule newRule)
    {
        Rule oldRule = null;
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type = new int[Selector.Type.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[Selector.Type.ANY.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[Selector.Type.GRAPH.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[Selector.Type.NODE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[Selector.Type.EDGE.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[Selector.Type.SPRITE.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[newRule.selector.getType().ordinal()])
        {
        case 1: // '\001'
            throw new RuntimeException("The ANY selector should never be used, it is created automatically.");

        case 2: // '\002'
            oldRule = graphRules.addRule(newRule);
            break;

        case 3: // '\003'
            oldRule = nodeRules.addRule(newRule);
            break;

        case 4: // '\004'
            oldRule = edgeRules.addRule(newRule);
            break;

        case 5: // '\005'
            oldRule = spriteRules.addRule(newRule);
            break;

        default:
            throw new RuntimeException("Ho ho ho ?");
        }
        StyleSheetListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.styleAdded(oldRule, newRule))
            listener = (StyleSheetListener)i$.next();

    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append("StyleSheet : {\n");
        builder.append("  default styles:\n");
        builder.append(defaultRule.toString(1));
        builder.append(graphRules.toString(1));
        builder.append(nodeRules.toString(1));
        builder.append(edgeRules.toString(1));
        builder.append(spriteRules.toString(1));
        return builder.toString();
    }

    public Rule defaultRule;
    public NameSpace graphRules;
    public NameSpace nodeRules;
    public NameSpace edgeRules;
    public NameSpace spriteRules;
    public ArrayList listeners;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXML20Parser.java

package soot.jimple.infoflow.android.axml.parsers;

import java.io.IOException;
import java.util.*;
import pxb.android.axml.*;
import soot.*;
import soot.jimple.infoflow.android.axml.*;
import soot.tagkit.IntegerConstantValueTag;
import soot.tagkit.Tag;
import soot.util.Chain;

// Referenced classes of package soot.jimple.infoflow.android.axml.parsers:
//            AbstractBinaryXMLFileParser, AXmlConstants

public class AXML20Parser extends AbstractBinaryXMLFileParser
{
    private class MyNodeVisitor extends AxmlVisitor
    {

        public void attr(String ns, String name, int resourceId, int type, Object obj)
        {
            String tname;
            if(node == null)
                throw new RuntimeException("NULL nodes cannot have attributes");
            tname = name;
            if(tname != null && !tname.isEmpty())
                break MISSING_BLOCK_LABEL_226;
            tname = (String)idToNameMap.get(Integer.valueOf(resourceId));
            if(tname != null)
                break MISSING_BLOCK_LABEL_232;
            SootClass rClass;
            Iterator iterator;
            SootField sf;
            Iterator iterator1;
            Tag t;
            IntegerConstantValueTag cvt;
            try
            {
                rClass = Scene.v().forceResolve("android.R$attr", 3);
                if(rClass == null)
                    return;
            }
            catch(soot.SootResolver.SootClassNotFoundException ex)
            {
                return;
            }
            iterator = rClass.getFields().iterator();
label0:
            do
            {
                if(!iterator.hasNext())
                    break;
                sf = (SootField)iterator.next();
                iterator1 = sf.getTags().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    t = (Tag)iterator1.next();
                } while(!(t instanceof IntegerConstantValueTag));
                cvt = (IntegerConstantValueTag)t;
                if(cvt.getIntValue() != resourceId)
                    continue;
                tname = sf.getName();
                idToNameMap.put(Integer.valueOf(resourceId), tname);
                ns = "http://schemas.android.com/apk/res/android";
                break;
            } while(true);
            if(tname == null)
                tname = String.valueOf(resourceId);
            break MISSING_BLOCK_LABEL_232;
            tname = name.trim();
            if(type == 1 || type == 17 || type == 16)
            {
                if(obj instanceof Integer)
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, (Integer)obj, ns, false));
                else
                if(obj instanceof ValueWrapper)
                {
                    ValueWrapper wrapper = (ValueWrapper)obj;
                    if(wrapper.raw != null)
                        node.addAttribute(new AXmlAttribute(tname, resourceId, type, wrapper.raw, ns, false));
                    else
                    if(wrapper.type == 1)
                        node.addAttribute(new AXmlAttribute(tname, resourceId, type, Integer.valueOf(wrapper.ref), ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 3)
            {
                if(obj instanceof String)
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, (String)obj, ns, false));
                else
                if(obj instanceof ValueWrapper)
                {
                    ValueWrapper wrapper = (ValueWrapper)obj;
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, wrapper.raw, ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 18)
            {
                if(obj instanceof Boolean)
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, (Boolean)obj, ns, false));
                else
                if(obj instanceof ValueWrapper)
                {
                    ValueWrapper wrapper = (ValueWrapper)obj;
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, Boolean.valueOf(wrapper.raw), ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 4)
            {
                if(obj instanceof Integer)
                {
                    float floatVal = Float.intBitsToFloat(((Integer)obj).intValue());
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, Float.valueOf(floatVal), ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 5)
            {
                if(obj instanceof Integer)
                {
                    AXmlComplexValue complexValue = parseComplexValue(((Integer)obj).intValue());
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, complexValue, ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 28)
            {
                if(obj instanceof Integer)
                {
                    int color = ((Integer)obj).intValue();
                    int bb = color & 0xff;
                    int gg = (color & 0xff00) >> 8;
                    int rr = (color & 0xff0000) >> 16;
                    int aa = (color & 0xff000000) >> 24;
                    AXmlColorValue colorVal = new AXmlColorValue(aa, rr, gg, bb);
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, colorVal, ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 30)
            {
                if(obj instanceof Integer)
                {
                    int color = ((Integer)obj).intValue();
                    int b = color & 0xf0;
                    int g = color & 0xf0;
                    int r = (color & 0xf00) >> 4;
                    int a = (color & 0xf000) >> 8;
                    AXmlColorValue colorVal = new AXmlColorValue(a, r, g, b);
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, colorVal, ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 29)
            {
                if(obj instanceof Integer)
                {
                    int color = ((Integer)obj).intValue();
                    int bb = color & 0xff;
                    int gg = (color & 0xff00) >> 8;
                    int rr = (color & 0xff0000) >> 16;
                    AXmlColorValue colorVal = new AXmlColorValue(rr, gg, bb);
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, colorVal, ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            } else
            if(type == 31)
                if(obj instanceof Integer)
                {
                    int color = ((Integer)obj).intValue();
                    int b = color & 0xf0;
                    int g = color & 0xf0;
                    int r = (color & 0xf00) >> 4;
                    AXmlColorValue colorVal = new AXmlColorValue(r, g, b);
                    node.addAttribute(new AXmlAttribute(tname, resourceId, type, colorVal, ns, false));
                } else
                {
                    throw new RuntimeException("Unsupported value type");
                }
            super.attr(ns, name, resourceId, type, obj);
            return;
        }

        private AXmlComplexValue parseComplexValue(int complexValue)
        {
            int unitVal = complexValue >> 0;
            unitVal &= 0xf;
            soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit complexUnit = parseComplexUnit(unitVal);
            int radixVal = complexValue >> 4;
            radixVal &= 3;
            int mantissa = complexValue >> 8;
            mantissa &= 0xffffff;
            return new AXmlComplexValue(complexUnit, mantissa, radixVal);
        }

        private soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit parseComplexUnit(int unitVal)
        {
            switch(unitVal)
            {
            case 1: // '\001'
                return soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit.DIP;

            case 4: // '\004'
                return soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit.IN;

            case 5: // '\005'
                return soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit.MM;

            case 3: // '\003'
                return soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit.PT;

            case 0: // '\0'
                return soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit.PX;

            case 2: // '\002'
                return soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit.SP;
            }
            throw new RuntimeException(String.format("Unknown complex unit %d", new Object[] {
                Integer.valueOf(unitVal)
            }));
        }

        public NodeVisitor child(String ns, String name)
        {
            AXmlNode childNode = new AXmlNode(name != null ? name.trim() : null, ns != null ? ns.trim() : null, node);
            if(name != null)
                addPointer(name, childNode);
            return new MyNodeVisitor(childNode);
        }

        public void end()
        {
            document.setRootNode(node);
        }

        public void ns(String prefix, String uri, int line)
        {
            document.addNamespace(new AXmlNamespace(prefix, uri, line));
        }

        public void text(int lineNumber, String value)
        {
            node.setText(value);
            super.text(lineNumber, value);
        }

        public final AXmlNode node;
        final AXML20Parser this$0;

        public MyNodeVisitor()
        {
            this$0 = AXML20Parser.this;
            super();
            node = new AXmlNode("dummy", "", null);
        }

        public MyNodeVisitor(AXmlNode node)
        {
            this$0 = AXML20Parser.this;
            super();
            this.node = node;
        }
    }


    public AXML20Parser()
    {
    }

    public void parseFile(byte buffer[])
        throws IOException
    {
        AxmlReader rdr = new AxmlReader(buffer);
        rdr.accept(new MyNodeVisitor());
    }

    private final Map idToNameMap = new HashMap();

}

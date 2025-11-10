// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxmlWriter.java

package pxb.android.axml;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;
import pxb.android.*;

// Referenced classes of package pxb.android.axml:
//            AxmlVisitor, NodeVisitor, ValueWrapper

public class AxmlWriter extends AxmlVisitor
{
    static class Ns
    {

        int ln;
        StringItem prefix;
        StringItem uri;

        public Ns(StringItem prefix, StringItem uri, int ln)
        {
            this.prefix = prefix;
            this.uri = uri;
            this.ln = ln;
        }
    }

    static class NodeImpl extends NodeVisitor
    {

        public void attr(String ns, String name, int resourceId, int type, Object value)
        {
            if(name == null)
                throw new RuntimeException("name can't be null");
            Attr a = new Attr(ns != null ? new StringItem(ns) : null, new StringItem(name), resourceId);
            a.type = type;
            if(value instanceof ValueWrapper)
            {
                ValueWrapper valueWrapper = (ValueWrapper)value;
                if(valueWrapper.raw != null)
                    a.raw = new StringItem(valueWrapper.raw);
                a.value = Integer.valueOf(valueWrapper.ref);
                switch(valueWrapper.type)
                {
                case 3: // '\003'
                    clz = a;
                    break;

                case 1: // '\001'
                    id = a;
                    break;

                case 2: // '\002'
                    style = a;
                    break;
                }
            } else
            if(type == 3)
            {
                StringItem raw = new StringItem((String)value);
                a.raw = raw;
                a.value = raw;
            } else
            {
                a.raw = null;
                a.value = value;
            }
            attrs.add(a);
        }

        public NodeVisitor child(String ns, String name)
        {
            NodeImpl child = new NodeImpl(ns, name);
            children.add(child);
            return child;
        }

        public void end()
        {
        }

        public void line(int ln)
        {
            line = ln;
        }

        public int prepare(AxmlWriter axmlWriter)
        {
            ns = axmlWriter.updateNs(ns);
            name = axmlWriter.update(name);
            int attrIndex = 0;
            Attr attr;
            for(Iterator iterator = attrs.iterator(); iterator.hasNext(); attr.prepare(axmlWriter))
            {
                attr = (Attr)iterator.next();
                attr.index = attrIndex++;
            }

            text = axmlWriter.update(text);
            int size = 60 + attrs.size() * 20;
            for(Iterator iterator1 = children.iterator(); iterator1.hasNext();)
            {
                NodeImpl child = (NodeImpl)iterator1.next();
                size += child.prepare(axmlWriter);
            }

            if(text != null)
                size += 28;
            return size;
        }

        public void text(int ln, String value)
        {
            text = new StringItem(value);
            textLineNumber = ln;
        }

        void write(ByteBuffer out)
            throws IOException
        {
            out.putInt(0x100102);
            out.putInt(36 + attrs.size() * 20);
            out.putInt(line);
            out.putInt(-1);
            out.putInt(ns == null ? -1 : ns.index);
            out.putInt(name.index);
            out.putInt(0x140014);
            out.putShort((short)attrs.size());
            out.putShort((short)(id != null ? id.index + 1 : 0));
            out.putShort((short)(clz != null ? clz.index + 1 : 0));
            out.putShort((short)(style != null ? style.index + 1 : 0));
            for(Iterator iterator = attrs.iterator(); iterator.hasNext();)
            {
                Attr attr = (Attr)iterator.next();
                out.putInt(attr.ns != null ? attr.ns.index : -1);
                out.putInt(attr.name.index);
                out.putInt(attr.raw == null ? -1 : attr.raw.index);
                out.putInt(attr.type << 24 | 8);
                Object v = attr.value;
                if(v instanceof StringItem)
                    out.putInt(((StringItem)attr.value).index);
                else
                if(v instanceof Boolean)
                    out.putInt(Boolean.TRUE.equals(v) ? -1 : 0);
                else
                if(v instanceof Float)
                    out.putInt(Float.floatToIntBits(((Float)v).floatValue()));
                else
                    out.putInt(((Integer)attr.value).intValue());
            }

            if(text != null)
            {
                out.putInt(0x100104);
                out.putInt(28);
                out.putInt(textLineNumber);
                out.putInt(-1);
                out.putInt(text.index);
                out.putInt(8);
                out.putInt(0);
            }
            NodeImpl child;
            for(Iterator iterator1 = children.iterator(); iterator1.hasNext(); child.write(out))
                child = (NodeImpl)iterator1.next();

            out.putInt(0x100103);
            out.putInt(24);
            out.putInt(-1);
            out.putInt(-1);
            out.putInt(ns == null ? -1 : ns.index);
            out.putInt(name.index);
        }

        private Set attrs;
        private List children;
        private int line;
        private StringItem name;
        private StringItem ns;
        private StringItem text;
        private int textLineNumber;
        Attr id;
        Attr style;
        Attr clz;

        public NodeImpl(String ns, String name)
        {
            super(null);
            attrs = new TreeSet(AxmlWriter.ATTR_CMP);
            children = new ArrayList();
            this.ns = ns != null ? new StringItem(ns) : null;
            this.name = name != null ? new StringItem(name) : null;
        }
    }

    static class Attr
    {

        public void prepare(AxmlWriter axmlWriter)
        {
            ns = axmlWriter.updateNs(ns);
            if(name != null)
                if(resourceId != -1)
                    name = axmlWriter.updateWithResourceId(name, resourceId);
                else
                    name = axmlWriter.update(name);
            if(value instanceof StringItem)
                value = axmlWriter.update((StringItem)value);
            if(raw != null)
                raw = axmlWriter.update(raw);
        }

        public int index;
        public StringItem name;
        public StringItem ns;
        public int resourceId;
        public int type;
        public Object value;
        public StringItem raw;

        public Attr(StringItem ns, StringItem name, int resourceId)
        {
            this.ns = ns;
            this.name = name;
            this.resourceId = resourceId;
        }
    }


    public AxmlWriter()
    {
        firsts = new ArrayList(3);
        nses = new HashMap();
        otherString = new ArrayList();
        resourceId2Str = new HashMap();
        resourceIds = new ArrayList();
        resourceString = new ArrayList();
        stringItems = new StringItems();
    }

    public NodeVisitor child(String ns, String name)
    {
        NodeImpl first = new NodeImpl(ns, name);
        firsts.add(first);
        return first;
    }

    public void end()
    {
    }

    public void ns(String prefix, String uri, int ln)
    {
        nses.put(uri, new Ns(prefix != null ? new StringItem(prefix) : null, new StringItem(uri), ln));
    }

    private int prepare()
        throws IOException
    {
        int size = 0;
        for(Iterator iterator = firsts.iterator(); iterator.hasNext();)
        {
            NodeImpl first = (NodeImpl)iterator.next();
            size += first.prepare(this);
        }

        int a = 0;
        for(Iterator iterator1 = nses.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
            Ns ns = (Ns)e.getValue();
            if(ns == null)
            {
                ns = new Ns(null, new StringItem((String)e.getKey()), 0);
                e.setValue(ns);
            }
            if(ns.prefix == null)
                ns.prefix = new StringItem(String.format("axml_auto_%02d", new Object[] {
                    Integer.valueOf(a++)
                }));
            ns.prefix = update(ns.prefix);
            ns.uri = update(ns.uri);
        }

        size += nses.size() * 24 * 2;
        stringItems.addAll(resourceString);
        resourceString = null;
        stringItems.addAll(otherString);
        otherString = null;
        stringItems.prepare();
        int stringSize = stringItems.getSize();
        if(stringSize % 4 != 0)
            stringSize += 4 - stringSize % 4;
        size += 8 + stringSize;
        size += 8 + resourceIds.size() * 4;
        return size;
    }

    public byte[] toByteArray()
        throws IOException
    {
        int size = 8 + prepare();
        ByteBuffer out = ByteBuffer.allocate(size).order(ByteOrder.LITTLE_ENDIAN);
        out.putInt(0x80003);
        out.putInt(size);
        int stringSize = stringItems.getSize();
        int padding = 0;
        if(stringSize % 4 != 0)
            padding = 4 - stringSize % 4;
        out.putInt(0x1c0001);
        out.putInt(stringSize + padding + 8);
        stringItems.write(out);
        out.put(new byte[padding]);
        out.putInt(0x80180);
        out.putInt(8 + resourceIds.size() * 4);
        Integer i;
        for(Iterator iterator = resourceIds.iterator(); iterator.hasNext(); out.putInt(i.intValue()))
            i = (Integer)iterator.next();

        Stack stack = new Stack();
        Ns ns;
        for(Iterator iterator1 = nses.entrySet().iterator(); iterator1.hasNext(); out.putInt(ns.uri.index))
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
            ns = (Ns)e.getValue();
            stack.push(ns);
            out.putInt(0x100100);
            out.putInt(24);
            out.putInt(-1);
            out.putInt(-1);
            out.putInt(ns.prefix.index);
        }

        NodeImpl first;
        for(Iterator iterator2 = firsts.iterator(); iterator2.hasNext(); first.write(out))
            first = (NodeImpl)iterator2.next();

        Ns ns;
        for(; stack.size() > 0; out.putInt(ns.uri.index))
        {
            ns = (Ns)stack.pop();
            out.putInt(0x100101);
            out.putInt(24);
            out.putInt(ns.ln);
            out.putInt(-1);
            out.putInt(ns.prefix.index);
        }

        return out.array();
    }

    StringItem update(StringItem item)
    {
        if(item == null)
            return null;
        int i = otherString.indexOf(item);
        if(i < 0)
        {
            StringItem copy = new StringItem(item.data);
            otherString.add(copy);
            return copy;
        } else
        {
            return (StringItem)otherString.get(i);
        }
    }

    StringItem updateNs(StringItem item)
    {
        if(item == null)
            return null;
        String ns = item.data;
        if(!nses.containsKey(ns))
            nses.put(ns, null);
        return update(item);
    }

    StringItem updateWithResourceId(StringItem name, int resourceId)
    {
        String key = (new StringBuilder()).append(name.data).append(resourceId).toString();
        StringItem item = (StringItem)resourceId2Str.get(key);
        if(item != null)
        {
            return item;
        } else
        {
            StringItem copy = new StringItem(name.data);
            resourceIds.add(Integer.valueOf(resourceId));
            resourceString.add(copy);
            resourceId2Str.put(key, copy);
            return copy;
        }
    }

    static final Comparator ATTR_CMP = new Comparator() {

        public int compare(Attr a, Attr b)
        {
            int x = a.resourceId - b.resourceId;
            if(x == 0)
            {
                x = a.name.data.compareTo(b.name.data);
                if(x == 0)
                {
                    boolean aNsIsnull = a.ns == null;
                    boolean bNsIsnull = b.ns == null;
                    if(aNsIsnull)
                    {
                        if(bNsIsnull)
                            x = 0;
                        else
                            x = -1;
                    } else
                    if(bNsIsnull)
                        x = 1;
                    else
                        x = a.ns.data.compareTo(b.ns.data);
                }
            }
            return x;
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Attr)obj, (Attr)obj1);
        }

    }
;
    private List firsts;
    private Map nses;
    private List otherString;
    private Map resourceId2Str;
    private List resourceIds;
    private List resourceString;
    private StringItems stringItems;

}

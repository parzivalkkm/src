// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeAttribute.java

package soot.tagkit;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Unit;
import soot.baf.Baf;
import soot.options.Options;

// Referenced classes of package soot.tagkit:
//            JasminAttribute, AttributeValueException, Tag, Base64

public class CodeAttribute extends JasminAttribute
{

    public CodeAttribute()
    {
        this("CodeAtribute");
    }

    public CodeAttribute(String name)
    {
        this.name = name;
    }

    public CodeAttribute(String name, List units, List tags)
    {
        this.name = name;
        mUnits = units;
        mTags = tags;
    }

    public String toString()
    {
        return name;
    }

    public String getName()
    {
        return name;
    }

    public void setValue(byte v[])
    {
        value = v;
    }

    public byte[] getValue()
        throws AttributeValueException
    {
        if(value == null)
            throw new AttributeValueException();
        else
            return value;
    }

    public String getJasminValue(Map instToLabel)
    {
        if(mTags.size() != mUnits.size())
            throw new RuntimeException("Sizes must match!");
        StringBuilder buf = new StringBuilder();
        Iterator unitIt = mUnits.iterator();
        Tag tag;
        for(Iterator iterator = mTags.iterator(); iterator.hasNext(); buf.append('%').append(new String(Base64.encode(tag.getValue()))))
        {
            tag = (Tag)iterator.next();
            Unit unit = (Unit)unitIt.next();
            buf.append('%').append((String)instToLabel.get(unit));
        }

        return buf.toString();
    }

    public List getUnitBoxes()
    {
        List unitBoxes = new ArrayList(mUnits.size());
        Unit next;
        for(Iterator iterator = mUnits.iterator(); iterator.hasNext(); unitBoxes.add(Baf.v().newInstBox(next)))
            next = (Unit)iterator.next();

        return unitBoxes;
    }

    public byte[] decode(String attr, Hashtable labelToPc)
    {
        if(Options.v().verbose())
            logger.debug("[] JasminAttribute decode...");
        List attributeHunks = new LinkedList();
        int attributeSize = 0;
        int tablesize = 0;
        boolean isLabel = attr.startsWith("%");
        for(StringTokenizer st = new StringTokenizer(attr, "%"); st.hasMoreTokens();)
        {
            String token = st.nextToken();
            if(isLabel)
            {
                Integer pc = (Integer)labelToPc.get(token);
                if(pc == null)
                    throw new RuntimeException((new StringBuilder()).append("PC is null, the token is ").append(token).toString());
                int pcvalue = pc.intValue();
                if(pcvalue > 65535)
                    throw new RuntimeException((new StringBuilder()).append("PC great than 65535, the token is ").append(token).append(" : ").append(pcvalue).toString());
                attributeHunks.add(new byte[] {
                    (byte)(pcvalue & 0xff), (byte)(pcvalue >> 8 & 0xff)
                });
                attributeSize += 2;
                tablesize++;
            } else
            {
                byte hunk[] = Base64.decode(token.toCharArray());
                attributeSize += hunk.length;
                attributeHunks.add(hunk);
            }
            isLabel = !isLabel;
        }

        byte attributeValue[] = new byte[attributeSize += 2];
        attributeValue[0] = (byte)(tablesize >> 8 & 0xff);
        attributeValue[1] = (byte)(tablesize & 0xff);
        int index = 2;
        for(Iterator iterator = attributeHunks.iterator(); iterator.hasNext();)
        {
            byte hunk[] = (byte[])iterator.next();
            byte abyte0[] = hunk;
            int i = abyte0.length;
            int j = 0;
            while(j < i) 
            {
                byte element = abyte0[j];
                attributeValue[index++] = element;
                j++;
            }
        }

        if(index != attributeSize)
            throw new RuntimeException((new StringBuilder()).append("Index does not euqal to attrubute size : ").append(index).append(" -- ").append(attributeSize).toString());
        if(Options.v().verbose())
            logger.debug("[] Jasmin.decode finished...");
        return attributeValue;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/tagkit/CodeAttribute);
    protected List mUnits;
    protected List mTags;
    private final String name;
    private byte value[];

}

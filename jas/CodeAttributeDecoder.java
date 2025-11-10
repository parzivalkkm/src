// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeAttributeDecoder.java

package jas;

import java.util.*;

// Referenced classes of package jas:
//            Base64

class CodeAttributeDecoder
{

    CodeAttributeDecoder()
    {
    }

    public static byte[] decode(String attr, Hashtable labelToPc)
    {
        List attributeHunks = new LinkedList();
        int attributeSize = 0;
        int tableSize = 0;
        StringTokenizer st = new StringTokenizer(attr, "%", true);
        boolean isLabel = false;
        while(st.hasMoreTokens()) 
        {
            String token = st.nextToken();
            if(token.equals("%"))
                isLabel = !isLabel;
            else
            if(isLabel)
            {
                Integer pc = (Integer)labelToPc.get(token);
                if(pc == null)
                    throw new RuntimeException((new StringBuilder()).append("PC is null, the token is ").append(token).toString());
                int pcvalue = pc.intValue();
                if(pcvalue > 65535)
                    throw new RuntimeException((new StringBuilder()).append("PC great than 65535, the token is ").append(token).append(" : ").append(pcvalue).toString());
                byte pcArray[] = new byte[2];
                pcArray[1] = (byte)(pcvalue & 0xff);
                pcArray[0] = (byte)(pcvalue >> 8 & 0xff);
                attributeHunks.add(pcArray);
                attributeSize += 2;
                tableSize++;
            } else
            {
                byte hunk[] = Base64.decode(token.toCharArray());
                attributeSize += hunk.length;
                attributeHunks.add(hunk);
            }
        }
        byte attributeValue[] = new byte[attributeSize += 2];
        attributeValue[0] = (byte)(tableSize >> 8 & 0xff);
        attributeValue[1] = (byte)(tableSize & 0xff);
        int index = 2;
        for(Iterator it = attributeHunks.iterator(); it.hasNext();)
        {
            byte hunk[] = (byte[])(byte[])it.next();
            int i = 0;
            while(i < hunk.length) 
            {
                attributeValue[index++] = hunk[i];
                i++;
            }
        }

        if(index != attributeSize)
            throw new RuntimeException((new StringBuilder()).append("Index does not euqal to attrubute size :").append(index).append(" -- ").append(attributeSize).toString());
        else
            return attributeValue;
    }
}

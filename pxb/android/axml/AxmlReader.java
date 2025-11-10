// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxmlReader.java

package pxb.android.axml;

import java.io.IOException;
import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package pxb.android.axml:
//            AxmlParser, NodeVisitor, AxmlVisitor

public class AxmlReader
{

    public AxmlReader(byte data[])
    {
        parser = new AxmlParser(data);
    }

    public void accept(AxmlVisitor av)
        throws IOException
    {
        Stack nvs = new Stack();
        NodeVisitor tos = av;
        do
        {
            int type = parser.next();
            switch(type)
            {
            case 2: // '\002'
                nvs.push(tos);
                tos = tos.child(parser.getNamespaceUri(), parser.getName());
                if(tos != null)
                {
                    if(tos != EMPTY_VISITOR)
                    {
                        tos.line(parser.getLineNumber());
                        int i = 0;
                        while(i < parser.getAttrCount()) 
                        {
                            tos.attr(parser.getAttrNs(i), parser.getAttrName(i), parser.getAttrResId(i), parser.getAttrType(i), parser.getAttrValue(i));
                            i++;
                        }
                    }
                } else
                {
                    tos = EMPTY_VISITOR;
                }
                break;

            case 3: // '\003'
                tos.end();
                tos = (NodeVisitor)nvs.pop();
                break;

            case 4: // '\004'
                av.ns(parser.getNamespacePrefix(), parser.getNamespaceUri(), parser.getLineNumber());
                break;

            case 6: // '\006'
                tos.text(parser.getLineNumber(), parser.getText());
                break;

            case 7: // '\007'
                return;

            default:
                logger.warn("Unsupported tag: {}", Integer.valueOf(type));
                break;

            case 1: // '\001'
            case 5: // '\005'
                break;
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(pxb/android/axml/AxmlReader);
    public static final NodeVisitor EMPTY_VISITOR = new NodeVisitor() {

        public NodeVisitor child(String ns, String name)
        {
            return this;
        }

    }
;
    final AxmlParser parser;

}

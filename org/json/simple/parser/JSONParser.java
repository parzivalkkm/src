// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple.parser;

import java.io.*;
import java.util.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

// Referenced classes of package org.json.simple.parser:
//            Yylex, ContainerFactory, ParseException, Yytoken, 
//            ContentHandler

public class JSONParser
{

    public JSONParser()
    {
        lexer = new Yylex((Reader)null);
        token = null;
        status = 0;
    }

    private int peekStatus(LinkedList linkedlist)
    {
        if(linkedlist.size() == 0)
        {
            return -1;
        } else
        {
            Integer integer = (Integer)linkedlist.getFirst();
            return integer.intValue();
        }
    }

    public void reset()
    {
        token = null;
        status = 0;
        handlerStatusStack = null;
    }

    public void reset(Reader reader)
    {
        lexer.yyreset(reader);
        reset();
    }

    public int getPosition()
    {
        return lexer.getPosition();
    }

    public Object parse(String s)
        throws ParseException
    {
        return parse(s, (ContainerFactory)null);
    }

    public Object parse(String s, ContainerFactory containerfactory)
        throws ParseException
    {
        StringReader stringreader = new StringReader(s);
        return parse(((Reader) (stringreader)), containerfactory);
        IOException ioexception;
        ioexception;
        throw new ParseException(-1, 2, ioexception);
    }

    public Object parse(Reader reader)
        throws IOException, ParseException
    {
        return parse(reader, (ContainerFactory)null);
    }

    public Object parse(Reader reader, ContainerFactory containerfactory)
        throws IOException, ParseException
    {
        LinkedList linkedlist;
        LinkedList linkedlist1;
        reset(reader);
        linkedlist = new LinkedList();
        linkedlist1 = new LinkedList();
_L8:
        nextToken();
        status;
        JVM INSTR tableswitch -1 4: default 922
    //                   -1 905
    //                   0 68
    //                   1 213
    //                   2 247
    //                   3 665
    //                   4 402;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7
_L1:
        break; /* Loop/switch isn't completed */
_L3:
        switch(token.type)
        {
        case 0: // '\0'
            status = 1;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(token.value);
            break;

        case 1: // '\001'
            status = 2;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(createObjectContainer(containerfactory));
            break;

        case 3: // '\003'
            status = 3;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(createArrayContainer(containerfactory));
            break;

        case 2: // '\002'
        default:
            status = -1;
            break;
        }
        break; /* Loop/switch isn't completed */
_L4:
        if(token.type == -1)
            return linkedlist1.removeFirst();
        throw new ParseException(getPosition(), 1, token);
_L5:
        switch(token.type)
        {
        case 0: // '\0'
            if(token.value instanceof String)
            {
                String s = (String)token.value;
                linkedlist1.addFirst(s);
                status = 4;
                linkedlist.addFirst(new Integer(status));
            } else
            {
                status = -1;
            }
            break;

        case 2: // '\002'
            if(linkedlist1.size() > 1)
            {
                linkedlist.removeFirst();
                linkedlist1.removeFirst();
                status = peekStatus(linkedlist);
            } else
            {
                status = 1;
            }
            break;

        default:
            status = -1;
            break;

        case 5: // '\005'
            break;
        }
        break; /* Loop/switch isn't completed */
_L7:
        switch(token.type)
        {
        case 0: // '\0'
            linkedlist.removeFirst();
            String s1 = (String)linkedlist1.removeFirst();
            Map map = (Map)linkedlist1.getFirst();
            map.put(s1, token.value);
            status = peekStatus(linkedlist);
            break;

        case 3: // '\003'
            linkedlist.removeFirst();
            String s2 = (String)linkedlist1.removeFirst();
            Map map1 = (Map)linkedlist1.getFirst();
            List list3 = createArrayContainer(containerfactory);
            map1.put(s2, list3);
            status = 3;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(list3);
            break;

        case 1: // '\001'
            linkedlist.removeFirst();
            String s3 = (String)linkedlist1.removeFirst();
            Map map2 = (Map)linkedlist1.getFirst();
            Map map4 = createObjectContainer(containerfactory);
            map2.put(s3, map4);
            status = 2;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(map4);
            break;

        case 2: // '\002'
        case 4: // '\004'
        case 5: // '\005'
        default:
            status = -1;
            break;

        case 6: // '\006'
            break;
        }
        break; /* Loop/switch isn't completed */
_L6:
        switch(token.type)
        {
        case 0: // '\0'
            List list = (List)linkedlist1.getFirst();
            list.add(token.value);
            break;

        case 4: // '\004'
            if(linkedlist1.size() > 1)
            {
                linkedlist.removeFirst();
                linkedlist1.removeFirst();
                status = peekStatus(linkedlist);
            } else
            {
                status = 1;
            }
            break;

        case 1: // '\001'
            List list1 = (List)linkedlist1.getFirst();
            Map map3 = createObjectContainer(containerfactory);
            list1.add(map3);
            status = 2;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(map3);
            break;

        case 3: // '\003'
            List list2 = (List)linkedlist1.getFirst();
            List list4 = createArrayContainer(containerfactory);
            list2.add(list4);
            status = 3;
            linkedlist.addFirst(new Integer(status));
            linkedlist1.addFirst(list4);
            break;

        case 2: // '\002'
        default:
            status = -1;
            break;

        case 5: // '\005'
            break;
        }
        break; /* Loop/switch isn't completed */
_L2:
        throw new ParseException(getPosition(), 1, token);
        if(status == -1)
            throw new ParseException(getPosition(), 1, token);
        if(token.type == -1)
            break MISSING_BLOCK_LABEL_966;
          goto _L8
        IOException ioexception;
        ioexception;
        throw ioexception;
        throw new ParseException(getPosition(), 1, token);
    }

    private void nextToken()
        throws ParseException, IOException
    {
        token = lexer.yylex();
        if(token == null)
            token = new Yytoken(-1, null);
    }

    private Map createObjectContainer(ContainerFactory containerfactory)
    {
        if(containerfactory == null)
            return new JSONObject();
        Map map = containerfactory.createObjectContainer();
        if(map == null)
            return new JSONObject();
        else
            return map;
    }

    private List createArrayContainer(ContainerFactory containerfactory)
    {
        if(containerfactory == null)
            return new JSONArray();
        List list = containerfactory.creatArrayContainer();
        if(list == null)
            return new JSONArray();
        else
            return list;
    }

    public void parse(String s, ContentHandler contenthandler)
        throws ParseException
    {
        parse(s, contenthandler, false);
    }

    public void parse(String s, ContentHandler contenthandler, boolean flag)
        throws ParseException
    {
        StringReader stringreader = new StringReader(s);
        try
        {
            parse(((Reader) (stringreader)), contenthandler, flag);
        }
        catch(IOException ioexception)
        {
            throw new ParseException(-1, 2, ioexception);
        }
    }

    public void parse(Reader reader, ContentHandler contenthandler)
        throws IOException, ParseException
    {
        parse(reader, contenthandler, false);
    }

    public void parse(Reader reader, ContentHandler contenthandler, boolean flag)
        throws IOException, ParseException
    {
        LinkedList linkedlist;
        if(!flag)
        {
            reset(reader);
            handlerStatusStack = new LinkedList();
        } else
        if(handlerStatusStack == null)
        {
            flag = false;
            reset(reader);
            handlerStatusStack = new LinkedList();
        }
        linkedlist = handlerStatusStack;
_L26:
        status;
        JVM INSTR tableswitch -1 6: default 911
    //                   -1 894
    //                   0 104
    //                   1 260
    //                   2 310
    //                   3 712
    //                   4 479
    //                   5 686
    //                   6 893;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L8 _L9
_L1:
        break; /* Loop/switch isn't completed */
_L3:
        contenthandler.startJSON();
        nextToken();
        token.type;
        JVM INSTR tableswitch 0 3: default 252
    //                   0 152
    //                   1 190
    //                   2 252
    //                   3 221;
           goto _L10 _L11 _L12 _L10 _L13
_L11:
        status = 1;
        linkedlist.addFirst(new Integer(status));
        if(!contenthandler.primitive(token.value))
            return;
        break; /* Loop/switch isn't completed */
_L12:
        try
        {
            status = 2;
            linkedlist.addFirst(new Integer(status));
            if(!contenthandler.startObject())
                return;
            break; /* Loop/switch isn't completed */
        }
        catch(IOException ioexception)
        {
            status = -1;
            throw ioexception;
        }
        catch(ParseException parseexception)
        {
            status = -1;
            throw parseexception;
        }
        catch(RuntimeException runtimeexception)
        {
            status = -1;
            throw runtimeexception;
        }
        catch(Error error)
        {
            status = -1;
            throw error;
        }
_L13:
        status = 3;
        linkedlist.addFirst(new Integer(status));
        if(!contenthandler.startArray())
            return;
        break; /* Loop/switch isn't completed */
_L10:
        status = -1;
        break; /* Loop/switch isn't completed */
_L4:
        nextToken();
        if(token.type == -1)
        {
            contenthandler.endJSON();
            status = 6;
            return;
        }
        status = -1;
        throw new ParseException(getPosition(), 1, token);
_L5:
        nextToken();
        switch(token.type)
        {
        case 5: // '\005'
            break; /* Loop/switch isn't completed */

        case 0: // '\0'
            if(token.value instanceof String)
            {
                String s = (String)token.value;
                status = 4;
                linkedlist.addFirst(new Integer(status));
                if(!contenthandler.startObjectEntry(s))
                    return;
                break; /* Loop/switch isn't completed */
            }
            status = -1;
            break; /* Loop/switch isn't completed */

        case 2: // '\002'
            if(linkedlist.size() > 1)
            {
                linkedlist.removeFirst();
                status = peekStatus(linkedlist);
            } else
            {
                status = 1;
            }
            if(!contenthandler.endObject())
                return;
            break; /* Loop/switch isn't completed */
        }
        status = -1;
        break; /* Loop/switch isn't completed */
_L7:
        nextToken();
        token.type;
        JVM INSTR tableswitch 0 6: default 678
    //                   0 535
    //                   1 628
    //                   2 678
    //                   3 578
    //                   4 678
    //                   5 678
    //                   6 532;
           goto _L14 _L15 _L16 _L14 _L17 _L14 _L14 _L18
_L18:
        break; /* Loop/switch isn't completed */
_L15:
        linkedlist.removeFirst();
        status = peekStatus(linkedlist);
        if(!contenthandler.primitive(token.value))
            return;
        if(!contenthandler.endObjectEntry())
            return;
        break; /* Loop/switch isn't completed */
_L17:
        linkedlist.removeFirst();
        linkedlist.addFirst(new Integer(5));
        status = 3;
        linkedlist.addFirst(new Integer(status));
        if(!contenthandler.startArray())
            return;
        break; /* Loop/switch isn't completed */
_L16:
        linkedlist.removeFirst();
        linkedlist.addFirst(new Integer(5));
        status = 2;
        linkedlist.addFirst(new Integer(status));
        if(!contenthandler.startObject())
            return;
        break; /* Loop/switch isn't completed */
_L14:
        status = -1;
        break; /* Loop/switch isn't completed */
_L8:
        linkedlist.removeFirst();
        status = peekStatus(linkedlist);
        if(!contenthandler.endObjectEntry())
            return;
        break; /* Loop/switch isn't completed */
_L6:
        nextToken();
        token.type;
        JVM INSTR tableswitch 0 5: default 885
    //                   0 763
    //                   1 823
    //                   2 885
    //                   3 854
    //                   4 780
    //                   5 760;
           goto _L19 _L20 _L21 _L19 _L22 _L23 _L24
_L24:
        break; /* Loop/switch isn't completed */
_L20:
        if(!contenthandler.primitive(token.value))
            return;
        break; /* Loop/switch isn't completed */
_L23:
        if(linkedlist.size() > 1)
        {
            linkedlist.removeFirst();
            status = peekStatus(linkedlist);
        } else
        {
            status = 1;
        }
        if(!contenthandler.endArray())
            return;
        break; /* Loop/switch isn't completed */
_L21:
        status = 2;
        linkedlist.addFirst(new Integer(status));
        if(!contenthandler.startObject())
            return;
        break; /* Loop/switch isn't completed */
_L22:
        status = 3;
        linkedlist.addFirst(new Integer(status));
        if(!contenthandler.startArray())
            return;
        break; /* Loop/switch isn't completed */
_L19:
        status = -1;
        break; /* Loop/switch isn't completed */
_L9:
        return;
_L2:
        throw new ParseException(getPosition(), 1, token);
        if(status == -1)
            throw new ParseException(getPosition(), 1, token);
        if(token.type == -1)
        {
            status = -1;
            throw new ParseException(getPosition(), 1, token);
        }
        if(true) goto _L26; else goto _L25
_L25:
    }

    public static final int S_INIT = 0;
    public static final int S_IN_FINISHED_VALUE = 1;
    public static final int S_IN_OBJECT = 2;
    public static final int S_IN_ARRAY = 3;
    public static final int S_PASSED_PAIR_KEY = 4;
    public static final int S_IN_PAIR_VALUE = 5;
    public static final int S_END = 6;
    public static final int S_IN_ERROR = -1;
    private LinkedList handlerStatusStack;
    private Yylex lexer;
    private Yytoken token;
    private int status;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HTTPSource.java

package org.graphstream.stream.net;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.LinkedList;
import org.graphstream.stream.SourceBase;

public class HTTPSource extends SourceBase
{
    static final class Action extends Enum
    {

        public static Action[] values()
        {
            return (Action[])$VALUES.clone();
        }

        public static Action valueOf(String name)
        {
            return (Action)Enum.valueOf(org/graphstream/stream/net/HTTPSource$Action, name);
        }

        public static final Action AN;
        public static final Action CN;
        public static final Action DN;
        public static final Action AE;
        public static final Action CE;
        public static final Action DE;
        public static final Action CG;
        public static final Action ST;
        public static final Action CLEAR;
        private static final Action $VALUES[];

        static 
        {
            AN = new Action("AN", 0);
            CN = new Action("CN", 1);
            DN = new Action("DN", 2);
            AE = new Action("AE", 3);
            CE = new Action("CE", 4);
            DE = new Action("DE", 5);
            CG = new Action("CG", 6);
            ST = new Action("ST", 7);
            CLEAR = new Action("CLEAR", 8);
            $VALUES = (new Action[] {
                AN, CN, DN, AE, CE, DE, CG, ST, CLEAR
            });
        }

        private Action(String s, int i)
        {
            super(s, i);
        }
    }

    private class EditHandler
        implements HttpHandler
    {

        public void handle(HttpExchange ex)
            throws IOException
        {
            HashMap get = HTTPSource.GET(ex);
            Action a;
            try
            {
                a = Action.valueOf(get.get("q").toString().toUpperCase());
            }
            catch(Exception e)
            {
                HTTPSource.error(ex, "invalid action");
                return;
            }
            static class _cls1
            {

                static final int $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[];

                static 
                {
                    $SwitchMap$org$graphstream$stream$net$HTTPSource$Action = new int[Action.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.AN.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.CN.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.DN.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.AE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.CE.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.DE.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.CG.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$net$HTTPSource$Action[Action.ST.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.graphstream.stream.net.HTTPSource.Action[a.ordinal()])
            {
            case 1: // '\001'
                sendNodeAdded(EditHandler, get.get("id").toString());
                break;

            case 3: // '\003'
                sendNodeRemoved(EditHandler, get.get("id").toString());
                break;

            case 4: // '\004'
                sendEdgeAdded(EditHandler, get.get("id").toString(), get.get("from").toString(), get.get("to").toString(), get.containsKey("directed"));
                break;

            case 6: // '\006'
                sendEdgeRemoved(EditHandler, get.get("id").toString());
                break;

            case 8: // '\b'
                sendStepBegins(EditHandler, Double.valueOf(get.get("step").toString()).doubleValue());
                break;
            }
            ex.sendResponseHeaders(200, 0L);
            ex.getResponseBody().close();
        }

        final HTTPSource this$0;

        private EditHandler()
        {
            this$0 = HTTPSource.this;
            super();
        }

    }


    public HTTPSource(String graphId, int port)
        throws IOException
    {
        super(String.format("http://%s", new Object[] {
            graphId
        }));
        server = HttpServer.create(new InetSocketAddress(port), 4);
        server.createContext(String.format("/%s/edit", new Object[] {
            graphId
        }), new EditHandler(null));
    }

    public void start()
    {
        server.start();
    }

    public void stop()
    {
        server.stop(0);
    }

    protected static void error(HttpExchange ex, String message)
        throws IOException
    {
        byte data[] = message.getBytes();
        ex.sendResponseHeaders(400, data.length);
        ex.getResponseBody().write(data);
        ex.getResponseBody().close();
    }

    protected static HashMap GET(HttpExchange ex)
    {
        HashMap get = new HashMap();
        String args[] = ex.getRequestURI().getRawQuery().split("[&]");
        String arr$[] = args;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String arg = arr$[i$];
            String kv[] = arg.split("[=]");
            String k = null;
            String v = null;
            try
            {
                if(kv.length > 0)
                    k = URLDecoder.decode(kv[0], System.getProperty("file.encoding"));
                if(kv.length > 1)
                    v = URLDecoder.decode(kv[1], System.getProperty("file.encoding"));
                if(get.containsKey(k))
                {
                    Object o = get.get(k);
                    if(o instanceof LinkedList)
                    {
                        ((LinkedList)o).add(v);
                    } else
                    {
                        LinkedList l = new LinkedList();
                        l.add(o);
                        l.add(v);
                        get.put(k, l);
                    }
                } else
                {
                    get.put(k, v);
                }
            }
            catch(UnsupportedEncodingException e)
            {
                e.printStackTrace();
            }
        }

        return get;
    }

    protected final HttpServer server;





}

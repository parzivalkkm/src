// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   URLGenerator.java

package org.graphstream.algorithm.generator;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class URLGenerator extends BaseGenerator
{
    public static interface URLFilter
    {

        public abstract boolean accept(String s);
    }

    private class Worker
        implements Runnable
    {

        public void run()
        {
            for(int i = start; i < stop; i++)
                try
                {
                    parseUrl((String)urls.get(i));
                }
                catch(IOException e)
                {
                    System.err.printf("Failed to parse \"%s\" : %s\n", new Object[] {
                        urls.get(i), e.getMessage()
                    });
                }

        }

        int start;
        int stop;
        LinkedList urls;
        final URLGenerator this$0;

        public Worker(int start, int stop, LinkedList urls)
        {
            this$0 = URLGenerator.this;
            super();
            this.start = start;
            this.stop = stop;
            this.urls = urls;
        }
    }

    public static final class Mode extends Enum
    {

        public static Mode[] values()
        {
            return (Mode[])$VALUES.clone();
        }

        public static Mode valueOf(String name)
        {
            return (Mode)Enum.valueOf(org/graphstream/algorithm/generator/URLGenerator$Mode, name);
        }

        public static final Mode HOST;
        public static final Mode PATH;
        public static final Mode FULL;
        private static final Mode $VALUES[];

        static 
        {
            HOST = new Mode("HOST", 0);
            PATH = new Mode("PATH", 1);
            FULL = new Mode("FULL", 2);
            $VALUES = (new Mode[] {
                HOST, PATH, FULL
            });
        }

        private Mode(String s, int i)
        {
            super(s, i);
        }
    }


    public transient URLGenerator(String startFrom[])
    {
        threads = 2;
        nodeWeight = "weight";
        edgeWeight = "weight";
        urls = new HashSet();
        stepUrls = new LinkedList();
        newUrls = new HashSet();
        hrefPattern = Pattern.compile(REGEX);
        mode = Mode.HOST;
        filters = new LinkedList();
        directed = false;
        step = 0.0D;
        printProgress = false;
        depthLimit = 0;
        declineMatchingURL("^(javascript:|mailto:|#).*");
        declineMatchingURL(".*[.](avi|tar|gz|zip|mp3|mpg|jpg|jpeg|png|ogg|flv|ico|svg)$");
        setUseInternalGraph(true);
        if(startFrom != null)
        {
            for(int i = 0; i < startFrom.length; i++)
                stepUrls.add(startFrom[i]);

        }
    }

    public void begin()
    {
    }

    public boolean nextEvents()
    {
        sendStepBegins(sourceId, step);
        sendGraphAttributeChanged(sourceId, "urls.parsed", null, Integer.valueOf(urls.size()));
        sendGraphAttributeChanged(sourceId, "urls.remaining", null, Integer.valueOf(stepUrls.size()));
        if(printProgress)
            progress();
        for(Iterator i$ = stepUrls.iterator(); i$.hasNext();)
        {
            String url = (String)i$.next();
            try
            {
                addNodeURL(url);
            }
            catch(URISyntaxException e)
            {
                e.printStackTrace();
            }
        }

        urls.addAll(stepUrls);
        newUrls.clear();
        if(threads > 1)
        {
            nextEventsThreaded();
        } else
        {
            for(Iterator i$ = stepUrls.iterator(); i$.hasNext();)
            {
                String url = (String)i$.next();
                try
                {
                    parseUrl(url);
                }
                catch(IOException e)
                {
                    System.err.printf("Failed to parse \"%s\" : %s\n", new Object[] {
                        url, e.getMessage()
                    });
                }
            }

        }
        stepUrls.clear();
        stepUrls.addAll(newUrls);
        step++;
        return newUrls.size() > 0;
    }

    public void addURL(String url)
    {
        stepUrls.add(url);
    }

    public void setDirected(boolean on)
    {
        setDirectedEdges(on, false);
    }

    public void setNodeWeightAttribute(String attribute)
    {
        nodeWeight = attribute;
    }

    public void setEdgeWeightAttribute(String attribute)
    {
        edgeWeight = attribute;
    }

    public void setMode(Mode mode)
    {
        this.mode = mode;
    }

    public void setThreadCount(int count)
    {
        threads = count;
    }

    public void setDepthLimit(int depthLimit)
    {
        this.depthLimit = depthLimit;
    }

    public void enableProgression(boolean on)
    {
        printProgress = on;
    }

    public void acceptOnlyMatchingURL(final String regex)
    {
        URLFilter f = new URLFilter() {

            public boolean accept(String url)
            {
                return url.matches(regex);
            }

            final String val$regex;
            final URLGenerator this$0;

            
            {
                this$0 = URLGenerator.this;
                regex = s;
                super();
            }
        }
;
        filters.add(f);
    }

    public void declineMatchingURL(final String regex)
    {
        URLFilter f = new URLFilter() {

            public boolean accept(String url)
            {
                return !url.matches(regex);
            }

            final String val$regex;
            final URLGenerator this$0;

            
            {
                this$0 = URLGenerator.this;
                regex = s;
                super();
            }
        }
;
        filters.add(f);
    }

    public transient void addHostFilter(String hosts[])
    {
        if(hosts != null)
        {
            StringBuilder b = new StringBuilder("^(\\w+:)?(//)?([\\w-\\d]+[.])?(");
            b.append(hosts[0]);
            for(int i = 1; i < hosts.length; i++)
                b.append("|").append(hosts[i]);

            b.append(").*");
            acceptOnlyMatchingURL(b.toString());
        }
    }

    protected void nextEventsThreaded()
    {
        int t = Math.min(threads, stepUrls.size());
        int byThreads = stepUrls.size() / t;
        LinkedList workers = new LinkedList();
        LinkedList workersThreads = new LinkedList();
        for(int i = 0; i < t; i++)
        {
            int start = i * byThreads;
            int stop = (i + 1) * byThreads;
            if(i == t - 1)
                stop += stepUrls.size() % t;
            Worker w = new Worker(start, stop, stepUrls);
            Thread u = new Thread(w);
            u.start();
            workers.add(w);
            workersThreads.add(u);
        }

        for(int i = 0; i < t; i++)
            try
            {
                ((Thread)workersThreads.get(i)).join();
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }

    }

    protected boolean isValid(String url)
    {
        for(int i = 0; i < filters.size(); i++)
            if(!((URLFilter)filters.get(i)).accept(url))
                return false;

        return true;
    }

    protected void parseUrl(String url)
        throws IOException
    {
        URLConnection conn;
        InputStream stream;
        BufferedReader reader;
        HashSet localUrls;
        localUrls = new HashSet();
        if(!isValid(url))
            return;
        URI uri;
        try
        {
            uri = new URI(url);
        }
        catch(URISyntaxException e1)
        {
            throw new IOException(e1);
        }
        if(uri.getHost() == null)
        {
            System.err.printf("skip invalid uri : '%s'\n", new Object[] {
                url
            });
            return;
        }
        if(!uri.isAbsolute())
        {
            System.err.printf("skip non-absolute uri : '%s'\n", new Object[] {
                url
            });
            return;
        }
        conn = uri.toURL().openConnection();
        conn.setConnectTimeout(1000);
        conn.setReadTimeout(1000);
        conn.connect();
        if(conn.getContentType() == null || !conn.getContentType().startsWith("text/html"))
            return;
        stream = conn.getInputStream();
        for(reader = new BufferedReader(new InputStreamReader(stream)); reader.ready();)
        {
            String line = reader.readLine();
            if(line != null)
            {
                Matcher m = hrefPattern.matcher(line);
                while(m.find()) 
                {
                    String href = m.group(1);
                    if(href != null && href.length() != 0)
                    {
                        href = href.trim();
                        if(href.charAt(0) == '/')
                            href = String.format("%s://%s%s", new Object[] {
                                uri.getScheme(), uri.getHost(), href
                            });
                        if(href.charAt(0) == '.')
                            href = String.format("%s%s", new Object[] {
                                url, href
                            });
                        if(isValid(href))
                        {
                            try
                            {
                                if(depthLimit == 0 || step < (double)depthLimit)
                                {
                                    synchronizedOperation(href, null);
                                    synchronizedOperation(url, href);
                                } else
                                if(urls.contains(href))
                                    synchronizedOperation(url, href);
                            }
                            catch(URISyntaxException e)
                            {
                                throw new IOException(e);
                            }
                            if(!urls.contains(href) && (depthLimit == 0 || step < (double)depthLimit))
                                localUrls.add(href);
                        }
                    }
                }
            }
        }

        lock.lock();
        newUrls.addAll(localUrls);
        lock.unlock();
        break MISSING_BLOCK_LABEL_475;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        localUrls.clear();
        localUrls = null;
        try
        {
            if(conn.getDoOutput())
                conn.getOutputStream().close();
            reader.close();
            stream.close();
        }
        catch(IOException e) { }
        if(conn instanceof HttpURLConnection)
            ((HttpURLConnection)conn).disconnect();
        return;
    }

    protected String getNodeId(String url)
        throws URISyntaxException
    {
        String nodeId = url;
        URI uri = new URI(url);
        static class _cls3
        {

            static final int $SwitchMap$org$graphstream$algorithm$generator$URLGenerator$Mode[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$generator$URLGenerator$Mode = new int[Mode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$URLGenerator$Mode[Mode.HOST.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$URLGenerator$Mode[Mode.PATH.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$URLGenerator$Mode[Mode.FULL.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls3..SwitchMap.org.graphstream.algorithm.generator.URLGenerator.Mode[mode.ordinal()])
        {
        case 1: // '\001'
            nodeId = String.format("%s://%s", new Object[] {
                uri.getScheme(), uri.getHost()
            });
            break;

        case 2: // '\002'
            nodeId = String.format("%s://%s%s", new Object[] {
                uri.getScheme(), uri.getHost(), uri.getPath()
            });
            break;

        case 3: // '\003'
            nodeId = String.format("%s://%s%s%s", new Object[] {
                uri.getScheme(), uri.getHost(), uri.getPath(), uri.getQuery() != null ? uri.getQuery() : ""
            });
            break;
        }
        return nodeId;
    }

    protected String getNodeLabel(String url)
        throws URISyntaxException
    {
        return url;
    }

    protected String getEdgeId(String nodeId1, String nodeId2)
    {
        if(directed || nodeId1.compareTo(nodeId2) < 0)
            return String.format("%s > %s", new Object[] {
                nodeId1, nodeId2
            });
        else
            return String.format("%s > %s", new Object[] {
                nodeId2, nodeId1
            });
    }

    protected synchronized void synchronizedOperation(String url1, String url2)
        throws URISyntaxException
    {
        if(url2 == null)
            addNodeURL(url1);
        else
            connect(url1, url2);
    }

    protected void addNodeURL(String url)
        throws URISyntaxException
    {
        String nodeId = getNodeId(url);
        if(internalGraph.getNode(nodeId) == null)
        {
            addNode(nodeId);
            sendNodeAttributeAdded(sourceId, nodeId, "label", getNodeLabel(url));
        }
        Node n = internalGraph.getNode(nodeId);
        double w;
        if(n.hasNumber(nodeWeight))
            w = n.getNumber(nodeWeight);
        else
            w = 0.0D;
        n.setAttribute(nodeWeight, new Object[] {
            Double.valueOf(w + 1.0D)
        });
        sendNodeAttributeChanged(sourceId, nodeId, nodeWeight, null, Double.valueOf(w + 1.0D));
    }

    protected void connect(String url1, String url2)
        throws URISyntaxException
    {
        String src = getNodeId(url1);
        String trg = getNodeId(url2);
        if(internalGraph.getNode(src) == null)
            addNode(src);
        if(internalGraph.getNode(trg) == null)
            addNode(trg);
        if(!src.equals(trg))
        {
            String eid = getEdgeId(src, trg);
            if(internalGraph.getEdge(eid) == null)
                addEdge(eid, src, trg);
            Edge e = internalGraph.getEdge(eid);
            double w;
            if(e.hasNumber(edgeWeight))
                w = e.getNumber(edgeWeight);
            else
                w = 0.0D;
            e.setAttribute(edgeWeight, new Object[] {
                Double.valueOf(w + 1.0D)
            });
            sendEdgeAttributeChanged(sourceId, eid, edgeWeight, null, Double.valueOf(w + 1.0D));
        }
    }

    protected void progress()
    {
        System.out.printf("\033[s\033[K%d urls parsed, %d remaining\033[u", new Object[] {
            Integer.valueOf(urls.size()), Integer.valueOf(stepUrls.size())
        });
    }

    private static String REGEX = "href=\"([^\"]*)\"";
    protected HashSet urls;
    protected LinkedList stepUrls;
    protected HashSet newUrls;
    protected Pattern hrefPattern;
    protected Mode mode;
    protected int threads;
    protected String nodeWeight;
    protected String edgeWeight;
    protected LinkedList filters;
    protected double step;
    protected boolean printProgress;
    protected int depthLimit;
    protected final ReentrantLock lock = new ReentrantLock();

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkFactory.java

package org.graphstream.stream.file;

import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package org.graphstream.stream.file:
//            FileSink, FileSinkDGS, FileSinkDynamicGML, FileSinkGML, 
//            FileSinkDOT, FileSinkSVG2, FileSinkTikZ, FileSinkGEXF, 
//            FileSinkImages

public class FileSinkFactory
{

    public FileSinkFactory()
    {
    }

    public static FileSink sinkFor(String filename)
    {
        if(filename.indexOf('.') > 0)
        {
            String ext = filename.substring(filename.lastIndexOf('.') + 1);
            ext = ext.toLowerCase();
            if(ext2sink.containsKey(ext))
            {
                Class fsink = (Class)ext2sink.get(ext);
                try
                {
                    return (FileSink)fsink.newInstance();
                }
                catch(InstantiationException e)
                {
                    e.printStackTrace();
                }
                catch(IllegalAccessException e)
                {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    private static final ConcurrentHashMap ext2sink;

    static 
    {
        ext2sink = new ConcurrentHashMap();
        ext2sink.put("dgs", org/graphstream/stream/file/FileSinkDGS);
        ext2sink.put("dgsz", org/graphstream/stream/file/FileSinkDGS);
        ext2sink.put("dgml", org/graphstream/stream/file/FileSinkDynamicGML);
        ext2sink.put("gml", org/graphstream/stream/file/FileSinkGML);
        ext2sink.put("dot", org/graphstream/stream/file/FileSinkDOT);
        ext2sink.put("svg", org/graphstream/stream/file/FileSinkSVG2);
        ext2sink.put("pgf", org/graphstream/stream/file/FileSinkTikZ);
        ext2sink.put("tikz", org/graphstream/stream/file/FileSinkTikZ);
        ext2sink.put("tex", org/graphstream/stream/file/FileSinkTikZ);
        ext2sink.put("gexf", org/graphstream/stream/file/FileSinkGEXF);
        ext2sink.put("xml", org/graphstream/stream/file/FileSinkGEXF);
        ext2sink.put("png", org/graphstream/stream/file/FileSinkImages);
        ext2sink.put("jpg", org/graphstream/stream/file/FileSinkImages);
    }
}

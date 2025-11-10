// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultNetStreamDecoder.java

package org.graphstream.stream.netstream;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.graphstream.stream.thread.ThreadProxyPipe;

// Referenced classes of package org.graphstream.stream.netstream:
//            NetStreamDecoder, NetStreamConstants

public class DefaultNetStreamDecoder
    implements NetStreamDecoder
{

    public DefaultNetStreamDecoder()
    {
        debug = true;
        streams = new HashMap();
    }

    public synchronized ThreadProxyPipe getStream(String name)
    {
        ThreadProxyPipe s = (ThreadProxyPipe)streams.get(name);
        if(s == null)
        {
            s = new ThreadProxyPipe();
            streams.put(name, s);
        }
        return s;
    }

    public synchronized ThreadProxyPipe getDefaultStream()
    {
        ThreadProxyPipe s = (ThreadProxyPipe)streams.get("default");
        if(s == null)
        {
            s = new ThreadProxyPipe();
            streams.put("default", s);
        }
        return s;
    }

    public synchronized void register(String name, ThreadProxyPipe stream)
        throws Exception
    {
        if(streams.containsKey(name))
            throw new Exception((new StringBuilder()).append("name ").append(name).append(" already registered").toString());
        streams.put(name, stream);
        if(debug)
            debug("registered pipe %s", new Object[] {
                name
            });
    }

    public void decodeMessage(InputStream in)
        throws IOException
    {
        int cmd = 0;
        String stream = readString(in);
        if(debug)
            debug("Stream \"%s\" is addressed in this message.", new Object[] {
                stream
            });
        currentStream = getStream(stream);
        cmd = in.read();
        if(cmd != -1)
        {
            if(cmd == NetStreamConstants.EVENT_ADD_NODE)
                serve_EVENT_ADD_NODE(in);
            else
            if((cmd & 0xff) == (NetStreamConstants.EVENT_DEL_NODE & 0xff))
                serve_DEL_NODE(in);
            else
            if(cmd == NetStreamConstants.EVENT_ADD_EDGE)
                serve_EVENT_ADD_EDGE(in);
            else
            if(NetStreamConstants.EVENT_DEL_EDGE == cmd)
                serve_EVENT_DEL_EDGE(in);
            else
            if(cmd == NetStreamConstants.EVENT_STEP)
                serve_EVENT_STEP(in);
            else
            if(cmd == NetStreamConstants.EVENT_CLEARED)
                serve_EVENT_CLEARED(in);
            else
            if(cmd == NetStreamConstants.EVENT_ADD_GRAPH_ATTR)
                serve_EVENT_ADD_GRAPH_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_CHG_GRAPH_ATTR)
                serve_EVENT_CHG_GRAPH_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_DEL_GRAPH_ATTR)
                serve_EVENT_DEL_GRAPH_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_ADD_NODE_ATTR)
                serve_EVENT_ADD_NODE_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_CHG_NODE_ATTR)
                serve_EVENT_CHG_NODE_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_DEL_NODE_ATTR)
                serve_EVENT_DEL_NODE_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_ADD_EDGE_ATTR)
                serve_EVENT_ADD_EDGE_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_CHG_EDGE_ATTR)
                serve_EVENT_CHG_EDGE_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_DEL_EDGE_ATTR)
                serve_EVENT_DEL_EDGE_ATTR(in);
            else
            if(cmd == NetStreamConstants.EVENT_END)
            {
                debug("NetStreamReceiver : Client properly ended the connection.", new Object[0]);
                return;
            } else
            {
                debug((new StringBuilder()).append("NetStreamReceiver: Don't know this command: ").append(cmd).toString(), new Object[0]);
                return;
            }
            cmd = in.read();
        }
    }

    protected void serve_EVENT_DEL_EDGE_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received DEL_EDGE_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String edgeId = readString(in);
        String attrId = readString(in);
        currentStream.edgeAttributeRemoved(sourceId, timeId, edgeId, attrId);
    }

    protected void serve_EVENT_CHG_EDGE_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received CHG_EDGE_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String edgeId = readString(in);
        String attrId = readString(in);
        int oldValueType = readType(in);
        Object oldValue = readValue(in, oldValueType);
        int newValueType = readType(in);
        Object newValue = readValue(in, newValueType);
        currentStream.edgeAttributeChanged(sourceId, timeId, edgeId, attrId, oldValue, newValue);
    }

    protected void serve_EVENT_ADD_EDGE_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received ADD_EDGE_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String edgeId = readString(in);
        String attrId = readString(in);
        Object value = readValue(in, readType(in));
        currentStream.edgeAttributeAdded(sourceId, timeId, edgeId, attrId, value);
    }

    protected void serve_EVENT_DEL_NODE_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received DEL_NODE_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String nodeId = readString(in);
        String attrId = readString(in);
        currentStream.nodeAttributeRemoved(sourceId, timeId, nodeId, attrId);
    }

    protected void serve_EVENT_CHG_NODE_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_CHG_NODE_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String nodeId = readString(in);
        String attrId = readString(in);
        int oldValueType = readType(in);
        Object oldValue = readValue(in, oldValueType);
        int newValueType = readType(in);
        Object newValue = readValue(in, newValueType);
        currentStream.nodeAttributeChanged(sourceId, timeId, nodeId, attrId, oldValue, newValue);
    }

    protected void serve_EVENT_ADD_NODE_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_ADD_NODE_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String nodeId = readString(in);
        String attrId = readString(in);
        Object value = readValue(in, readType(in));
        currentStream.nodeAttributeAdded(sourceId, timeId, nodeId, attrId, value);
    }

    protected void serve_EVENT_DEL_GRAPH_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_DEL_GRAPH_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String attrId = readString(in);
        currentStream.graphAttributeRemoved(sourceId, timeId, attrId);
    }

    protected void serve_EVENT_CHG_GRAPH_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_CHG_GRAPH_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String attrId = readString(in);
        int oldValueType = readType(in);
        Object oldValue = readValue(in, oldValueType);
        int newValueType = readType(in);
        Object newValue = readValue(in, newValueType);
        currentStream.graphAttributeChanged(sourceId, timeId, attrId, oldValue, newValue);
    }

    protected void serve_EVENT_ADD_GRAPH_ATTR(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_ADD_GRAPH_ATTR command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String attrId = readString(in);
        Object value = readValue(in, readType(in));
        if(debug)
            debug("NetStreamServer | EVENT_ADD_GRAPH_ATTR | %s=%s", new Object[] {
                attrId, value.toString()
            });
        currentStream.graphAttributeAdded(sourceId, timeId, attrId, value);
    }

    protected void serve_EVENT_CLEARED(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_CLEARED command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        currentStream.graphCleared(sourceId, timeId);
    }

    protected void serve_EVENT_STEP(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_STEP command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        double time = readDouble(in).doubleValue();
        currentStream.stepBegins(sourceId, timeId, time);
    }

    protected void serve_EVENT_DEL_EDGE(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_DEL_EDGE command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String edgeId = readString(in);
        currentStream.edgeRemoved(sourceId, timeId, edgeId);
    }

    protected void serve_EVENT_ADD_EDGE(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received ADD_EDGE command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String edgeId = readString(in);
        String from = readString(in);
        String to = readString(in);
        boolean directed = readBoolean(in).booleanValue();
        currentStream.edgeAdded(sourceId, timeId, edgeId, from, to, directed);
    }

    protected void serve_DEL_NODE(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received DEL_NODE command.", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String nodeId = readString(in);
        currentStream.nodeRemoved(sourceId, timeId, nodeId);
    }

    protected void serve_EVENT_ADD_NODE(InputStream in)
    {
        if(debug)
            debug("NetStreamServer: Received EVENT_ADD_NODE command", new Object[0]);
        String sourceId = readString(in);
        long timeId = readUnsignedVarint(in);
        String nodeId = readString(in);
        currentStream.nodeAdded(sourceId, timeId, nodeId);
    }

    protected int readType(InputStream in)
    {
        int data;
        try
        {
            data = 0;
            if((data = in.read()) == -1)
            {
                debug("readType : could not read type", new Object[0]);
                return 0;
            }
        }
        catch(IOException e)
        {
            debug("readType: could not read type", new Object[0]);
            e.printStackTrace();
            return 0;
        }
        if(debug)
            debug((new StringBuilder()).append("NetStreamServer: type ").append(data).toString(), new Object[0]);
        return data;
    }

    protected Object readValue(InputStream in, int valueType)
    {
        if(NetStreamConstants.TYPE_BOOLEAN == valueType)
            return readBoolean(in);
        if(NetStreamConstants.TYPE_BOOLEAN_ARRAY == valueType)
            return readBooleanArray(in);
        if(NetStreamConstants.TYPE_BYTE == valueType)
            return readByte(in);
        if(NetStreamConstants.TYPE_BYTE_ARRAY == valueType)
            return readByteArray(in);
        if(NetStreamConstants.TYPE_SHORT == valueType)
            return readShort(in);
        if(NetStreamConstants.TYPE_SHORT_ARRAY == valueType)
            return readShortArray(in);
        if(NetStreamConstants.TYPE_INT == valueType)
            return readInt(in);
        if(NetStreamConstants.TYPE_INT_ARRAY == valueType)
            return readIntArray(in);
        if(NetStreamConstants.TYPE_LONG == valueType)
            return readLong(in);
        if(NetStreamConstants.TYPE_LONG_ARRAY == valueType)
            return readLongArray(in);
        if(NetStreamConstants.TYPE_FLOAT == valueType)
            return readFloat(in);
        if(NetStreamConstants.TYPE_FLOAT_ARRAY == valueType)
            return readFloatArray(in);
        if(NetStreamConstants.TYPE_DOUBLE == valueType)
            return readDouble(in);
        if(NetStreamConstants.TYPE_DOUBLE_ARRAY == valueType)
            return readDoubleArray(in);
        if(NetStreamConstants.TYPE_STRING == valueType)
            return readString(in);
        if(NetStreamConstants.TYPE_ARRAY == valueType)
            return ((Object) (readArray(in)));
        else
            return null;
    }

    protected Object[] readArray(InputStream in)
    {
        int len = (int)readUnsignedVarint(in);
        Object array[] = new Object[len];
        for(int i = 0; i < len; i++)
            array[i] = readValue(in, readType(in));

        return array;
    }

    protected String readString(InputStream in)
    {
        byte data[];
        String s;
        try
        {
            int len = (int)readUnsignedVarint(in);
            data = new byte[len];
            if(in.read(data, 0, len) != len)
                return null;
        }
        catch(IOException e)
        {
            debug("readString: could not read string", new Object[0]);
            e.printStackTrace();
            return null;
        }
        s = new String(data, Charset.forName("UTF-8"));
        return s;
    }

    protected Boolean readBoolean(InputStream in)
    {
        int data = 0;
        try
        {
            data = in.read();
        }
        catch(IOException e)
        {
            debug("readByte: could not read", new Object[0]);
            e.printStackTrace();
        }
        return Boolean.valueOf(data != 0);
    }

    protected Byte readByte(InputStream in)
    {
        byte data = 0;
        try
        {
            data = (byte)in.read();
        }
        catch(IOException e)
        {
            debug("readByte: could not read", new Object[0]);
            e.printStackTrace();
        }
        return Byte.valueOf(data);
    }

    protected long readUnsignedVarint(InputStream in)
    {
        try
        {
            int size = 0;
            long data[] = new long[9];
            do
            {
                data[size] = in.read();
                size++;
            } while((data[size - 1] & 128L) == 128L);
            long number = 0L;
            for(int i = 0; i < size; i++)
                number ^= (data[i] & 127L) << (int)((long)i * 7L);

            return number;
        }
        catch(IOException e)
        {
            debug("readUnsignedVarintFromInteger: could not read", new Object[0]);
            e.printStackTrace();
            return 0L;
        }
    }

    protected long readVarint(InputStream in)
    {
        long number = readUnsignedVarint(in);
        return (number & 1L) != 0L ? -(number >> 1) : number >> 1;
    }

    protected Short readShort(InputStream in)
    {
        return Short.valueOf((short)(int)readVarint(in));
    }

    protected Integer readInt(InputStream in)
    {
        return Integer.valueOf((int)readVarint(in));
    }

    protected Long readLong(InputStream in)
    {
        return Long.valueOf(readVarint(in));
    }

    protected Float readFloat(InputStream in)
    {
        byte data[] = new byte[4];
        try
        {
            if(in.read(data, 0, 4) != 4)
            {
                debug("readFloat: could not read", new Object[0]);
                return Float.valueOf(0.0F);
            }
        }
        catch(IOException e)
        {
            debug("readFloat: could not read", new Object[0]);
            e.printStackTrace();
        }
        ByteBuffer bb = ByteBuffer.allocate(4);
        bb.put(data);
        bb.flip();
        return Float.valueOf(bb.getFloat());
    }

    protected Double readDouble(InputStream in)
    {
        byte data[] = new byte[8];
        try
        {
            if(in.read(data, 0, 8) != 8)
            {
                debug("readDouble: could not read", new Object[0]);
                return Double.valueOf(0.0D);
            }
        }
        catch(IOException e)
        {
            debug("readDouble: could not read", new Object[0]);
            e.printStackTrace();
        }
        ByteBuffer bb = ByteBuffer.allocate(8);
        bb.put(data);
        bb.flip();
        return Double.valueOf(bb.getDouble());
    }

    protected Integer[] readIntArray(InputStream in)
    {
        int len = (int)readUnsignedVarint(in);
        Integer res[] = new Integer[len];
        for(int i = 0; i < len; i++)
            res[i] = Integer.valueOf((int)readVarint(in));

        return res;
    }

    protected Boolean[] readBooleanArray(InputStream in)
    {
        byte data[] = null;
        int len;
        ByteBuffer bb;
        Boolean res[];
        int i;
        byte b;
        try
        {
            len = (int)readUnsignedVarint(in);
            data = new byte[len];
            if(in.read(data, 0, len) != len)
            {
                debug("readBooleanArray: could not read array", new Object[0]);
                return null;
            }
        }
        catch(IOException e)
        {
            debug("readBooleanArray: could not read array", new Object[0]);
            e.printStackTrace();
            return null;
        }
        bb = ByteBuffer.allocate(len);
        bb.put(data);
        bb.flip();
        res = new Boolean[len];
        for(i = 0; i < len; i++)
        {
            b = bb.get();
            res[i] = Boolean.valueOf(b != 0);
        }

        return res;
    }

    protected Byte[] readByteArray(InputStream in)
    {
        byte data[] = null;
        int len;
        ByteBuffer bb;
        Byte res[];
        int i;
        try
        {
            len = (int)readUnsignedVarint(in);
            data = new byte[len];
            if(in.read(data, 0, len) != len)
            {
                debug("readByteArray: could not read array", new Object[0]);
                return null;
            }
        }
        catch(IOException e)
        {
            debug("readBooleanArray: could not read array", new Object[0]);
            e.printStackTrace();
            return null;
        }
        bb = ByteBuffer.allocate(len);
        bb.put(data);
        bb.flip();
        res = new Byte[len];
        for(i = 0; i < len; i++)
            res[i] = Byte.valueOf(bb.get());

        return res;
    }

    protected Double[] readDoubleArray(InputStream in)
    {
        byte data[] = null;
        int len;
        ByteBuffer bb;
        Double res[];
        int i;
        try
        {
            len = (int)readUnsignedVarint(in);
            data = new byte[len * 8];
            if(in.read(data, 0, len * 8) != len * 8)
            {
                debug("readDoubleArray: could not read array", new Object[0]);
                return null;
            }
        }
        catch(IOException e)
        {
            debug("readDoubleArray: could not read array", new Object[0]);
            e.printStackTrace();
            return null;
        }
        bb = ByteBuffer.allocate(8 * len);
        bb.put(data);
        bb.flip();
        res = new Double[len];
        for(i = 0; i < len; i++)
            res[i] = Double.valueOf(bb.getDouble());

        return res;
    }

    protected Float[] readFloatArray(InputStream in)
    {
        byte data[] = null;
        int len;
        ByteBuffer bb;
        Float res[];
        int i;
        try
        {
            len = (int)readUnsignedVarint(in);
            data = new byte[len * 4];
            if(in.read(data, 0, len * 4) != len * 4)
            {
                debug("readFloatArray: could not read array", new Object[0]);
                return null;
            }
        }
        catch(IOException e)
        {
            debug("readFloatArray: could not read array", new Object[0]);
            e.printStackTrace();
            return null;
        }
        bb = ByteBuffer.allocate(4 * len);
        bb.put(data);
        bb.flip();
        res = new Float[len];
        for(i = 0; i < len; i++)
            res[i] = Float.valueOf(bb.getFloat());

        return res;
    }

    protected Long[] readLongArray(InputStream in)
    {
        int len = (int)readUnsignedVarint(in);
        Long res[] = new Long[len];
        for(int i = 0; i < len; i++)
            res[i] = Long.valueOf(readVarint(in));

        return res;
    }

    protected Short[] readShortArray(InputStream in)
    {
        int len = (int)readUnsignedVarint(in);
        Short res[] = new Short[len];
        for(int i = 0; i < len; i++)
            res[i] = Short.valueOf((short)(int)readVarint(in));

        return res;
    }

    protected transient void debug(String message, Object data[])
    {
        System.err.printf("[//NetStreamDecoder | ", new Object[0]);
        System.err.printf(message, data);
        System.err.printf("]%n", new Object[0]);
    }

    public void setDebugOn(boolean on)
    {
        debug = on;
    }

    protected boolean debug;
    protected ThreadProxyPipe currentStream;
    protected HashMap streams;
}

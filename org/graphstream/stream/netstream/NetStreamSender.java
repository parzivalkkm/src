// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetStreamSender.java

package org.graphstream.stream.netstream;

import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.graphstream.stream.Sink;
import org.graphstream.stream.netstream.packing.NetStreamPacker;

// Referenced classes of package org.graphstream.stream.netstream:
//            NetStreamConstants

public class NetStreamSender
    implements Sink
{
    class DefaultPacker extends NetStreamPacker
    {

        public ByteBuffer packMessage(ByteBuffer buffer, int startIndex, int endIndex)
        {
            return buffer;
        }

        public ByteBuffer packMessageSize(int capacity)
        {
            sizeBuffer.rewind();
            sizeBuffer.putInt(capacity);
            return sizeBuffer;
        }

        ByteBuffer sizeBuffer;
        final NetStreamSender this$0;

        DefaultPacker()
        {
            this$0 = NetStreamSender.this;
            super();
            sizeBuffer = ByteBuffer.allocate(4);
        }
    }


    public NetStreamSender(String host, int port)
        throws UnknownHostException, IOException
    {
        this("default", host, port);
    }

    public NetStreamSender(int port)
        throws UnknownHostException, IOException
    {
        this("default", "localhost", port);
    }

    public NetStreamSender(String stream, String host, int port)
        throws UnknownHostException, IOException
    {
        sourceId = "";
        packer = new DefaultPacker();
        this.stream = stream;
        this.host = host;
        this.port = port;
        setStream(stream);
        connect();
    }

    public void setStream(String stream)
    {
        streamIdArray = stream.getBytes(Charset.forName("UTF-8"));
        streamBuffer = encodeString(stream);
    }

    public NetStreamSender(Socket socket)
        throws IOException
    {
        this("default", socket);
    }

    public NetStreamSender(String stream, Socket socket)
        throws IOException
    {
        sourceId = "";
        packer = new DefaultPacker();
        host = socket.getInetAddress().getHostName();
        port = socket.getPort();
        this.socket = socket;
        out = new BufferedOutputStream(socket.getOutputStream());
        streamIdArray = stream.getBytes(Charset.forName("UTF-8"));
    }

    public void setPacker(NetStreamPacker paker)
    {
        packer = paker;
    }

    public void removePacker()
    {
        packer = new DefaultPacker();
    }

    protected void connect()
        throws UnknownHostException, IOException
    {
        socket = new Socket(host, port);
        out = new BufferedOutputStream(socket.getOutputStream());
    }

    protected int getType(Object value)
    {
        int valueType = NetStreamConstants.TYPE_UNKNOWN;
        if(value == null)
            return NetStreamConstants.TYPE_NULL;
        Class valueClass = value.getClass();
        boolean isArray = valueClass.isArray();
        if(isArray)
            valueClass = ((Object[])(Object[])value)[0].getClass();
        if(valueClass.equals(java/lang/Boolean))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_BOOLEAN_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_BOOLEAN;
        } else
        if(valueClass.equals(java/lang/Byte))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_BYTE_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_BYTE;
        } else
        if(valueClass.equals(java/lang/Short))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_SHORT_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_SHORT;
        } else
        if(valueClass.equals(java/lang/Integer))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_INT_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_INT;
        } else
        if(valueClass.equals(java/lang/Long))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_LONG_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_LONG;
        } else
        if(valueClass.equals(java/lang/Float))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_FLOAT_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_FLOAT;
        } else
        if(valueClass.equals(java/lang/Double))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_DOUBLE_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_DOUBLE;
        } else
        if(valueClass.equals(java/lang/String))
        {
            if(isArray)
                valueType = NetStreamConstants.TYPE_ARRAY;
            else
                valueType = NetStreamConstants.TYPE_STRING;
        } else
        {
            System.err.printf("[warning] can not find type of %s\n", new Object[] {
                valueClass
            });
        }
        return valueType;
    }

    protected ByteBuffer encodeValue(Object in, int valueType)
    {
        if(NetStreamConstants.TYPE_BOOLEAN == valueType)
            return encodeBoolean(in);
        if(NetStreamConstants.TYPE_BOOLEAN_ARRAY == valueType)
            return encodeBooleanArray(in);
        if(NetStreamConstants.TYPE_BYTE == valueType)
            return encodeByte(in);
        if(NetStreamConstants.TYPE_BYTE_ARRAY == valueType)
            return encodeByteArray(in);
        if(NetStreamConstants.TYPE_SHORT == valueType)
            return encodeShort(in);
        if(NetStreamConstants.TYPE_SHORT_ARRAY == valueType)
            return encodeShortArray(in);
        if(NetStreamConstants.TYPE_INT == valueType)
            return encodeInt(in);
        if(NetStreamConstants.TYPE_INT_ARRAY == valueType)
            return encodeIntArray(in);
        if(NetStreamConstants.TYPE_LONG == valueType)
            return encodeLong(in);
        if(NetStreamConstants.TYPE_LONG_ARRAY == valueType)
            return encodeLongArray(in);
        if(NetStreamConstants.TYPE_FLOAT == valueType)
            return encodeFloat(in);
        if(NetStreamConstants.TYPE_FLOAT_ARRAY == valueType)
            return encodeFloatArray(in);
        if(NetStreamConstants.TYPE_DOUBLE == valueType)
            return encodeDouble(in);
        if(NetStreamConstants.TYPE_DOUBLE_ARRAY == valueType)
            return encodeDoubleArray(in);
        if(NetStreamConstants.TYPE_STRING == valueType)
            return encodeString(in);
        if(NetStreamConstants.TYPE_ARRAY == valueType)
            return encodeArray(in);
        if(NetStreamConstants.TYPE_NULL == valueType)
        {
            return NULL_BUFFER;
        } else
        {
            System.err.printf("[warning] unknown value type %d\n", new Object[] {
                Integer.valueOf(valueType)
            });
            return null;
        }
    }

    protected ByteBuffer encodeArray(Object in)
    {
        return null;
    }

    protected ByteBuffer encodeString(Object in)
    {
        String s = (String)in;
        byte data[] = s.getBytes(Charset.forName("UTF-8"));
        ByteBuffer lenBuff = encodeUnsignedVarint(Integer.valueOf(data.length));
        ByteBuffer bb = ByteBuffer.allocate(lenBuff.capacity() + data.length);
        bb.put(lenBuff).put(data);
        bb.rewind();
        return bb;
    }

    protected ByteBuffer encodeDoubleArray(Object in)
    {
        Object data[] = (Object[])(Object[])in;
        int ssize = varintSize(data.length);
        ByteBuffer b = ByteBuffer.allocate(ssize + data.length * 8);
        putVarint(b, data.length, ssize);
        for(int i = 0; i < data.length; i++)
            b.putDouble(((Double)data[i]).doubleValue());

        b.rewind();
        return b;
    }

    protected ByteBuffer encodeDouble(Object in)
    {
        ByteBuffer bb = ByteBuffer.allocate(8).putDouble(((Double)in).doubleValue());
        bb.rewind();
        return bb;
    }

    protected ByteBuffer encodeFloatArray(Object in)
    {
        Object data[] = (Object[])(Object[])in;
        int ssize = varintSize(data.length);
        ByteBuffer b = ByteBuffer.allocate(ssize + data.length * 4);
        putVarint(b, data.length, ssize);
        for(int i = 0; i < data.length; i++)
            b.putFloat(((Float)data[i]).floatValue());

        b.rewind();
        return b;
    }

    protected ByteBuffer encodeFloat(Object in)
    {
        ByteBuffer b = ByteBuffer.allocate(4);
        b.putFloat(((Float)in).floatValue());
        b.rewind();
        return b;
    }

    protected ByteBuffer encodeLongArray(Object in)
    {
        return encodeVarintArray(in);
    }

    protected ByteBuffer encodeLong(Object in)
    {
        return encodeVarint(in);
    }

    protected ByteBuffer encodeIntArray(Object in)
    {
        return encodeVarintArray(in);
    }

    protected ByteBuffer encodeInt(Object in)
    {
        return encodeVarint(in);
    }

    protected ByteBuffer encodeShortArray(Object in)
    {
        return encodeVarintArray(in);
    }

    protected ByteBuffer encodeShort(Object in)
    {
        return encodeVarint(in);
    }

    protected ByteBuffer encodeByteArray(Object in)
    {
        Object data[] = (Object[])(Object[])in;
        int ssize = varintSize(data.length);
        ByteBuffer b = ByteBuffer.allocate(ssize + data.length);
        putVarint(b, data.length, ssize);
        for(int i = 0; i < data.length; i++)
            b.put(((Byte)data[i]).byteValue());

        b.rewind();
        return b;
    }

    protected ByteBuffer encodeByte(Object in)
    {
        ByteBuffer b = ByteBuffer.allocate(1);
        b.put(((Byte)in).byteValue());
        b.rewind();
        return b;
    }

    protected ByteBuffer encodeBooleanArray(Object in)
    {
        Object data[] = (Object[])(Object[])in;
        int ssize = varintSize(data.length);
        ByteBuffer b = ByteBuffer.allocate(ssize + data.length);
        putVarint(b, data.length, ssize);
        for(int i = 0; i < data.length; i++)
            b.put((byte)(((Boolean)data[i]).booleanValue() ? 1 : 0));

        b.rewind();
        return b;
    }

    protected ByteBuffer encodeBoolean(Object in)
    {
        ByteBuffer b = ByteBuffer.allocate(1);
        b.put((byte)(((Boolean)in).booleanValue() ? 1 : 0));
        b.rewind();
        return b;
    }

    private int varintSize(long data)
    {
        if(data < 128L)
            return 1;
        if(data < 16384L)
            return 2;
        if(data < 0x200000L)
            return 3;
        if(data < 0x10000000L)
            return 4;
        if(data < 0x800000000L)
            return 5;
        if(data < 0x40000000000L)
            return 6;
        if(data < 0x2000000000000L)
            return 7;
        return data >= 0x100000000000000L ? 9 : 8;
    }

    protected ByteBuffer encodeVarint(Object in)
    {
        long data = ((Number)in).longValue();
        return encodeUnsignedVarint(Long.valueOf(data < 0L ? Math.abs(data) << 1 ^ 1L : data << 1));
    }

    protected ByteBuffer encodeVarintArray(Object in)
    {
        Object data[] = (Object[])(Object[])in;
        int sizes[] = new int[data.length];
        long zigzags[] = new long[data.length];
        int sumsizes = 0;
        for(int i = 0; i < data.length; i++)
        {
            long datum = ((Number)data[i]).longValue();
            zigzags[i] = datum <= 0L ? Math.abs(datum) << 1 ^ 1L : datum << 1;
            sizes[i] = varintSize(zigzags[i]);
            sumsizes += sizes[i];
        }

        int ssize = varintSize(data.length);
        ByteBuffer b = ByteBuffer.allocate(ssize + sumsizes);
        putVarint(b, data.length, ssize);
        for(int i = 0; i < data.length; i++)
            putVarint(b, zigzags[i], sizes[i]);

        b.rewind();
        return b;
    }

    protected ByteBuffer encodeUnsignedVarint(Object in)
    {
        long data = ((Number)in).longValue();
        int size = varintSize(data);
        ByteBuffer buff = ByteBuffer.allocate(size);
        for(int i = 0; i < size; i++)
        {
            int head = 128;
            if(i == size - 1)
                head = 0;
            long b = data >> 7 * i & 127L ^ (long)head;
            buff.put((byte)(int)(b & 255L));
        }

        buff.rewind();
        return buff;
    }

    private void putVarint(ByteBuffer buffer, long number, int byteSize)
    {
        for(int i = 0; i < byteSize; i++)
        {
            int head = 128;
            if(i == byteSize - 1)
                head = 0;
            long b = number >> 7 * i & 127L ^ (long)head;
            buffer.put((byte)(int)(b & 255L));
        }

    }

    private void doSend(ByteBuffer buff)
    {
        if(socket.isClosed())
        {
            System.err.println("NetStreamSender : can't send. The socket is closed.");
        } else
        {
            buff.rewind();
            ByteBuffer buffer = packer.packMessage(buff);
            ByteBuffer sizeBuffer = packer.packMessageSize(buffer.capacity());
            try
            {
                out.write(sizeBuffer.array(), 0, sizeBuffer.capacity());
                out.write(buffer.array(), 0, buffer.capacity());
                out.flush();
            }
            catch(IOException e)
            {
                try
                {
                    socket.close();
                }
                catch(IOException e1)
                {
                    e1.printStackTrace();
                }
                System.err.printf("socket error : %s\n", new Object[] {
                    e.getMessage()
                });
            }
        }
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer attrBuff = encodeString(attribute);
        int valueType = getType(value);
        ByteBuffer valueBuff = encodeValue(value, valueType);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + attrBuff.capacity() + 1 + valueBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_ADD_GRAPH_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(attrBuff).put((byte)valueType).put(valueBuff);
        doSend(buff);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer attrBuff = encodeString(attribute);
        int oldValueType = getType(oldValue);
        int newValueType = getType(newValue);
        ByteBuffer oldValueBuff = encodeValue(oldValue, oldValueType);
        ByteBuffer newValueBuff = encodeValue(newValue, newValueType);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + attrBuff.capacity() + 1 + oldValueBuff.capacity() + 1 + newValueBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_CHG_GRAPH_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(attrBuff).put((byte)oldValueType).put(oldValueBuff).put((byte)newValueType).put(newValueBuff);
        doSend(buff);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer attrBuff = encodeString(attribute);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + attrBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_DEL_GRAPH_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(attrBuff);
        doSend(buff);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer nodeBuff = encodeString(nodeId);
        ByteBuffer attrBuff = encodeString(attribute);
        int valueType = getType(value);
        ByteBuffer valueBuff = encodeValue(value, valueType);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + nodeBuff.capacity() + attrBuff.capacity() + 1 + valueBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_ADD_NODE_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(nodeBuff).put(attrBuff).put((byte)valueType).put(valueBuff);
        doSend(buff);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer nodeBuff = encodeString(nodeId);
        ByteBuffer attrBuff = encodeString(attribute);
        int oldValueType = getType(oldValue);
        int newValueType = getType(newValue);
        ByteBuffer oldValueBuff = encodeValue(oldValue, oldValueType);
        ByteBuffer newValueBuff = encodeValue(newValue, newValueType);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + nodeBuff.capacity() + attrBuff.capacity() + 1 + oldValueBuff.capacity() + 1 + newValueBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_CHG_NODE_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(nodeBuff).put(attrBuff).put((byte)oldValueType).put(oldValueBuff).put((byte)newValueType).put(newValueBuff);
        doSend(buff);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer nodeBuff = encodeString(nodeId);
        ByteBuffer attrBuff = encodeString(attribute);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + nodeBuff.capacity() + attrBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_DEL_NODE_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(nodeBuff).put(attrBuff);
        doSend(buff);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer edgeBuff = encodeString(edgeId);
        ByteBuffer attrBuff = encodeString(attribute);
        int valueType = getType(value);
        ByteBuffer valueBuff = encodeValue(value, valueType);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + edgeBuff.capacity() + attrBuff.capacity() + 1 + valueBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_ADD_EDGE_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(edgeBuff).put(attrBuff).put((byte)valueType).put(valueBuff);
        doSend(buff);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer edgeBuff = encodeString(edgeId);
        ByteBuffer attrBuff = encodeString(attribute);
        int oldValueType = getType(oldValue);
        int newValueType = getType(newValue);
        ByteBuffer oldValueBuff = encodeValue(oldValue, oldValueType);
        ByteBuffer newValueBuff = encodeValue(newValue, newValueType);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + edgeBuff.capacity() + attrBuff.capacity() + 1 + oldValueBuff.capacity() + 1 + newValueBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_CHG_EDGE_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(edgeBuff).put(attrBuff).put((byte)oldValueType).put(oldValueBuff).put((byte)newValueType).put(newValueBuff);
        doSend(buff);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer edgeBuff = encodeString(edgeId);
        ByteBuffer attrBuff = encodeString(attribute);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + edgeBuff.capacity() + attrBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_DEL_EDGE_ATTR).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(edgeBuff).put(attrBuff);
        doSend(buff);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer nodeBuff = encodeString(nodeId);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + nodeBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_ADD_NODE).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(nodeBuff);
        doSend(buff);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer nodeBuff = encodeString(nodeId);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + nodeBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_DEL_NODE).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(nodeBuff);
        doSend(buff);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer edgeBuff = encodeString(edgeId);
        ByteBuffer fromNodeBuff = encodeString(fromNodeId);
        ByteBuffer toNodeBuff = encodeString(toNodeId);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + edgeBuff.capacity() + fromNodeBuff.capacity() + toNodeBuff.capacity() + 1);
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_ADD_EDGE).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(edgeBuff).put(fromNodeBuff).put(toNodeBuff).put((byte)(directed ? 1 : 0));
        doSend(buff);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer edgeBuff = encodeString(edgeId);
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + edgeBuff.capacity());
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_DEL_EDGE).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).put(edgeBuff);
        doSend(buff);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId));
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_CLEARED).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId)));
        doSend(buff);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        if(!sourceId.equals(this.sourceId))
        {
            this.sourceId = sourceId;
            sourceIdBuff = encodeString(sourceId);
        }
        ByteBuffer buff = ByteBuffer.allocate(streamBuffer.capacity() + 1 + sourceIdBuff.capacity() + varintSize(timeId) + 8);
        streamBuffer.rewind();
        sourceIdBuff.rewind();
        buff.put(streamBuffer).put((byte)NetStreamConstants.EVENT_STEP).put(sourceIdBuff).put(encodeUnsignedVarint(Long.valueOf(timeId))).putDouble(step);
        doSend(buff);
    }

    public void close()
        throws IOException
    {
        socket.close();
    }

    private static ByteBuffer NULL_BUFFER = ByteBuffer.allocate(0);
    protected String stream;
    protected ByteBuffer streamBuffer;
    byte streamIdArray[];
    protected String host;
    protected int port;
    protected Socket socket;
    protected BufferedOutputStream out;
    protected String sourceId;
    protected ByteBuffer sourceIdBuff;
    protected NetStreamPacker packer;

}

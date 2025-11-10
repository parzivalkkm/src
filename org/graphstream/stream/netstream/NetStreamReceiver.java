// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetStreamReceiver.java

package org.graphstream.stream.netstream;

import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.util.*;
import org.graphstream.stream.netstream.packing.NetStreamUnpacker;
import org.graphstream.stream.thread.ThreadProxyPipe;
import org.miv.mbox.net.PositionableByteArrayInputStream;

// Referenced classes of package org.graphstream.stream.netstream:
//            DefaultNetStreamDecoder, NetStreamDecoder

public class NetStreamReceiver extends Thread
    implements NetStreamDecoder
{
    protected class IncomingBuffer
    {

        public void readDataChunk(SelectionKey key)
            throws IOException
        {
label0:
            {
                int limit;
label1:
                {
                    limit = 0;
                    int nbytes = 0;
                    SocketChannel socket = (SocketChannel)key.channel();
                    int sizeOfInt = unpacker.sizeOfInt();
                    nbytes = bufferize(pos, socket);
                    limit = pos + nbytes;
                    if(nbytes <= 0)
                        return;
                    if(debug)
                    {
                        debug((new StringBuilder()).append("<chunk (%d bytes) from ").append(socket.socket().getInetAddress()).append(":").append(socket.socket().getPort()).append(">").toString(), new Object[] {
                            Integer.valueOf(nbytes)
                        });
                        int at = buf.position();
                        for(int i = 0; i < nbytes; i++)
                            System.err.printf("%d ", new Object[] {
                                Byte.valueOf(buf.get(at + i))
                            });

                        System.err.println();
                        buf.position(at);
                    }
                    if(end < 0)
                        if(limit - beg >= sizeOfInt)
                        {
                            buf.position(0);
                            int size = unpacker.unpackMessageSize(buf);
                            end = size + sizeOfInt;
                            beg = sizeOfInt;
                            if(debug)
                                debug("start to bufferize a %d byte long messsage", new Object[] {
                                    Integer.valueOf(size)
                                });
                        } else
                        {
                            pos = limit;
                        }
                    if(end <= 0)
                        break label0;
                    do
                    {
                        if(end >= limit)
                            break label1;
                        ByteBuffer unpackedBuffer = unpacker.unpackMessage(buf, beg, end);
                        if(unpackedBuffer == buf)
                            in = new PositionableByteArrayInputStream(buf.array(), beg, end - beg);
                        else
                            in = new PositionableByteArrayInputStream(unpackedBuffer.array(), 0, unpackedBuffer.capacity());
                        decoder.decodeMessage(in);
                        buf.position(end);
                        if(end + sizeOfInt > limit)
                            break;
                        beg = end + sizeOfInt;
                        end = end + unpacker.unpackMessageSize(buf) + sizeOfInt;
                    } while(true);
                    if(!$assertionsDisabled && beg < sizeOfInt)
                        throw new AssertionError();
                    beg = end;
                    int p = sizeOfInt - ((end + sizeOfInt) - limit);
                    compactBuffer();
                    pos = p;
                    beg = 0;
                    end = -1;
                }
                if(end == limit)
                {
                    ByteBuffer unpackedBuffer = unpacker.unpackMessage(buf, beg, end);
                    if(unpackedBuffer == buf)
                        in = new PositionableByteArrayInputStream(buf.array(), beg, end - beg);
                    else
                        in = new PositionableByteArrayInputStream(unpackedBuffer.array(), 0, unpackedBuffer.capacity());
                    decoder.decodeMessage(in);
                    buf.clear();
                    pos = 0;
                    beg = 0;
                    end = -1;
                } else
                if(end > limit)
                {
                    pos = limit;
                    if(end > buf.capacity())
                        compactBuffer();
                }
            }
        }

        protected int bufferize(int at, SocketChannel socket)
            throws IOException
        {
            int nbytes = 0;
            try
            {
                buf.position(at);
                nbytes = socket.read(buf);
                if(nbytes < 0)
                {
                    active = false;
                    if(in != null)
                        in.close();
                    socket.close();
                    if(debug)
                        debug("socket from %s:%d closed", new Object[] {
                            socket.socket().getInetAddress(), Integer.valueOf(socket.socket().getPort())
                        });
                    return nbytes;
                }
            }
            catch(IOException e)
            {
                if(debug)
                    debug("socket from %s:%d I/O error: %s", new Object[] {
                        socket.socket().getInetAddress(), Integer.valueOf(socket.socket().getPort()), e.getMessage()
                    });
                active = false;
                if(in != null)
                    in.close();
                socket.close();
                throw e;
            }
            if(nbytes == 0)
            {
                throw new RuntimeException((new StringBuilder()).append("should not happen: buffer to small, 0 bytes read: compact does not function? messages is larger than ").append(buf.capacity()).append("?").toString());
            } else
            {
                buf.position(at);
                return nbytes;
            }
        }

        protected int compactBuffer()
        {
            if(beg > unpacker.sizeOfInt())
            {
                int off = beg;
                buf.position(beg);
                buf.limit(buf.capacity());
                buf.compact();
                pos -= beg;
                end -= beg;
                beg = 0;
                return off;
            } else
            {
                return 0;
            }
        }

        protected void enlargeBuffer()
        {
            ByteBuffer tmp = ByteBuffer.allocate(buf.capacity() * 2);
            buf.position(0);
            buf.limit(buf.capacity());
            tmp.put(buf);
            tmp.position(pos);
            buf = tmp;
            if(bin != null)
                bin.changeBuffer(buf.array());
        }

        protected static final int BUFFER_INITIAL_SIZE = 8192;
        protected ByteBuffer buf;
        protected int end;
        protected int beg;
        protected int pos;
        PositionableByteArrayInputStream in;
        PositionableByteArrayInputStream bin;
        protected boolean active;
        static final boolean $assertionsDisabled = !org/graphstream/stream/netstream/NetStreamReceiver.desiredAssertionStatus();
        final NetStreamReceiver this$0;


        public IncomingBuffer()
        {
            this$0 = NetStreamReceiver.this;
            super();
            buf = ByteBuffer.allocate(8192);
            end = -1;
            beg = 0;
            pos = 0;
            active = true;
        }
    }

    class DefaultUnpacker extends NetStreamUnpacker
    {

        public ByteBuffer unpackMessage(ByteBuffer buffer, int startIndex, int endIndex)
        {
            return buffer;
        }

        public int unpackMessageSize(ByteBuffer buffer)
        {
            return buffer.getInt();
        }

        public int sizeOfInt()
        {
            return 4;
        }

        final NetStreamReceiver this$0;

        DefaultUnpacker()
        {
            this$0 = NetStreamReceiver.this;
            super();
        }
    }


    public NetStreamReceiver(String hostname, int port)
        throws IOException, UnknownHostException
    {
        this(hostname, port, false);
    }

    public NetStreamReceiver(int port)
        throws IOException, UnknownHostException
    {
        this("localhost", port, false);
    }

    public NetStreamReceiver(String hostname, int port, boolean debug)
        throws IOException, UnknownHostException
    {
        loop = true;
        this.debug = true;
        lastError = null;
        incoming = new HashMap();
        this.hostname = hostname;
        this.port = port;
        unpacker = new DefaultUnpacker();
        decoder = new DefaultNetStreamDecoder();
        setDebugOn(debug);
        init();
        start();
    }

    public synchronized boolean isRunning()
    {
        return loop;
    }

    protected void init()
        throws IOException, UnknownHostException
    {
        selector = Selector.open();
        server = ServerSocketChannel.open();
        server.configureBlocking(false);
        InetAddress ia = InetAddress.getByName(hostname);
        InetSocketAddress isa = new InetSocketAddress(ia, port);
        server.socket().bind(isa);
        if(debug)
            debug("bound to socket %s:%d", new Object[] {
                server.socket().getInetAddress(), Integer.valueOf(server.socket().getLocalPort())
            });
        key = server.register(selector, 16);
    }

    public void setDebugOn(boolean on)
    {
        debug = on;
        decoder.setDebugOn(on);
    }

    public synchronized void quit()
    {
        loop = false;
        key.selector().wakeup();
        if(debug)
            debug("stopped", new Object[0]);
    }

    public synchronized boolean hasActiveConnections()
    {
        return !incoming.isEmpty();
    }

    public void setUnpacker(NetStreamUnpacker unpaker)
    {
        unpacker = unpaker;
    }

    public void removeUnpacker()
    {
        unpacker = new DefaultUnpacker();
    }

    public void run()
    {
        boolean l;
        synchronized(this)
        {
            l = loop;
        }
        while(l) 
        {
            poll();
            synchronized(this)
            {
                l = loop;
            }
        }
        try
        {
            server.close();
        }
        catch(IOException e)
        {
            error((new StringBuilder()).append("cannot close the server socket: ").append(e.getMessage()).toString(), new Object[] {
                e
            });
        }
        if(debug)
            debug((new StringBuilder()).append("receiver //").append(hostname).append(":").append(port).append(" finished").toString(), new Object[0]);
    }

    public void poll()
    {
        try
        {
            if(key.selector().select() <= 0)
                break MISSING_BLOCK_LABEL_251;
            Set readyKeys = selector.selectedKeys();
            SelectionKey akey;
label0:
            do
            {
                for(Iterator i = readyKeys.iterator(); i.hasNext();)
                {
                    akey = (SelectionKey)i.next();
                    i.remove();
                    if(akey.isAcceptable())
                    {
                        ServerSocketChannel ssocket = (ServerSocketChannel)akey.channel();
                        SocketChannel socket = ssocket.accept();
                        if(debug)
                            debug("accepting socket %s:%d", new Object[] {
                                socket.socket().getInetAddress(), Integer.valueOf(socket.socket().getPort())
                            });
                        socket.configureBlocking(false);
                        socket.finishConnect();
                        socket.register(selector, 1);
                    } else
                    {
                        if(!akey.isReadable())
                            continue label0;
                        readDataChunk(akey);
                    }
                }

                break MISSING_BLOCK_LABEL_251;
            } while(!akey.isWritable());
            throw new RuntimeException("should not happen");
        }
        catch(IOException e)
        {
            error(e, "I/O error in receiver //%s:%d thread: aborting: %s", new Object[] {
                hostname, Integer.valueOf(port), e.getMessage()
            });
            loop = false;
        }
        catch(Throwable e)
        {
            error(e, "Unknown error: %s", new Object[] {
                e.getMessage()
            });
            loop = false;
        }
    }

    protected void readDataChunk(SelectionKey key)
        throws IOException
    {
        IncomingBuffer buf = (IncomingBuffer)incoming.get(key);
        if(buf == null)
        {
            buf = new IncomingBuffer();
            incoming.put(key, buf);
            SocketChannel socket = (SocketChannel)key.channel();
            if(debug)
                debug("creating buffer for new connection from %s:%d", new Object[] {
                    socket.socket().getInetAddress(), Integer.valueOf(socket.socket().getPort())
                });
        }
        try
        {
            buf.readDataChunk(key);
        }
        catch(IOException e)
        {
            incoming.remove(key);
            e.printStackTrace();
            error(e, "receiver //%s:%d cannot read object socket channel (I/O error): %s", new Object[] {
                hostname, Integer.valueOf(port), e.getMessage()
            });
            loop = false;
        }
        if(!buf.active)
        {
            incoming.remove(key);
            if(debug)
                debug("removing buffer %s from incoming for geting inactive. %d left", new Object[] {
                    key.toString(), Integer.valueOf(incoming.size())
                });
        }
    }

    protected transient void error(String message, Object data[])
    {
        error(null, message, data);
    }

    protected transient void error(Throwable e, String message, Object data[])
    {
        System.err.print("[");
        System.err.printf(message, data);
        System.err.printf("]%n", new Object[0]);
        if(e != null)
            e.printStackTrace();
    }

    protected transient void debug(String message, Object data[])
    {
        System.err.printf("[//%s:%d | ", new Object[] {
            hostname, Integer.valueOf(port)
        });
        System.err.printf(message, data);
        System.err.printf("]%n", new Object[0]);
    }

    public ThreadProxyPipe getStream(String name)
    {
        return decoder.getStream(name);
    }

    public ThreadProxyPipe getDefaultStream()
    {
        return decoder.getDefaultStream();
    }

    public void register(String name, ThreadProxyPipe stream)
        throws Exception
    {
        decoder.register(name, stream);
    }

    public void decodeMessage(InputStream in)
        throws IOException
    {
        decoder.decodeMessage(in);
    }

    private String hostname;
    private int port;
    protected ServerSocketChannel server;
    protected Selector selector;
    protected SelectionKey key;
    protected boolean loop;
    protected boolean debug;
    protected String lastError;
    protected ThreadProxyPipe currentStream;
    protected NetStreamDecoder decoder;
    protected HashMap incoming;
    private NetStreamUnpacker unpacker;
    protected static final String LIGHT_YELLOW = "\033[33;1m";
    protected static final String RESET = "\033[0m";

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Receiver.java

package org.miv.mbox.net;

import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.util.*;
import org.miv.mbox.*;

// Referenced classes of package org.miv.mbox.net:
//            MBoxLocator, IdAlreadyInUseException, PositionableByteArrayInputStream, Packet

public class Receiver extends Thread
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
                    nbytes = bufferize(pos, socket);
                    limit = pos + nbytes;
                    if(nbytes <= 0)
                        return;
                    if(end < 0)
                        if(limit - beg >= 4)
                        {
                            buf.position(0);
                            end = buf.getInt() + 4;
                            beg = 4;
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
                        decodeMessage(limit);
                        buf.position(end);
                        if(end + 4 > limit)
                            break;
                        beg = end + 4;
                        end = end + buf.getInt() + 4;
                    } while(true);
                    if(!$assertionsDisabled && beg < 4)
                        throw new AssertionError();
                    beg = end;
                    int p = 4 - ((end + 4) - limit);
                    compactBuffer();
                    pos = p;
                    beg = 0;
                    end = -1;
                }
                if(end == limit)
                {
                    decodeMessage(limit);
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

        protected void decodeMessage(int limit)
            throws IOException
        {
            Object o = null;
            if(in == null)
            {
                bin = new PositionableByteArrayInputStream(buf.array(), beg, end);
                in = new ObjectInputStream(bin);
            } else
            {
                bin.setPos(beg, end);
            }
            try
            {
                o = in.readObject();
            }
            catch(Throwable e)
            {
                throw new IOException((new StringBuilder()).append("error in object deserialization: ").append(e.getMessage()).toString());
            }
            if(o instanceof Packet)
            {
                Packet pckt = (Packet)o;
                MBox mbox = getMBox(pckt.getTo());
                if(mbox != null)
                    try
                    {
                        mbox.post(pckt.from, pckt.data);
                        Thread.yield();
                    }
                    catch(CannotPostException e)
                    {
                        error("message from %s to %s ignored since it cannot be posted, error: %s", new Object[] {
                            pckt.getFrom(), pckt.getTo(), e.getMessage()
                        });
                    }
                else
                    error("message from %s to %s ignored since it has no registered MBox destination in this receiver (alive=%b)", new Object[] {
                        pckt.getFrom(), pckt.getTo(), pckt.getTo(), Boolean.valueOf(Thread.currentThread().isAlive())
                    });
            } else
            {
                throw new IOException("received an object that is a not a Message instance");
            }
        }

        protected int compactBuffer()
        {
            if(beg > 4)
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
        ObjectInputStream in;
        PositionableByteArrayInputStream bin;
        protected boolean active;
        static final boolean $assertionsDisabled = !org/miv/mbox/net/Receiver.desiredAssertionStatus();
        final Receiver this$0;


        public IncomingBuffer()
        {
            this$0 = Receiver.this;
            super();
            buf = ByteBuffer.allocate(8192);
            end = -1;
            beg = 0;
            pos = 0;
            active = false;
        }
    }


    public Receiver(MBoxLocator locator)
        throws IOException, UnknownHostException
    {
        this(locator.getHostname(), locator.getPort());
    }

    public Receiver(MBoxLocator locator, boolean debug)
        throws IOException, UnknownHostException
    {
        this(locator.getHostname(), locator.getPort(), debug);
    }

    public Receiver(String hostname, int port)
        throws IOException, UnknownHostException
    {
        this(hostname, port, false);
    }

    public Receiver(String hostname, int port, boolean debug)
        throws IOException, UnknownHostException
    {
        loop = true;
        this.debug = true;
        lastError = null;
        boxes = new HashMap();
        incoming = new HashMap();
        locator = new MBoxLocator(hostname, port);
        setDebugOn(debug);
        init();
        start();
    }

    public synchronized boolean isRunning()
    {
        return loop;
    }

    public MBoxLocator getLocator()
    {
        return locator;
    }

    public synchronized MBox getMBox(String name)
    {
        return (MBox)boxes.get(name);
    }

    protected void init()
        throws IOException, UnknownHostException
    {
        selector = Selector.open();
        server = ServerSocketChannel.open();
        server.configureBlocking(false);
        InetAddress ia = InetAddress.getByName(locator.getHostname());
        InetSocketAddress isa = new InetSocketAddress(ia, locator.getPort());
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
    }

    public synchronized MBoxStandalone register(String name, MBoxListener listener)
        throws IdAlreadyInUseException
    {
        if(boxes.containsKey(name))
            throw new IdAlreadyInUseException((new StringBuilder()).append("name ").append(name).append(" already registered").toString());
        MBoxStandalone mbox = new MBoxStandalone(listener);
        boxes.put(name, mbox);
        if(debug)
            debug("registered message box %s", new Object[] {
                name
            });
        return mbox;
    }

    public synchronized void register(String name, MBox box)
        throws IdAlreadyInUseException
    {
        if(boxes.containsKey(name))
            throw new IdAlreadyInUseException((new StringBuilder()).append("name ").append(name).append(" already registered").toString());
        boxes.put(name, box);
        if(debug)
            debug("registered message box %s", new Object[] {
                name
            });
    }

    public synchronized void quit()
    {
        loop = false;
        if(debug)
            debug("stopped", new Object[0]);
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
        debug((new StringBuilder()).append("receiver ").append(locator).append(" finished").toString(), new Object[0]);
    }

    public void poll()
    {
        try
        {
            if(key.selector().select() <= 0)
                break MISSING_BLOCK_LABEL_241;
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

                break MISSING_BLOCK_LABEL_241;
            } while(!akey.isWritable());
            throw new RuntimeException("should not happen");
        }
        catch(IOException e)
        {
            error(e, "I/O error in receiver %s thread: aborting: %s", new Object[] {
                locator, e.getMessage()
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
            error(e, "receiver %s cannot read object socket channel (I/O error): %s", new Object[] {
                locator.toString(), e.getMessage()
            });
            loop = false;
        }
    }

    protected transient void error(String message, Object data[])
    {
        error(null, message, data);
    }

    protected transient void error(Throwable e, String message, Object data[])
    {
        System.err.print("\033[33;1m");
        System.err.print("[");
        System.err.print("\033[0m");
        System.err.printf(message, data);
        System.err.print("\033[33;1m");
        System.err.print("]");
        System.err.println("\033[0m");
        if(e != null)
            e.printStackTrace();
    }

    protected transient void debug(String message, Object data[])
    {
        System.err.print("\033[33;1m");
        System.err.printf("[%s|", new Object[] {
            locator.toString()
        });
        System.err.print("\033[0m");
        System.err.printf(message, data);
        System.err.print("\033[33;1m");
        System.err.print("]");
        System.err.println("\033[0m");
    }

    protected MBoxLocator locator;
    protected ServerSocketChannel server;
    protected Selector selector;
    protected SelectionKey key;
    protected boolean loop;
    protected boolean debug;
    protected String lastError;
    protected HashMap boxes;
    protected HashMap incoming;
    protected static final String LIGHT_YELLOW = "\033[33;1m";
    protected static final String RESET = "\033[0m";
}

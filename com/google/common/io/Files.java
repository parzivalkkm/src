// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Files.java

package com.google.common.io;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.graph.SuccessorsFunction;
import com.google.common.graph.Traverser;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import java.io.*;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.*;

// Referenced classes of package com.google.common.io:
//            FileWriteMode, Closer, ByteSource, ByteSink, 
//            CharSource, CharSink, LineProcessor, ByteProcessor, 
//            ByteStreams

public final class Files
{
    private static abstract class FilePredicate extends Enum
        implements Predicate
    {

        public static FilePredicate[] values()
        {
            return (FilePredicate[])$VALUES.clone();
        }

        public static FilePredicate valueOf(String name)
        {
            return (FilePredicate)Enum.valueOf(com/google/common/io/Files$FilePredicate, name);
        }

        public static final FilePredicate IS_DIRECTORY;
        public static final FilePredicate IS_FILE;
        private static final FilePredicate $VALUES[];

        static 
        {
            IS_DIRECTORY = new FilePredicate("IS_DIRECTORY", 0) {

                public boolean apply(File file)
                {
                    return file.isDirectory();
                }

                public String toString()
                {
                    return "Files.isDirectory()";
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((File)obj);
                }

            }
;
            IS_FILE = new FilePredicate("IS_FILE", 1) {

                public boolean apply(File file)
                {
                    return file.isFile();
                }

                public String toString()
                {
                    return "Files.isFile()";
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((File)obj);
                }

            }
;
            $VALUES = (new FilePredicate[] {
                IS_DIRECTORY, IS_FILE
            });
        }

        private FilePredicate(String s, int i)
        {
            super(s, i);
        }

    }

    private static final class FileByteSink extends ByteSink
    {

        public FileOutputStream openStream()
            throws IOException
        {
            return new FileOutputStream(file, modes.contains(FileWriteMode.APPEND));
        }

        public String toString()
        {
            return (new StringBuilder()).append("Files.asByteSink(").append(file).append(", ").append(modes).append(")").toString();
        }

        public volatile OutputStream openStream()
            throws IOException
        {
            return openStream();
        }

        private final File file;
        private final ImmutableSet modes;

        private transient FileByteSink(File file, FileWriteMode modes[])
        {
            this.file = (File)Preconditions.checkNotNull(file);
            this.modes = ImmutableSet.copyOf(modes);
        }

    }

    private static final class FileByteSource extends ByteSource
    {

        public FileInputStream openStream()
            throws IOException
        {
            return new FileInputStream(file);
        }

        public Optional sizeIfKnown()
        {
            if(file.isFile())
                return Optional.of(Long.valueOf(file.length()));
            else
                return Optional.absent();
        }

        public long size()
            throws IOException
        {
            if(!file.isFile())
                throw new FileNotFoundException(file.toString());
            else
                return file.length();
        }

        public byte[] read()
            throws IOException
        {
            Closer closer = Closer.create();
            byte abyte0[];
            try
            {
                FileInputStream in = (FileInputStream)closer.register(openStream());
                abyte0 = ByteStreams.toByteArray(in, in.getChannel().size());
            }
            catch(Throwable e)
            {
                throw closer.rethrow(e);
            }
            closer.close();
            return abyte0;
            Exception exception;
            exception;
            closer.close();
            throw exception;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Files.asByteSource(").append(file).append(")").toString();
        }

        public volatile InputStream openStream()
            throws IOException
        {
            return openStream();
        }

        private final File file;

        private FileByteSource(File file)
        {
            this.file = (File)Preconditions.checkNotNull(file);
        }

    }


    private Files()
    {
    }

    public static BufferedReader newReader(File file, Charset charset)
        throws FileNotFoundException
    {
        Preconditions.checkNotNull(file);
        Preconditions.checkNotNull(charset);
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
    }

    public static BufferedWriter newWriter(File file, Charset charset)
        throws FileNotFoundException
    {
        Preconditions.checkNotNull(file);
        Preconditions.checkNotNull(charset);
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset));
    }

    public static ByteSource asByteSource(File file)
    {
        return new FileByteSource(file);
    }

    public static transient ByteSink asByteSink(File file, FileWriteMode modes[])
    {
        return new FileByteSink(file, modes);
    }

    public static CharSource asCharSource(File file, Charset charset)
    {
        return asByteSource(file).asCharSource(charset);
    }

    public static transient CharSink asCharSink(File file, Charset charset, FileWriteMode modes[])
    {
        return asByteSink(file, modes).asCharSink(charset);
    }

    public static byte[] toByteArray(File file)
        throws IOException
    {
        return asByteSource(file).read();
    }

    /**
     * @deprecated Method toString is deprecated
     */

    public static String toString(File file, Charset charset)
        throws IOException
    {
        return asCharSource(file, charset).read();
    }

    public static void write(byte from[], File to)
        throws IOException
    {
        asByteSink(to, new FileWriteMode[0]).write(from);
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(CharSequence from, File to, Charset charset)
        throws IOException
    {
        asCharSink(to, charset, new FileWriteMode[0]).write(from);
    }

    public static void copy(File from, OutputStream to)
        throws IOException
    {
        asByteSource(from).copyTo(to);
    }

    public static void copy(File from, File to)
        throws IOException
    {
        Preconditions.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        asByteSource(from).copyTo(asByteSink(to, new FileWriteMode[0]));
    }

    /**
     * @deprecated Method copy is deprecated
     */

    public static void copy(File from, Charset charset, Appendable to)
        throws IOException
    {
        asCharSource(from, charset).copyTo(to);
    }

    /**
     * @deprecated Method append is deprecated
     */

    public static void append(CharSequence from, File to, Charset charset)
        throws IOException
    {
        asCharSink(to, charset, new FileWriteMode[] {
            FileWriteMode.APPEND
        }).write(from);
    }

    public static boolean equal(File file1, File file2)
        throws IOException
    {
        Preconditions.checkNotNull(file1);
        Preconditions.checkNotNull(file2);
        if(file1 == file2 || file1.equals(file2))
            return true;
        long len1 = file1.length();
        long len2 = file2.length();
        if(len1 != 0L && len2 != 0L && len1 != len2)
            return false;
        else
            return asByteSource(file1).contentEquals(asByteSource(file2));
    }

    public static File createTempDir()
    {
        File baseDir = new File(System.getProperty("java.io.tmpdir"));
        String baseName = (new StringBuilder()).append(System.currentTimeMillis()).append("-").toString();
        for(int counter = 0; counter < 10000; counter++)
        {
            File tempDir = new File(baseDir, (new StringBuilder()).append(baseName).append(counter).toString());
            if(tempDir.mkdir())
                return tempDir;
        }

        throw new IllegalStateException((new StringBuilder()).append("Failed to create directory within 10000 attempts (tried ").append(baseName).append("0 to ").append(baseName).append(9999).append(')').toString());
    }

    public static void touch(File file)
        throws IOException
    {
        Preconditions.checkNotNull(file);
        if(!file.createNewFile() && !file.setLastModified(System.currentTimeMillis()))
            throw new IOException((new StringBuilder()).append("Unable to update modification time of ").append(file).toString());
        else
            return;
    }

    public static void createParentDirs(File file)
        throws IOException
    {
        Preconditions.checkNotNull(file);
        File parent = file.getCanonicalFile().getParentFile();
        if(parent == null)
            return;
        parent.mkdirs();
        if(!parent.isDirectory())
            throw new IOException((new StringBuilder()).append("Unable to create parent directories of ").append(file).toString());
        else
            return;
    }

    public static void move(File from, File to)
        throws IOException
    {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        Preconditions.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        if(!from.renameTo(to))
        {
            copy(from, to);
            if(!from.delete())
                if(!to.delete())
                    throw new IOException((new StringBuilder()).append("Unable to delete ").append(to).toString());
                else
                    throw new IOException((new StringBuilder()).append("Unable to delete ").append(from).toString());
        }
    }

    /**
     * @deprecated Method readFirstLine is deprecated
     */

    public static String readFirstLine(File file, Charset charset)
        throws IOException
    {
        return asCharSource(file, charset).readFirstLine();
    }

    public static List readLines(File file, Charset charset)
        throws IOException
    {
        return (List)asCharSource(file, charset).readLines(new LineProcessor() {

            public boolean processLine(String line)
            {
                result.add(line);
                return true;
            }

            public List getResult()
            {
                return result;
            }

            public volatile Object getResult()
            {
                return getResult();
            }

            final List result = Lists.newArrayList();

        }
);
    }

    /**
     * @deprecated Method readLines is deprecated
     */

    public static Object readLines(File file, Charset charset, LineProcessor callback)
        throws IOException
    {
        return asCharSource(file, charset).readLines(callback);
    }

    /**
     * @deprecated Method readBytes is deprecated
     */

    public static Object readBytes(File file, ByteProcessor processor)
        throws IOException
    {
        return asByteSource(file).read(processor);
    }

    /**
     * @deprecated Method hash is deprecated
     */

    public static HashCode hash(File file, HashFunction hashFunction)
        throws IOException
    {
        return asByteSource(file).hash(hashFunction);
    }

    public static MappedByteBuffer map(File file)
        throws IOException
    {
        Preconditions.checkNotNull(file);
        return map(file, java.nio.channels.FileChannel.MapMode.READ_ONLY);
    }

    public static MappedByteBuffer map(File file, java.nio.channels.FileChannel.MapMode mode)
        throws IOException
    {
        return mapInternal(file, mode, -1L);
    }

    public static MappedByteBuffer map(File file, java.nio.channels.FileChannel.MapMode mode, long size)
        throws IOException
    {
        Preconditions.checkArgument(size >= 0L, "size (%s) may not be negative", size);
        return mapInternal(file, mode, size);
    }

    private static MappedByteBuffer mapInternal(File file, java.nio.channels.FileChannel.MapMode mode, long size)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(file);
        Preconditions.checkNotNull(mode);
        closer = Closer.create();
        MappedByteBuffer mappedbytebuffer;
        try
        {
            RandomAccessFile raf = (RandomAccessFile)closer.register(new RandomAccessFile(file, mode != java.nio.channels.FileChannel.MapMode.READ_ONLY ? "rw" : "r"));
            FileChannel channel = (FileChannel)closer.register(raf.getChannel());
            mappedbytebuffer = channel.map(mode, 0L, size != -1L ? size : channel.size());
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return mappedbytebuffer;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public static String simplifyPath(String pathname)
    {
        Preconditions.checkNotNull(pathname);
        if(pathname.length() == 0)
            return ".";
        Iterable components = Splitter.on('/').omitEmptyStrings().split(pathname);
        List path = new ArrayList();
        String result = components.iterator();
        do
        {
            if(!result.hasNext())
                break;
            String component = (String)result.next();
            String s = component;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case 46: // '.'
                if(s.equals("."))
                    byte0 = 0;
                break;

            case 1472: 
                if(s.equals(".."))
                    byte0 = 1;
                break;
            }
            switch(byte0)
            {
            case 1: // '\001'
                if(path.size() > 0 && !((String)path.get(path.size() - 1)).equals(".."))
                    path.remove(path.size() - 1);
                else
                    path.add("..");
                break;

            default:
                path.add(component);
                break;

            case 0: // '\0'
                break;
            }
        } while(true);
        result = Joiner.on('/').join(path);
        if(pathname.charAt(0) == '/')
            result = (new StringBuilder()).append("/").append(result).toString();
        for(; result.startsWith("/../"); result = result.substring(3));
        if(result.equals("/.."))
            result = "/";
        else
        if("".equals(result))
            result = ".";
        return result;
    }

    public static String getFileExtension(String fullName)
    {
        Preconditions.checkNotNull(fullName);
        String fileName = (new File(fullName)).getName();
        int dotIndex = fileName.lastIndexOf('.');
        return dotIndex != -1 ? fileName.substring(dotIndex + 1) : "";
    }

    public static String getNameWithoutExtension(String file)
    {
        Preconditions.checkNotNull(file);
        String fileName = (new File(file)).getName();
        int dotIndex = fileName.lastIndexOf('.');
        return dotIndex != -1 ? fileName.substring(0, dotIndex) : fileName;
    }

    /**
     * @deprecated Method fileTreeTraverser is deprecated
     */

    static TreeTraverser fileTreeTraverser()
    {
        return FILE_TREE_TRAVERSER;
    }

    public static Traverser fileTraverser()
    {
        return Traverser.forTree(FILE_TREE);
    }

    private static Iterable fileTreeChildren(File file)
    {
        if(file.isDirectory())
        {
            File files[] = file.listFiles();
            if(files != null)
                return Collections.unmodifiableList(Arrays.asList(files));
        }
        return Collections.emptyList();
    }

    public static Predicate isDirectory()
    {
        return FilePredicate.IS_DIRECTORY;
    }

    public static Predicate isFile()
    {
        return FilePredicate.IS_FILE;
    }

    private static final int TEMP_DIR_ATTEMPTS = 10000;
    private static final TreeTraverser FILE_TREE_TRAVERSER = new TreeTraverser() {

        public Iterable children(File file)
        {
            return Files.fileTreeChildren(file);
        }

        public String toString()
        {
            return "Files.fileTreeTraverser()";
        }

        public volatile Iterable children(Object obj)
        {
            return children((File)obj);
        }

    }
;
    private static final SuccessorsFunction FILE_TREE = new SuccessorsFunction() {

        public Iterable successors(File file)
        {
            return Files.fileTreeChildren(file);
        }

        public volatile Iterable successors(Object obj)
        {
            return successors((File)obj);
        }

    }
;


}

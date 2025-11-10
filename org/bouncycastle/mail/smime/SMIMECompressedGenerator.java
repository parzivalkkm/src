// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.io.OutputStream;
import javax.activation.CommandMap;
import javax.activation.MailcapCommandMap;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import org.bouncycastle.cms.CMSCompressedDataStreamGenerator;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEGenerator, SMIMEException, SMIMEStreamingProcessor

public class SMIMECompressedGenerator extends SMIMEGenerator
{
    private class ContentCompressor
        implements SMIMEStreamingProcessor
    {

        public void write(OutputStream outputstream)
            throws IOException
        {
            CMSCompressedDataStreamGenerator cmscompresseddatastreamgenerator = new CMSCompressedDataStreamGenerator();
            OutputStream outputstream1 = cmscompresseddatastreamgenerator.open(outputstream, _compressionOid);
            try
            {
                _content.writeTo(outputstream1);
                outputstream1.close();
            }
            catch(MessagingException messagingexception)
            {
                throw new IOException(messagingexception.toString());
            }
        }

        private final MimeBodyPart _content;
        private final String _compressionOid;

        ContentCompressor(MimeBodyPart mimebodypart, String s)
        {
            _content = mimebodypart;
            _compressionOid = s;
        }
    }


    public SMIMECompressedGenerator()
    {
    }

    private MimeBodyPart make(MimeBodyPart mimebodypart, String s)
        throws SMIMEException
    {
        MimeBodyPart mimebodypart1;
        mimebodypart1 = new MimeBodyPart();
        mimebodypart1.setContent(new ContentCompressor(mimebodypart, s), "application/pkcs7-mime; name=\"smime.p7z\"; smime-type=compressed-data");
        mimebodypart1.addHeader("Content-Type", "application/pkcs7-mime; name=\"smime.p7z\"; smime-type=compressed-data");
        mimebodypart1.addHeader("Content-Disposition", "attachment; filename=\"smime.p7z\"");
        mimebodypart1.addHeader("Content-Description", "S/MIME Compressed Message");
        mimebodypart1.addHeader("Content-Transfer-Encoding", encoding);
        return mimebodypart1;
        MessagingException messagingexception;
        messagingexception;
        throw new SMIMEException("exception putting multi-part together.", messagingexception);
    }

    public MimeBodyPart generate(MimeBodyPart mimebodypart, String s)
        throws SMIMEException
    {
        return make(makeContentBodyPart(mimebodypart), s);
    }

    public MimeBodyPart generate(MimeMessage mimemessage, String s)
        throws SMIMEException
    {
        try
        {
            mimemessage.saveChanges();
        }
        catch(MessagingException messagingexception)
        {
            throw new SMIMEException("unable to save message", messagingexception);
        }
        return make(makeContentBodyPart(mimemessage), s);
    }

    public static final String ZLIB = "1.2.840.113549.1.9.16.3.8";
    private static final String COMPRESSED_CONTENT_TYPE = "application/pkcs7-mime; name=\"smime.p7z\"; smime-type=compressed-data";

    static 
    {
        MailcapCommandMap mailcapcommandmap = (MailcapCommandMap)CommandMap.getDefaultCommandMap();
        mailcapcommandmap.addMailcap("application/pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_mime");
        mailcapcommandmap.addMailcap("application/x-pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_mime");
        CommandMap.setDefaultCommandMap(mailcapcommandmap);
    }
}

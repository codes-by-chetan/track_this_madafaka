package androidx.core.content;

import android.app.Service;

/* compiled from: r8-map-id-0b6e002f8ccc1d874fab9e2dcd4b38c9f4b73a0b74d10db2d054ded0a15c9805 */
/* loaded from: C:\Users\cheta\Downloads\track this madafaka\classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1227084119 > 1098240) in method: androidx.core.content.UnusedAppRestrictionsBackportService.onBind(android.content.Intent):android.os.IBinder, file: C:\Users\cheta\Downloads\track this madafaka\classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1227084119 > 1098240)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1227084119 > 1098240) in method: androidx.core.content.UnusedAppRestrictionsBackportService.onBind(android.content.Intent):android.os.IBinder, file: C:\Users\cheta\Downloads\track this madafaka\classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsBackportService.onBind(android.content.Intent):android.os.IBinder");
    }
}

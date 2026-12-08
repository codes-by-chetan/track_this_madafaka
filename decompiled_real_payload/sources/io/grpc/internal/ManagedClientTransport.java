package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.Status;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* loaded from: classes3.dex */
public interface ManagedClientTransport extends ClientTransport {

    public interface Listener {

        /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
            	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
            	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
            */
        /* renamed from: io.grpc.internal.ManagedClientTransport$Listener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-2083614299 < 0) in method: io.grpc.internal.ManagedClientTransport.Listener.-CC.$default$filterTransport(io.grpc.internal.ManagedClientTransport$Listener, io.grpc.Attributes):io.grpc.Attributes, file: classes3.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-2083614299 < 0)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            public static io.grpc.Attributes $default$filterTransport(io.grpc.internal.ManagedClientTransport.Listener r0, io.grpc.Attributes r1) {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-2083614299 < 0) in method: io.grpc.internal.ManagedClientTransport.Listener.-CC.$default$filterTransport(io.grpc.internal.ManagedClientTransport$Listener, io.grpc.Attributes):io.grpc.Attributes, file: classes3.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ManagedClientTransport.Listener.CC.$default$filterTransport(io.grpc.internal.ManagedClientTransport$Listener, io.grpc.Attributes):io.grpc.Attributes");
            }
        }

        Attributes filterTransport(Attributes attributes);

        void transportInUse(boolean z);

        void transportReady();

        void transportShutdown(Status status);

        void transportTerminated();
    }

    void shutdown(Status status);

    void shutdownNow(Status status);

    @CheckReturnValue
    @Nullable
    Runnable start(Listener listener);
}

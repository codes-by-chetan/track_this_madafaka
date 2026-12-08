package io.grpc;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes3.dex */
public final class InternalServerInterceptors {
    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1938166662 > 10487816) in method: io.grpc.InternalServerInterceptors.<init>():void, file: classes3.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1938166662 > 10487816)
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
    private InternalServerInterceptors() {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1938166662 > 10487816) in method: io.grpc.InternalServerInterceptors.<init>():void, file: classes3.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.InternalServerInterceptors.<init>():void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-2084318173 < 0) in method: io.grpc.InternalServerInterceptors.interceptCallHandlerCreate(io.grpc.ServerInterceptor, io.grpc.ServerCallHandler<ReqT, RespT>):io.grpc.ServerCallHandler<ReqT, RespT>, file: classes3.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-2084318173 < 0)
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
    public static <ReqT, RespT> io.grpc.ServerCallHandler<ReqT, RespT> interceptCallHandlerCreate(io.grpc.ServerInterceptor r0, io.grpc.ServerCallHandler<ReqT, RespT> r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-2084318173 < 0) in method: io.grpc.InternalServerInterceptors.interceptCallHandlerCreate(io.grpc.ServerInterceptor, io.grpc.ServerCallHandler<ReqT, RespT>):io.grpc.ServerCallHandler<ReqT, RespT>, file: classes3.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.InternalServerInterceptors.interceptCallHandlerCreate(io.grpc.ServerInterceptor, io.grpc.ServerCallHandler):io.grpc.ServerCallHandler");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (493296403 > 10487816) in method: io.grpc.InternalServerInterceptors.wrapMethod(io.grpc.ServerMethodDefinition<OrigReqT, OrigRespT>, io.grpc.MethodDescriptor<WrapReqT, WrapRespT>):io.grpc.ServerMethodDefinition<WrapReqT, WrapRespT>, file: classes3.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (493296403 > 10487816)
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
    public static <OrigReqT, OrigRespT, WrapReqT, WrapRespT> io.grpc.ServerMethodDefinition<WrapReqT, WrapRespT> wrapMethod(io.grpc.ServerMethodDefinition<OrigReqT, OrigRespT> r0, io.grpc.MethodDescriptor<WrapReqT, WrapRespT> r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (493296403 > 10487816) in method: io.grpc.InternalServerInterceptors.wrapMethod(io.grpc.ServerMethodDefinition<OrigReqT, OrigRespT>, io.grpc.MethodDescriptor<WrapReqT, WrapRespT>):io.grpc.ServerMethodDefinition<WrapReqT, WrapRespT>, file: classes3.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.InternalServerInterceptors.wrapMethod(io.grpc.ServerMethodDefinition, io.grpc.MethodDescriptor):io.grpc.ServerMethodDefinition");
    }
}

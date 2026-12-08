package retrofit2;

import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.ResponseBody;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes4.dex */
abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {
    private final Call.Factory callFactory;
    private final RequestFactory requestFactory;
    private final Converter<ResponseBody, ResponseT> responseConverter;

    static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {
        private final CallAdapter<ResponseT, ReturnT> callAdapter;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-384232518 < 0) in method: retrofit2.HttpServiceMethod.CallAdapted.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, retrofit2.CallAdapter<ResponseT, ReturnT>):void, file: classes4.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-384232518 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        CallAdapted(retrofit2.RequestFactory r1, okhttp3.Call.Factory r2, retrofit2.Converter<okhttp3.ResponseBody, ResponseT> r3, retrofit2.CallAdapter<ResponseT, ReturnT> r4) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-384232518 < 0) in method: retrofit2.HttpServiceMethod.CallAdapted.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, retrofit2.CallAdapter<ResponseT, ReturnT>):void, file: classes4.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.CallAdapted.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter, retrofit2.CallAdapter):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-267892750 < 0) in method: retrofit2.HttpServiceMethod.CallAdapted.adapt(retrofit2.Call<ResponseT>, java.lang.Object[]):ReturnT, file: classes4.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-267892750 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        @Override // retrofit2.HttpServiceMethod
        protected ReturnT adapt(retrofit2.Call<ResponseT> r1, java.lang.Object[] r2) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-267892750 < 0) in method: retrofit2.HttpServiceMethod.CallAdapted.adapt(retrofit2.Call<ResponseT>, java.lang.Object[]):ReturnT, file: classes4.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.CallAdapted.adapt(retrofit2.Call, java.lang.Object[]):java.lang.Object");
        }
    }

    static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        private final CallAdapter<ResponseT, Call<ResponseT>> callAdapter;
        private final boolean isNullable;
        private final boolean isUnit;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (753434962 > 3139480) in method: retrofit2.HttpServiceMethod.SuspendForBody.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, retrofit2.CallAdapter<ResponseT, retrofit2.Call<ResponseT>>, boolean, boolean):void, file: classes4.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (753434962 > 3139480)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        SuspendForBody(retrofit2.RequestFactory r1, okhttp3.Call.Factory r2, retrofit2.Converter<okhttp3.ResponseBody, ResponseT> r3, retrofit2.CallAdapter<ResponseT, retrofit2.Call<ResponseT>> r4, boolean r5, boolean r6) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (753434962 > 3139480) in method: retrofit2.HttpServiceMethod.SuspendForBody.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, retrofit2.CallAdapter<ResponseT, retrofit2.Call<ResponseT>>, boolean, boolean):void, file: classes4.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.SuspendForBody.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter, retrofit2.CallAdapter, boolean, boolean):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (274180316 > 3139480) in method: retrofit2.HttpServiceMethod.SuspendForBody.adapt(retrofit2.Call<ResponseT>, java.lang.Object[]):java.lang.Object, file: classes4.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (274180316 > 3139480)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        @Override // retrofit2.HttpServiceMethod
        protected java.lang.Object adapt(retrofit2.Call<ResponseT> r1, java.lang.Object[] r2) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (274180316 > 3139480) in method: retrofit2.HttpServiceMethod.SuspendForBody.adapt(retrofit2.Call<ResponseT>, java.lang.Object[]):java.lang.Object, file: classes4.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.SuspendForBody.adapt(retrofit2.Call, java.lang.Object[]):java.lang.Object");
        }
    }

    static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        private final CallAdapter<ResponseT, Call<ResponseT>> callAdapter;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1501485123 > 3139480) in method: retrofit2.HttpServiceMethod.SuspendForResponse.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, retrofit2.CallAdapter<ResponseT, retrofit2.Call<ResponseT>>):void, file: classes4.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1501485123 > 3139480)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        SuspendForResponse(retrofit2.RequestFactory r1, okhttp3.Call.Factory r2, retrofit2.Converter<okhttp3.ResponseBody, ResponseT> r3, retrofit2.CallAdapter<ResponseT, retrofit2.Call<ResponseT>> r4) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1501485123 > 3139480) in method: retrofit2.HttpServiceMethod.SuspendForResponse.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, retrofit2.CallAdapter<ResponseT, retrofit2.Call<ResponseT>>):void, file: classes4.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.SuspendForResponse.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter, retrofit2.CallAdapter):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-733607894 < 0) in method: retrofit2.HttpServiceMethod.SuspendForResponse.adapt(retrofit2.Call<ResponseT>, java.lang.Object[]):java.lang.Object, file: classes4.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-733607894 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        @Override // retrofit2.HttpServiceMethod
        protected java.lang.Object adapt(retrofit2.Call<ResponseT> r1, java.lang.Object[] r2) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-733607894 < 0) in method: retrofit2.HttpServiceMethod.SuspendForResponse.adapt(retrofit2.Call<ResponseT>, java.lang.Object[]):java.lang.Object, file: classes4.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.SuspendForResponse.adapt(retrofit2.Call, java.lang.Object[]):java.lang.Object");
        }
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-11179046 < 0) in method: retrofit2.HttpServiceMethod.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>):void, file: classes4.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-11179046 < 0)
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
    HttpServiceMethod(retrofit2.RequestFactory r1, okhttp3.Call.Factory r2, retrofit2.Converter<okhttp3.ResponseBody, ResponseT> r3) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-11179046 < 0) in method: retrofit2.HttpServiceMethod.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter<okhttp3.ResponseBody, ResponseT>):void, file: classes4.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.<init>(retrofit2.RequestFactory, okhttp3.Call$Factory, retrofit2.Converter):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-5363774 < 0) in method: retrofit2.HttpServiceMethod.createCallAdapter(retrofit2.Retrofit, java.lang.reflect.Method, java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.CallAdapter<ResponseT, ReturnT>, file: classes4.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-5363774 < 0)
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
    private static <ResponseT, ReturnT> retrofit2.CallAdapter<ResponseT, ReturnT> createCallAdapter(retrofit2.Retrofit r0, java.lang.reflect.Method r1, java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-5363774 < 0) in method: retrofit2.HttpServiceMethod.createCallAdapter(retrofit2.Retrofit, java.lang.reflect.Method, java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.CallAdapter<ResponseT, ReturnT>, file: classes4.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.createCallAdapter(retrofit2.Retrofit, java.lang.reflect.Method, java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.CallAdapter");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-79574261 < 0) in method: retrofit2.HttpServiceMethod.createResponseConverter(retrofit2.Retrofit, java.lang.reflect.Method, java.lang.reflect.Type):retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, file: classes4.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-79574261 < 0)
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
    private static <ResponseT> retrofit2.Converter<okhttp3.ResponseBody, ResponseT> createResponseConverter(retrofit2.Retrofit r0, java.lang.reflect.Method r1, java.lang.reflect.Type r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-79574261 < 0) in method: retrofit2.HttpServiceMethod.createResponseConverter(retrofit2.Retrofit, java.lang.reflect.Method, java.lang.reflect.Type):retrofit2.Converter<okhttp3.ResponseBody, ResponseT>, file: classes4.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.createResponseConverter(retrofit2.Retrofit, java.lang.reflect.Method, java.lang.reflect.Type):retrofit2.Converter");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-853075099 < 0) in method: retrofit2.HttpServiceMethod.parseAnnotations(retrofit2.Retrofit, java.lang.reflect.Method, retrofit2.RequestFactory):retrofit2.HttpServiceMethod<ResponseT, ReturnT>, file: classes4.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-853075099 < 0)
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
    static <ResponseT, ReturnT> retrofit2.HttpServiceMethod<ResponseT, ReturnT> parseAnnotations(retrofit2.Retrofit r0, java.lang.reflect.Method r1, retrofit2.RequestFactory r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-853075099 < 0) in method: retrofit2.HttpServiceMethod.parseAnnotations(retrofit2.Retrofit, java.lang.reflect.Method, retrofit2.RequestFactory):retrofit2.HttpServiceMethod<ResponseT, ReturnT>, file: classes4.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.parseAnnotations(retrofit2.Retrofit, java.lang.reflect.Method, retrofit2.RequestFactory):retrofit2.HttpServiceMethod");
    }

    @Nullable
    protected abstract ReturnT adapt(Call<ResponseT> call, Object[] objArr);

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (498917034 > 3139480) in method: retrofit2.HttpServiceMethod.invoke(java.lang.Object, java.lang.Object[]):ReturnT, file: classes4.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (498917034 > 3139480)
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
    @Override // retrofit2.ServiceMethod
    @javax.annotation.Nullable
    final ReturnT invoke(java.lang.Object r1, java.lang.Object[] r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (498917034 > 3139480) in method: retrofit2.HttpServiceMethod.invoke(java.lang.Object, java.lang.Object[]):ReturnT, file: classes4.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.HttpServiceMethod.invoke(java.lang.Object, java.lang.Object[]):java.lang.Object");
    }
}

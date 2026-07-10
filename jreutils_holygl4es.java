// MODIFICAR: app_pojavlauncher/src/main/java/net/kdt/pojavlaunch/utils/JREUtils.java
// Na função loadGraphicsLibrary(), adicione o case para opengles2_4:

public static String loadGraphicsLibrary(){
    if(LOCAL_RENDERER == null) return null;
    String renderLibrary;
    switch (LOCAL_RENDERER){
        case "opengles2_4":  // Holy GL4ES para versões antigas
        case "opengles2":
        case "opengles2_5":
        case "opengles3":
            renderLibrary = "libng_gl4es.so"; break;
        case "vulkan_zink": renderLibrary = "libOSMesa.so"; break;
        case "opengles_mobileglues": renderLibrary = "libmobileglues.so"; break;
        case "opengles3_desktopgl_zink_kopper": renderLibrary = "libglxshim.so"; break;
        case "opengles3_ltw" : renderLibrary = "libltw.so"; break;
        default:
            Log.w("RENDER_LIBRARY", "No renderer selected, defaulting to opengles2");
            renderLibrary = "libng_gl4es.so";
            break;
    }

    if (!dlopen(renderLibrary) && !dlopen(findInLdLibPath(renderLibrary))) {
        Log.e("RENDER_LIBRARY","Failed to load renderer " + renderLibrary + ". Falling back to Krypton Wrapper");
        LOCAL_RENDERER = "opengles2";
        renderLibrary = "libng_gl4es.so";
        dlopen(NATIVE_LIB_DIR + "/libng_gl4es.so");
    }
    return renderLibrary;
}

(ns quest.cyberdungeon.gl
  (:refer-clojure :exclude [float])
  (:import (java.nio ByteBuffer)
           (org.lwjgl.opengl GL GL11 GL12 GL14 GL15 GL20 GL30)))

(defn create-capabilities! []
  (GL/createCapabilities))

(def color-buffer-bit    GL11/GL_COLOR_BUFFER_BIT)
(def blend               GL11/GL_BLEND)
(def src-alpha           GL11/GL_SRC_ALPHA)
(def one-minus-src-alpha GL11/GL_ONE_MINUS_SRC_ALPHA)
(def texture-2d          GL11/GL_TEXTURE_2D)
(def texture-min-filter  GL11/GL_TEXTURE_MIN_FILTER)
(def texture-mag-filter  GL11/GL_TEXTURE_MAG_FILTER)
(def texture-wrap-s      GL11/GL_TEXTURE_WRAP_S)
(def texture-wrap-t      GL11/GL_TEXTURE_WRAP_T)
(def nearest             GL11/GL_NEAREST)
(def linear              GL11/GL_LINEAR)
(def rgba                GL11/GL_RGBA)
(def unsigned-byte       GL11/GL_UNSIGNED_BYTE)
(def unpack-alignment    GL11/GL_UNPACK_ALIGNMENT)
(def triangles           GL11/GL_TRIANGLES)
(def unsigned-short      GL11/GL_UNSIGNED_SHORT)
(def float               GL11/GL_FLOAT)

(defn clear-color!
  "used at [clear!]"
  [r g b a]
  (GL11/glClearColor (clojure.core/float r) (clojure.core/float g) (clojure.core/float b) (clojure.core/float a)))

(defn clear! 
  "reads [clear-color!]"
  [mask]
  (GL11/glClear mask))

(defn ->cap [k]
  (case k
    :blend blend))

; C Docs: https://registry.khronos.org/OpenGL-Refpages/gl4/html/glEnable.xhtml
; Java Docs: https://javadoc.io/static/org.lwjgl/lwjgl-opengl/3.4.2/org/lwjgl/opengl/GL11.html#glEnable(int)
; (cap is int)
(defn enable!
  "enable or disable server-side GL capabilities
  
  # Parameters:
  
  * `cap` - Specifies a symbolic constant indicating a GL capability.
  
  # Caps:
  
  `:blend` - If enabled, blend the computed fragment color values with the values in the color buffers. See glBlendFunc."
  [cap]
  (GL11/glEnable (->cap cap)))

(defn tex-parameteri! [tex-target pname param]
  (GL11/glTexParameteri tex-target pname param))

(defn tex-image-2d! [target level internalformat width height border format type pixels]
  (GL11/glTexImage2D (int target)
                     (int level)
                     (int internalformat)
                     (int width)
                     (int height)
                     (int border)
                     (int format)
                     (int type)
                     ^ByteBuffer pixels))

(defn bind-texture!
  "bind a named texture to a texturing target."
  [target texture]
  (GL11/glBindTexture target texture))

(defn pixel-storei! [param v]
  (GL11/glPixelStorei param v))

; IntBuffer version for this and delete-textures also available.
; int is basically the schema for 'texture-names' which is what gentextures returns?
; C docs: https://registry.khronos.org/OpenGL-Refpages/gl4/html/glGenTextures.xhtml
; Java docs: https://javadoc.io/static/org.lwjgl/lwjgl-opengl/3.4.2/org/lwjgl/opengl/GL11.html#glGenTextures()
(defn gen-textures! 
  "Generate texture names."
  []
  ;{:post [(int? %)]}
  (GL11/glGenTextures))

(defn delete-textures! [n]
  (GL11/glDeleteTextures (int n)))

(defn draw-elements! 
  "render primitives from array data
  
  Parameters:
  
  `mode` - Specifies what kind of primitives to render. Symbolic constants GL_POINTS, GL_LINE_STRIP, GL_LINE_LOOP, GL_LINES, GL_LINE_STRIP_ADJACENCY, GL_LINES_ADJACENCY, GL_TRIANGLE_STRIP, GL_TRIANGLE_FAN, GL_TRIANGLES, GL_TRIANGLE_STRIP_ADJACENCY, GL_TRIANGLES_ADJACENCY and GL_PATCHES are accepted. 
  
  `count` - Specifies the number of elements to be rendered. 
  
  `type` - Specifies the type of the values in indices. Must be one of GL_UNSIGNED_BYTE, GL_UNSIGNED_SHORT, or GL_UNSIGNED_INT.
  
  `indices` - Specifies a byte offset (cast to a pointer type) into the buffer bound to GL_ELEMENT_ARRAY_BUFFER to start reading indices from. "
  [mode count type indices]
  (GL11/glDrawElements mode
                       (int count)
                       type
                       (long indices)))

(defn viewport!
  [x y width height]
  (GL11/glViewport x y width height))

(def clamp-to-edge GL12/GL_CLAMP_TO_EDGE)

(defn blend-func-separate! [src-rgb dst-rgb src-alpha dst-alpha]
  (GL14/glBlendFuncSeparate src-rgb dst-rgb src-alpha dst-alpha))

(def element-array-buffer GL15/GL_ELEMENT_ARRAY_BUFFER)
(def array-buffer         GL15/GL_ARRAY_BUFFER)
(def dynamic-draw         GL15/GL_DYNAMIC_DRAW)

(defn gen-buffers! []
  (GL15/glGenBuffers))

(defn bind-buffer! [target buffer]
  (GL15/glBindBuffer (int target) (int buffer)))

(defn delete-buffers! [buffer]
  (GL15/glDeleteBuffers (int buffer)))

(defn buffer-data! [target data usage]
  (GL15/glBufferData (int target)
                     ^ByteBuffer data
                     (int usage)))

(def vertex-shader   GL20/GL_VERTEX_SHADER)
(def fragment-shader GL20/GL_FRAGMENT_SHADER)
(def compile-status  GL20/GL_COMPILE_STATUS)
(def link-status     GL20/GL_LINK_STATUS)

(defn shader-source! [shader source]
  (GL20/glShaderSource (int shader) ^String source))

(defn compile-shader! [shader]
  (GL20/glCompileShader (int shader)))

(defn get-shaderi [shader pname]
  (GL20/glGetShaderi (int shader) (int pname)))

(defn get-shader-info-log [shader]
  (GL20/glGetShaderInfoLog (int shader)))

(defn delete-shader! [shader]
  (GL20/glDeleteShader (int shader)))

(defn create-shader! [type]
  (GL20/glCreateShader (int type)))

(defn create-program! []
  (GL20/glCreateProgram))

(defn attach-shader! [program shader]
  (GL20/glAttachShader (int program) (int shader)))

(defn link-program! [program]
  (GL20/glLinkProgram (int program)))

(defn get-programi [program pname]
  (GL20/glGetProgrami (int program) (int pname)))

(defn get-program-info-log [program]
  (GL20/glGetProgramInfoLog (int program)))

(defn delete-program! [program]
  (GL20/glDeleteProgram (int program)))

(defn use-program! [program]
  (GL20/glUseProgram (int program)))

(defn get-attrib-location [program name]
  (GL20/glGetAttribLocation (int program) ^CharSequence name))

(defn get-uniform-location [program name]
  (GL20/glGetUniformLocation (int program) ^CharSequence name))

(defn enable-vertex-attrib-array! [index]
  (GL20/glEnableVertexAttribArray (int index)))

(defn vertex-attrib-pointer! [index size type normalized stride pointer]
  (GL20/glVertexAttribPointer (int index)
                              (int size)
                              (int type)
                              (boolean normalized)
                              (int stride)
                              (long pointer)))

(defn disable-vertex-attrib-array! [index]
  (GL20/glDisableVertexAttribArray (int index)))

(defn uniform-matrix-4fv! [location transpose values]
  (GL20/glUniformMatrix4fv (int location)
                           (boolean transpose)
                           ^floats values))

(defn uniform-1i! [location v]
  (GL20/glUniform1i (int location) (int v)))

(defn gen-vertex-arrays! []
  (GL30/glGenVertexArrays))

(defn bind-vertex-array! [array]
  (GL30/glBindVertexArray (int array)))

(defn delete-vertex-arrays! [array]
  (GL30/glDeleteVertexArrays (int array)))

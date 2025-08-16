package com.literalura.error;

public class ExcepcionAplicacion extends RuntimeException {
    public ExcepcionAplicacion(String mensaje) { super(mensaje); }
    public ExcepcionAplicacion(String mensaje, Throwable causa) { super(mensaje, causa); }
}

package bot;

// ============================================================
//  LogicaBot.java  ->  LA LOGICA DE TU BOT (ESTE SI ES TUYO)
//
//  Por ahora es un ECO: responde exactamente lo mismo que le
//  escribas. Sirve para comprobar que tu bot ya quedo conectado
//  y respondiendo en Telegram.
//
//  Mas adelante, este metodo responder() es donde va la logica
//  de tu integradora: pedirle los datos a tu API con ClienteApi
//  y armar la respuesta.
// ============================================================

public class LogicaBot {
//Elaborado por Ian David Romero Castillo 06/12/2026
    // ClienteApi ya viene listo para cuando tu API exista:
    // con el vas a pedir datos (get) y a crear (post).
    private final ClienteApi api = new ClienteApi();


//----------------------------------+| los arreglos para los productos |+----------------------------------------------
    String[] productos = new String[30];
    double[] precios = new double[30];
    int [] existencias = new int[30];
//----------------------------------+| variables |+--------------------------------------------------    
    int posicion = 100; 
    int cantidadDeProductos = 0;
    int indiceVenta;



    public String responder(String mensaje) {
//----------------------------------+| Si el usuario da a cancelar estando en otra parte que no sea el inicio o el menu  |+--------------------------------------------------  
        if (mensaje.equalsIgnoreCase("cancelar")) {
            if (posicion==100) {
                return "No tienes nada que cancelar. \nPor favor escribeme \"hola\" o \"menu\" para poder ayudarte";
            }
            if (posicion == 0) {
            return mensajeMenu("  Te encuentras en el menu, \n\n No hay ninguna operación para cancelar.\n\n",1) ;
            }
            posicion = 0;

            return mensajeMenu("""
                    Operacion cancelada.

                    Has regresado al menú.

                    """,1);
        }

        switch (posicion) {
//--------------+| El caso 100 se encarga de dar el menu y ser lo primero que ve el usuario |+---
            case 100: 
                if(mensaje.equals("/start")){

                    return "¡Hola!, yo soy Itztli bot y estoy aqui para poder ayudarte en lo que necesites.   Si necesitas de mi ayuda escribe hola o menu\n ";
                }
                if (mensaje.equalsIgnoreCase("hola")) {

                    posicion = 0;
                    return mensajeMenu("¡Hola!, yo soy Itztli bot y sera un placer el poder ayudarte en lo que necesites. \n \nNuestro menu es: \n  ",0);
                } 
                if(mensaje.equalsIgnoreCase("menu") || mensaje.equalsIgnoreCase("menú" )){ 
                    
                    posicion = 0;
                    return mensajeMenu("      MENU   \n",0);
                }
                return "Lo siento no pode entender tu mensaje: \" "+mensaje+ " \" \n\nEnviame un \"hola \" o \"menu\" para poder ayudarte";
                
//---------------+|El caso 0 es el que administra el menu|+----------
            case 0:
                if (mensaje.equals("1")) {
                    if (cantidadDeProductos>=30) {
                        
                        return mensajeMenu("Lo siento, el inventario esta lleno.\n",1);
                    }
                    
                    posicion = 1;
                    return "Has elegido la opcion de agregar un producto \n\n Por favor escribe el nombre del producto:";
 
                    
                    
                }

                if (mensaje.equals("2")) {
                    return mostrarInventario();
                }
                if (mensaje.equals("3")) {
                    posicion = 3; 
                    return "Has elegido la opcion de buscar un producto. \n\n ¿Cual el nombre del producto que estas buscando?";
                }
                if (mensaje.equals("4")) {
                    posicion = 4;
                    return "Has elegido la opcion de vender un producto. \n\n ¿Cual es el producto deseas vender?";
                }
                if (mensaje.equals("5")) {
                    return generarReporte();
                }
                if (mensaje.equals("6")) {
                    posicion=100;
                    return "Fue un gusto poder ayudarte, si necesitas algo mas de mi solo enviame un hola o solicita el menu, ¡Hasta pronto :3!  ";
                }
                
                

                return mensajeMenu("Opción no válida.",1);
                
//---------------+|El caso 1 es el que sigue el proceso de agregar un producto|+----------
            case 1:
                productos[cantidadDeProductos] = mensaje;
                
                posicion = 12;

                return " Por favor ingrese el precio del producto:";
//---------------+|El caso 12 es el que administra sigue con agregar un producto pidiendo el precio|+----------
            case 12:
                try {
                    double mensajeprecio=Double.parseDouble(mensaje);
                    if (mensajeprecio>0) {
                    precios [cantidadDeProductos]= mensajeprecio;
                    posicion=13;
                    return "Ahora por favor ingrese la cantidad que hay del producto:";
                    }
                    
                    return "Por favor que el numero sea mayor a cero";
                    
                } catch (Exception e) {
                
                    return "Por favor ingresa solo numeros";

                }

            case 13:
                try {
                    int mensajeExistencias=Integer.parseInt(mensaje); 
                    if (mensajeExistencias>=0) {
                    existencias[cantidadDeProductos] =  mensajeExistencias;
                    posicion=0;
                    cantidadDeProductos++;
                    
                return mensajeMenu("El producto \" "+productos[cantidadDeProductos-1]+" \" fue agregado con exito :3"
                                        +"\n\n ¿En que mas puedo ayudarte?",1);
                
                    }else{
                        return "Por favor que el numero sea positivo";
                    }
                } catch (Exception e) {
                
                    return "Por favor ingresa solo numeros enteros";

                }
//---------------+|El caso 3 es el que administra el buscar un producto|+----------
             case 3:      
              int posicionProducto = buscarProducto(mensaje);

                posicion = 0;

                if (posicionProducto != -1) {

                    return mensajeMenu("El producto \" "+ productos[posicionProducto]+" \" fue encontrado con exito:\n\n"
                            + "Nombre: " + productos[posicionProducto]
                            + "\nPrecio: $" + precios[posicionProducto]
                            + "\nExistencia: " + existencias[posicionProducto]
                            + "\n\n",1);
                }
                posicion = 0;

                return mensajeMenu("Lamentablemente el producto \" "+mensaje+" \" no está registrado.\n\n¿En que mas puedo ayudarte?",1);
                
                

//---------------+|El caso 4 es el que administra el vender un producto|+----------                            
            case 4:
                 int productoVenta = buscarProducto(mensaje);

                if (productoVenta == -1) {
                    posicion = 0;
                    return mensajeMenu("El producto que estas buscando: \n \" "+mensaje+" \" no se encuentra en nuestro inventario.",1);
                }

                indiceVenta = productoVenta;
                posicion = 42;
                return "Se encontro el producto \" "+mensaje+ 
                "\" \n\n En nuestro inventario contamos con: "+existencias[indiceVenta]+ 
                " piezas \n\n¿Cuantas piezas deseas vender?";
            case 42: 
                    try {
                        int cantidad = Integer.parseInt(mensaje);
                        if (cantidad<=0) {
                            return "Por favor ingresa numeros mayores a 0";
                        }
                        if (cantidad > existencias[indiceVenta]) {

                            posicion = 0;

                            return mensajeMenu("No hay suficientes piezas. Solo quedan "
                                    + existencias[indiceVenta],1);
                        }

                        existencias[indiceVenta] -= cantidad;

                        posicion = 0;

                        return mensajeMenu("---+| VENTA REALIZADA |+---.\n\n ahora quedan "
                                + existencias[indiceVenta]
                                + " piezas del prodcuto \""+productos[indiceVenta] + "\"",1);
                    } catch (Exception e) {
                        return "Por favor ingresa solamente números.";
                    }
                    

                    
        }

        return "Error.";
    }

    //---------------+|Mrtodos|+----------

    //---------------+|Se encarga de mostrar el inventario|+----------
    public String mostrarInventario() {

        if (cantidadDeProductos == 0) {
            return mensajeMenu("Aun no hay productos registrados en nuestro inventario. \n Por favor agrega un producto para mostrarlo \n\n¿Que otra cosa puedo hacer por ti?",1);
        }

        String inventario = "| PRODUCTOS EN NUESTRO INVENTARIO |.\n\n"+
                            "--------------------------------\n";

        for (int i = 0; i < cantidadDeProductos; i++) {

            inventario += (i + 1)
                    + ". " + productos[i]
                    + "\nPrecio: $" + precios[i]
                    + "\nExistencia: " + existencias[i]
                    +"\n--------------------------------"
                    + "\n\n";
        }

        return mensajeMenu(inventario, 1);
    }


//---------------+|Busca los productos|+----------
    public int buscarProducto(String producto) {

        for (int i = 0; i < cantidadDeProductos; i++) {
            if (productos[i].equalsIgnoreCase(producto)) {
                return i;
            }
        }
        return -1;
    }



//---------------+|Genera el reporte|+----------
    public String generarReporte() {

        if (cantidadDeProductos== 0) {
            return mensajeMenu("En nuestro inventario aun no hay productos registrados. \n\n¿Que otra cosa puedo hacer por ti?",1);
        }

        double valorTotal = 0;
        int productoMasCaro = 0;

        for (int i = 0; i < cantidadDeProductos; i++) {
            valorTotal += precios[i]*existencias[i];

            if (precios[i] > precios[productoMasCaro]) {
                productoMasCaro = i;
            }
        }

        return mensajeMenu("---+| REPORTE DE NUESTRO INVENTARIO |+---\n\n"
                + "El valor total del inventario: $"+ valorTotal
                + "\n\nEl roducto mas caro es: "+ productos[productoMasCaro]
                + "\nPrecio: $"+ precios[productoMasCaro]+
                "\n\n¿En que mas puedo ayudarte?",1);
    }

//---------------+|Agrega el menu a todas las respuestas|+----------   
    static String mensajeMenu(String texto, int opcion) {
        String mensaje = texto;
        if (opcion==1) {
            mensaje +=" \n \n Recuerda que nuestro menu es:\n";
            
        }
        mensaje+="""
                    
                    1. Agregar producto
                    2. Mostrar productos
                    3. Buscar producto
                    4. Vender
                    5. Reporte
                    6. Salir
                    """;
        return mensaje;
    }    
}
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


//----------------------------------+| Mis arreglos |+----------------------------------------------
    String[] nombres = new String[30];
    double[] precios = new double[30];
    int [] existencias = new int[30];
//----------------------------------+| Variables |+--------------------------------------------------    
    int estado = 100; // Esta maneja a que parte del codigo se debe ejecutar
    int totalProductos = 0; // Indice de los arreglos
    int indiceVenta; //El indice de venta



    public String responder(String mensaje) {
//----------------------------------+| Si el usuario da a cancelar estando en otra parte que no sea el inicio o el menu  |+--------------------------------------------------  
        if (mensaje.equalsIgnoreCase("cancelar")) {
            if (estado==100) {
                return "No tienes nada que cancelar. \nPor favor escribeme hola o menu para poder ayudarte";
            }
            if (estado == 0) {
            return mensajeMenu("No hay ninguna operación para cancelar.\n\n",1) ;
            }
            estado = 0;

            return mensajeMenu("""
                    Operacion cancelada.

                    Has regresado al menú.

                    """,1);
        }
        switch (estado) {
//--------------+| El caso 100 se encarga de dar el menu y ser lo primero que ve el usuario |+---
            case 100: 
                if(mensaje.equals("/start")){

                    return "¡Hola!, yo soy Itztli bot y estoy aqui para poder ayudarte en lo que necesites.   Si necesitas de mi ayuda escribe hola o menu\n ";
                }
                if (mensaje.equalsIgnoreCase("hola")) {

                    estado = 0;
                    return mensajeMenu("¡Hola!, yo soy Itztli bot y sera un placer el poder ayudarte en lo que necesites. \n \nNuestro menu es: \n  ",0);
                } else if(mensaje.equalsIgnoreCase("menu") || mensaje.equalsIgnoreCase("menú" )){ 
                    
                    estado = 0;
                    return mensajeMenu("      MENU   \n",0);
                }else{
                return "Lo siento no pode entender tu mensaje: \" "+mensaje+ " \" \n\nEnviame un \"hola \" o \"menu\" para poder ayudarte";
                }
//---------------+|El caso 0 es el que administra el menu|+----------
            case 0:
                if (mensaje.equals("1")) {
                    if (totalProductos>=30) {
                        
                        return mensajeMenu("Lo siento, el inventario esta lleno.\n",1);
                    }
                    
                    estado = 1;
                    return "Has elegido la opcion de agregar un producto \n\n Por favor escribe el nombre del producto:";
 
                    
                    
                }

                if (mensaje.equals("2")) {
                    return mostrarInventario();
                }
                if (mensaje.equals("3")) {
                    estado = 3; 
                    return "Has elegido la opcion de buscar un producto. \n\n ¿Cual el nombre del producto que estas buscando?";
                }
                if (mensaje.equals("4")) {
                    estado = 4;
                    return "Has elegido la opcion de vender un producto. \n\n ¿Cual es el producto deseas vender?";
                }
                if (mensaje.equals("5")) {
                    return generarReporte();
                }
                if (mensaje.equals("6")) {
                    estado=100;
                    return "Fue un gusto poder ayudarte, si necesitas algo mas de mi solo enviame un hola o solicita el menu, ¡Hasta pronto :3!  ";
                }
                
                

                return mensajeMenu("Opción no válida.",1);
                
//---------------+|El caso 1 es el que sigue el proceso de agregar un producto|+----------
            case 1:
                nombres[totalProductos] = mensaje;
                

                estado = 12;

                return " Por favor ingrese el precio del producto:";
//---------------+|El caso 12 es el que administra sigue con agregar un producto pidiendo el precio|+----------
            case 12:
                try {
                    double mensajeprecio=Double.parseDouble(mensaje);
                    if (mensajeprecio>0) {
                    precios [totalProductos]= mensajeprecio;
                    estado=13;
                    return "Ahora por favor ingrese la cantidad que hay del producto:";
                    }else{
                        return "Por favor que el numero sea mayor a cero";
                    }
                } catch (Exception e) {
                
                    return "Por favor ingresa solo numeros";

                }
//---------------+|El caso 0 es el que administra el menu|+----------
            case 13:
                try {
                    int mensajeExistencias=Integer.parseInt(mensaje); 
                    if (mensajeExistencias>=0) {
                    existencias[totalProductos] =  mensajeExistencias;
                    estado=0;
                    totalProductos++;
                    
                return mensajeMenu("""
                            ¡El producto fue agregado con exito!
   
                            ¿En que mas puedo ayudarte?
                            """,1);
                
                    }else{
                        return "Por favor que el numero sea positivo";
                    }
                } catch (Exception e) {
                
                    return "Por favor ingresa solo numeros enteros";

                }
//---------------+|El caso 3 es el que administra el buscar un producto|+----------
             case 3:      
              int posicion = buscarProducto(mensaje);

                estado = 0;

                if (posicion != -1) {

                    return mensajeMenu("EL producto fue encontrado con exito:\n\n"
                            + "Nombre: " + nombres[posicion]
                            + "\nPrecio: $" + precios[posicion]
                            + "\nExistencia: " + existencias[posicion]
                            + "\n\n",1);
                }
                estado = 0;

                return mensajeMenu("""

                    Lamentablemente ese producto no está registrado.

                    ¿En que mas puedo ayudarte?
                            
                            """,1);  
//---------------+|El caso 4 es el que administra el vender un producto|+----------                            
            case 4:

                 int indice = buscarProducto(mensaje);

                if (indice == -1) {

                    estado = 0;
                    return mensajeMenu("Ese producto no existe.",1);
                }

                indiceVenta = indice;

                estado = 42;

                return "¿Cuantas piezas deseas vender?";
            case 42: 
                    try {
                        int cantidad = Integer.parseInt(mensaje);
                        if (cantidad<=0) {
                            return "Por favor ingresa numeros mayores a 0";
                        }
                        if (cantidad > existencias[indiceVenta]) {

                            estado = 0;

                            return mensajeMenu("No hay suficientes piezas. Solo quedan "
                                    + existencias[indiceVenta],1);
                        }

                        existencias[indiceVenta] -= cantidad;

                        estado = 0;

                        return mensajeMenu("Venta realizada. Quedan "
                                + existencias[indiceVenta]
                                + " piezas.",1);
                    } catch (Exception e) {
                        return "Por favor ingresa solamente números.";
                    }
                    

                    
        }

        return "Error.";
    }

//---------------+|Busca los productos|+----------
    public int buscarProducto(String nombre) {

        for (int i = 0; i < totalProductos; i++) {

            if (nombres[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }

        return -1;
    }

    //---------------+|Se encarga de mostrar el inventario|+----------
    public String mostrarInventario() {

        if (totalProductos == 0) {
            return mensajeMenu("No hay productos registrados.",1);
        }

        String lista = "PRODUCTOS EN NUESTRO INVENTARIO.\n\n";

        for (int i = 0; i < totalProductos; i++) {

            lista += (i + 1)
                    + ". " + nombres[i]
                    + "\nPrecio: $" + precios[i]
                    + "\nExistencia: " + existencias[i]
                    + "\n\n";
        }

        return mensajeMenu(lista, 1);
    }

//---------------+|Genera el reporte|+----------
    public String generarReporte() {

        if (totalProductos == 0) {
            return mensajeMenu("No hay productos registrados.",1);
        }

        double valorTotal = 0;

        int indiceMasCaro = 0;

        for (int i = 0; i < totalProductos; i++) {

            valorTotal += precios[i] * existencias[i];

            if (precios[i] > precios[indiceMasCaro]) {
                indiceMasCaro = i;
            }
        }

        return mensajeMenu("REPORTE DE NUESTRO INVENTARIO\n\n"
                + "Valor total del inventario: $"
                + valorTotal
                + "\n\nProducto mas caro: "
                + nombres[indiceMasCaro]
                + "\nPrecio: $"
                + precios[indiceMasCaro]+"\n\n¿En qué más puedo ayudarte?",1);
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
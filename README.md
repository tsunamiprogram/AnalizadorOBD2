
# Analizador de Telemetría Automotriz OBD-II (Java)

Este proyecto es un software de diagnóstico vehicular en tiempo real que se comunica con la unidad de control del motor (ECU) a través del chip intermediario ELM327 utilizando comandos AT y el protocolo serie RS-232 bajo la norma internacional SAE J1979.

## 🚀 Características Arquitectónicas (Alta Eficiencia)
* **Concurrencia y Multihilo:** Adquisición de datos en un hilo secundario ('Worker Thread') independiente de la interfaz gráfica ('UI Thread') para evitar bloqueos de pantalla.
* **Procesamiento Hexadecimal Nativo:** Conversión directa de bytes crudos a variables físicas del motor en milisegundos.
* **Presupuesto de Despliegue:** 0$ utilizando emuladores de puerto serie por software ('OBDSim').

## 🛠️ Estructura del Código

### 1. Interfaz Gráfica ('DashboardForm.java')
Maneja los componentes visuales en Java Swing ('Frame'). Actualiza las cajas de texto de RPM, Velocidad y Voltaje de forma segura utilizando 'java.awt.EventQueue.invokeLater'

### 2. Hilo de Conexión y Adquisición ('Thread')
Bucle continuo que gestiona los estados 'conectado'y 'desconectado' En su fase física, abre el puerto utilizando la librería `jSerialComm` y realiza peticiones cíclicas cada 200ms.

### 3. Fórmulas de Conversión Aplicadas
* **RPM (PID 01 0C):** $$RPM = ((ByteA \times 256) + ByteB) / 4$$
* **Velocidad (PID 01 0D):** $$Km/h = ByteA$$

## 📋 Requisitos para Pruebas Físicas
1. Conector OBD-II (ELM327) USB o Bluetooth.
2. Librería 'jSerialComm.jar'agregada al classpath del proyecto en NetBeans.
3. Vehículo compatible con el estándar OBD-II (fabricado de 1996 en adelante).
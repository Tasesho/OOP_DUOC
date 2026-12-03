```text
  ______
 /_  __/___ _________
  / / / __ `/ ___/ _ \
 / / / /_/ (__  )  __/
/_/  \__,_/____/\___/
```

# Notas del Proyecto

**Autor:** Benjamín ([Tase](https://tasedev.me)) Vásquez

---

### Detalles de Implementación y Estructura

* **Estructura de Packages:** Se modificaron los *packages* para mantener una estructura similar al proyecto `JavaFXCRUDv3` enviado por mensaje de AVA.
* **Controlador Principal (`MainController`):** Casi toda la lógica de presentación y flujo de la aplicación se encuentra condensada en este archivo. Maneja los eventos, valida los datos de la interfaz y delega la lectura/escritura a las clases del paquete `repository` para persistir los archivos JSON.
* **Dependencias (`pom.xml`):** Únicamente se incorporó la librería **Gson** para el manejo de serialización y deserialización de archivos JSON.
* **Vista Única (`main-view.fxml`):** Se utilizó un único archivo FXML conforme a los requerimientos indicados en la guía de trabajo.
* **Estilos CSS:** Se intentó agregar un toque personalizado mediante el archivo `styles.css`; sin embargo, surgieron problemas de resolución de rutas relativas con el directorio `resources/css/styles.css`.
* **Modelo (`model`):** El paquete de modelo no requirió modificaciones, ya que contaba con toda la lógica necesaria (cálculo de costos y abstracción). Solo fue necesario ajustar la vista (`main-view.fxml`) y los controladores a grandes rasgos.
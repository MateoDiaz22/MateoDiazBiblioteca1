1. Dentro de model se crearon las clases LibroFisico, Recurso, Revista y Usuario, en donde Recurso es la clase Padre, y LibroFisico y Recurso son las clases hijas
2. se crearon 3 excepciones, CodigoInexistenteException y RecursoYaPrestadoException se usaron para el manejo de los errores especificos que pedia el examen, y GeneralException se uso para el manejo del resto de errores que no eran de este tipo
3. se creó la clase Catalogo en service que sirve como el gestor de la aplicacion, aca se define la lógica de casi todos los metodos
4. se creó la clase BiblioApp la cual contiene un método main con el cual se pueden crear distintos objetos y acceder directamente a todos 5. los métodos de la clase Catalogo
6. se usaron loggers para reportar con más exactitud la información que brinda el programa
7. para los métodos de ordenamiento se usó comparator, ya que se aplicaba muy bien a la lógica requerida
8. se usó toString en las clases Recurso, LibroFisico y Revista para mostrar la información general del objeto
9. se usó equals y Hashcode en Recurso para dejar claro la comparación entre Recursos se hace por id

// =====================================================================
// Ejercicios 4 y 5: Formateo de resultados
// =====================================================================

/**
 * Responsable de convertir los resultados del análisis a texto para mostrar.
 */
object Formatters {

  /**
   * Formatea el análisis NER de un post individual.
   *
   * @param postTitle título del post analizado
   * @param entities  entidades detectadas en ese post
   * @return bloque de texto con el título y las entidades encontradas
   *
   * TODO (Ejercicio 4): Implementar este método.
   *
   *   Usar el método describe de cada entidad para generar la salida.
   *   No es necesario hacer match sobre el tipo concreto de cada entidad:
   *   describe ya funciona correctamente para cualquier subtipo (polimorfismo).
   *
   *   Ejemplo de salida esperada:
   *
   *     Post: "Scala 3 released at EPFL by Martin Odersky"
   *     Entidades detectadas:
   *       [ProgrammingLanguage] Scala
   *       [University] EPFL
   *       [Person] Martin Odersky
   *
   *   Si no se detectaron entidades, mostrar un mensaje indicándolo.
   */
  def formatNERResult(postTitle: String, entities: List[NamedEntity]): String = {
    val title: String = s"\nPost: \"$postTitle\"\n"
    val body: String  = if (entities.isEmpty) {
      "  (sin entidades detectadas)"
    } else {
      val entitiesFormatted = entities.map(e => s"  ${e.describe}").mkString("\n")
      s"Entidades detectadas:\n$entitiesFormatted"
    }
    s"$title$body"
  }

  /**
   * Formatea un resumen de estadísticas de entidades por tipo.
   *
   * @param counts mapa de entityType → cantidad
   * @return texto con las estadísticas ordenadas por cantidad (de mayor a menor)
   *
   * TODO (Ejercicio 5): Implementar este método.
   *
   *   Ejemplo de salida esperada:
   *
   *     === Estadísticas de entidades ===
   *     Person: 5
   *     ProgrammingLanguage: 3
   *     Organization: 2
   *     University: 2
   */
  // def formatEntityStats(counts: Map[String, Int]): String = {
  //   val encabezado = "\n\n=== Estadísticas de entidades ===\n"
  //
  //   val stats = counts.toSeq  // convertimos a secuencia de tuplas (entityType, Cantidad)
  //     .sortBy {case (tipo, cant) => -cant }  // orden descendente (-cant)
  //     .map {case (tipo, cant) => s"$tipo: $cant" }
  //     .mkString("\n")
  //
  //   encabezado + stats + "\n"
  // }

  def formatEntityStats(counts: Map[String, Int], entities: List[NamedEntity]): String = {
    val encabezado = "\n\n=== Estadísticas de entidades ===\n"

    // De cada allType extraemos pares consecutivos (padre, hijo)
    // Ej: List("Organization","University") → ("Organization","University")
    val parentOf: Map[String, String] =
      entities.flatMap { e =>
        val types = e.allType
        types.zip(types.tail).map { case (parent, child) => child -> parent }
      }.toMap

    // Invertimos: padre → lista de hijos directos
    val childrenOf: Map[String, List[String]] =
      parentOf
        .groupBy(_._2)
        .mapValues(_.keys.toList)
        .toMap

        // Raíces: tipos que no son hijos de nadie
        val rootTypes = counts.keySet.filterNot(parentOf.contains)

        // Formateo recursivo de un tipo y sus descendientes
        def formatType(typeName: String, indent: String): List[String] = {
          val count = counts.getOrElse(typeName, 0)
          if (count == 0) List.empty
          else {
            val children = childrenOf.getOrElse(typeName, List.empty)
              .filter(c => counts.getOrElse(c, 0) > 0)
              .sortBy(-counts.getOrElse(_, 0))

              val typeLine   = s"$indent$typeName: $count"
              val childLines = children.flatMap(c => formatType(c, indent + "  "))

              val directCount = count - children.map(counts.getOrElse(_, 0)).sum
              val directLine  =
                if (children.nonEmpty && directCount > 0)
                  List(s"$indent  ($typeName directa): $directCount")
        else List.empty

        typeLine :: (childLines ++ directLine)
          }
        }

        val lines = rootTypes.toList
          .sortBy(-counts.getOrElse(_, 0))
          .flatMap(t => formatType(t, ""))

          encabezado + lines.mkString("\n") + "\n"
  }
}
